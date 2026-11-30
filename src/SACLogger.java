public class SACLogger {
    public static void pushInfo(String message) {
        if (!Global.isVerbose) { // user doesn't care if not in verbose mode
            return;
        }

        System.out.println("\033[1mINFO\033[0m: " + message);
    }

    public static void pushWarning(String message) {
        System.out.println("\033[1m\033[33mWARNING\033[0m: " + message);
    }

    public static void pushError(String message) {
        System.out.println("\033[1m\033[31mERROR\033[0m: " + message);
    }
}
