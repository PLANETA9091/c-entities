"""Compile the actual Java loops against small field stubs and check scalar parity."""
from pathlib import Path
import subprocess
import tempfile

root = Path(__file__).resolve().parents[1]
src = (root / "crates/centities-module/sources/java/CeHooks.java").read_text()
loops = src[src.index("    private static final long[] TT_BULK_WORDS"):
            src.index("    private static native int nativeTrackerBatch(")]
loops = loops.replace("net.minecraft.server.level.ServerPlayer", "ServerPlayer")
loops = loops.replace("net.minecraft.world.phys.Vec3", "Vec3")

fixture = """
import java.util.*;
import java.lang.invoke.*;
class BatchCheck {
    static final int N=8192, SLOT_CAP=N, TB_FLAG_SMIRROR=16;
    static final long TT_OK=1, TT_SIT=2, TT_UBS=4, TT_SITN=16, TT_SITLIVE=32;
    static final boolean DIRECT_BATCH=true;
    static boolean WV_ON;
    static final long O_ENT_SYNC_VEL=1, O_DESPAWN_RATE=2, O_ENT_DELTA=3;
    static class Entity { boolean velocity; }
    static class ServerPlayer extends Entity {}
    record Vec3(double x, double y, double z) {}
    static class ItemEntity extends Entity {
        int tickCount, age, totalEntityAge, rate;
        Vec3 velocityVec = new Vec3(1, 0, 1);
    }
    static Vec3 vec3Cached(ItemEntity e, int slot, double x, double y, double z) {
        return new Vec3(x, y, z);
    }
    static class Fields {
        boolean getBoolean(Entity e,long o) {return e.velocity;}
        void putBoolean(Entity e,long o,boolean b) {e.velocity=b;}
        int getInt(ItemEntity e,long o) {return e.rate;}
        Object getObject(ItemEntity e,long o) {return e.velocityVec;}
        void putObject(ItemEntity e,long o,Object v) {e.velocityVec=(Vec3)v;}
    }
    static final Fields U=new Fields();
    static final Entity[] ARENA=new Entity[N];
    static final int[] ARENA_ID=new int[N], RM_BIT=new int[N];
    static final float[] QUIET_FR=new float[N];
    static int quietSwept,quietSweepDead,quietSweepDelta,quietSweepDesp,quietSweepBeltNative,reported;
    static void quietTailApply(int n) {reported=n;}
    static int nativeTrackerBatch(Object... args) {throw new AssertionError("unexpected fallback");}
"""
checks = """
    static void check(boolean ok) { if (!ok) throw new AssertionError(); }
    public static void main(String[] args) {
        Random r=new Random(9091);
        for (int pass=0; pass<128; pass++) {
            int flags=2|(pass&13);
            long[] q=new long[N/64], sv=q.clone(), batch=q.clone(), nz=new long[2];
            long[] f=new long[2*N];
            int[] out=new int[10], list=new int[N], exp=new int[10];
            Arrays.fill(batch,-1L);
            for (int w=0;w<q.length;w++) {
                q[w]=w%4==0 ? -1L : w%4==1 ? 0 : r.nextLong();
                sv[w]=r.nextLong();
            }
            for (int i=0;i<2;i++) nz[i]=r.nextLong();
            boolean[] velocity=new boolean[N];
            Arrays.fill(TT_BULK_WORDS,0);
            Arrays.fill(TT_SIT_WORDS,0);
            for (int i=0;i<N;i++) {
                Entity e=switch(r.nextInt(5)) {
                    case 0 -> null;
                    case 1 -> new ServerPlayer();
                    default -> new Entity();
                };
                if (e!=null) velocity[i]=e.velocity=r.nextBoolean();
                ARENA[i]=e;
                setTrackerShape(f,i,r.nextInt(64));
                setTrackerShape(f,i,r.nextInt(64));
                f[2*i+1]=i%2==0 ? Long.MAX_VALUE : r.nextLong();
            }
            long[] old=f.clone(), dirty=sv.clone();
            check(trackerBatch(q,f,sv,nz,ARENA,Entity.class,out,batch,list,flags)==0);
            for (int i=0;i<N;i++) {
                int w=i/64;
                long bit=1L<<(i%64), sh=old[2*i];
                boolean bump=false, sit=false;
                if ((nz[w/64]&(1L<<(w%64)))!=0) {
                    if ((q[w]&bit)!=0) { bump=true; exp[2]++; }
                    else if ((sh&7)==5 && (flags&1)!=0) {
                        if ((dirty[w]&bit)==0) {exp[4]++; bump=true;}
                        else if (!velocity[i] || ((flags&8)!=0 && !(ARENA[i] instanceof ServerPlayer))) {
                            dirty[w]&=~bit; velocity[i]=false; exp[5]++; bump=true;
                        } else exp[6]++;
                        if (bump) exp[3]++;
                    } else if ((flags&4)!=0 && (sh&51)==19) {sit=true;exp[7]++;}
                    if (!bump) check(list[exp[8]++]==i);
                    else exp[1]++;
                }
                check(((batch[w]&bit)!=0)==(bump||sit));
                check(f[2*i+1]==old[2*i+1]+(bump?1:0) && f[2*i]==sh);
                check(ARENA[i]==null || ARENA[i].velocity==velocity[i]);
            }
            check(Arrays.equals(sv,dirty) && Arrays.equals(out,exp));
            WV_ON=(pass&1)!=0;
            int[] reports=new int[N], expected=new int[N];
            int count=0;
            boolean deferFriction=false;
            boolean[] inline = new boolean[N];
            long[] live=q.clone();
            for (int i=0;i<N;i++) {
                ItemEntity e=new ItemEntity();
                ARENA[i]=i%13==0 ? null : e;
                RM_BIT[i]=i%23==0?1:0;
                ARENA_ID[i]=r.nextInt();
                QUIET_FR[i]=i%3==0 ? 1f : .98f;
                e.age=i%7==0 ? Integer.MAX_VALUE : i;
                e.tickCount=i%5==0 ? 255 : r.nextInt();
                e.rate=i%11==0 ? 0 : 10000;
                if ((q[i/64]&(1L<<i))==0) continue;
                if (ARENA[i]==null || RM_BIT[i]==1) { live[i/64]&=~(1L<<i); continue; }
                int tc=e.tickCount+1;
                int bits=(QUIET_FR[i]!=1f && ((tc+ARENA_ID[i])&3)==0)?2:0;
                if (!deferFriction && bits==2) { inline[i]=true; bits=0; }
                if (e.age+1>=e.rate) { bits|=1; deferFriction=true; }
                else if (tc%256==0) {
                    live[i/64]&=~(1L<<i);
                    if (WV_ON) bits|=Integer.MIN_VALUE;
                }
                if (bits!=0) expected[count++]=(i<<2)|bits;
            }
            reported=0;
            long[] before=q.clone();
            quietSweepDirect(q,reports);
            check(Arrays.equals(live,q) && count==reported && Arrays.equals(expected,reports));
            for (int i=0;i<N;i++) if (ARENA[i] instanceof ItemEntity e) {
                int bump=(before[i/64]&(1L<<i))!=0 && RM_BIT[i]!=1?1:0;
                check(e.velocityVec.x()==(inline[i]?(double)QUIET_FR[i]:1.0));
                check(e.totalEntityAge==bump && e.age==(i%7==0?Integer.MAX_VALUE:i)+bump);
            }
        }
        System.out.println("Tracker and quiet sweep matched 128 seeded fixtures of 8192 slots each");
    }
}
"""
with tempfile.TemporaryDirectory() as tmp:
    path = Path(tmp) / "BatchCheck.java"
    path.write_text(fixture + loops + checks)
    subprocess.run(["java", "-Xmx96m", "-XX:ActiveProcessorCount=1", str(path)], check=True)
