/** The b81 A4 gate probe: prints the REAL compiled CeHooks.TPAR_CFG. */
public class TrackerParGateProbe {
    public static void main(String[] argv) throws Exception {
        Class<?> hooks = Class.forName("dev.planeta9091.centities.CeHooks");
        System.out.print("TPAR_CFG=" + hooks.getField("TPAR_CFG").getInt(null));
    }
}
