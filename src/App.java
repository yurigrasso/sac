public class App {
    public static void main(String[] args) {
        for (String a : args) {
            switch (a) {
                case "-h", "--help" -> {
                    printHelp();
                    System.exit(0);
                }

                case "-v", "--verbose" -> Global.isVerbose = true;
                case "-p", "--portable" -> Global.isPortable = true;

                default -> {
                    SACLogger.pushError("Unknown option: \"" + a + "\"");
                    System.out.println();
                    printHelp();
                    System.exit(1);
                }
            }
        }

        System.out.print("Welcome to SAC!");
        if (Global.isVerbose) {
            System.out.println(" Errors, warnings and any loggable info will be shown here.\n");
            SACLogger.pushInfo("Currently running in verbose mode, more logs will be shown. This is an example! :P");
        } else {
            System.out.println(" Important errors and warnings will be shown here.");
            System.out.println("Append a \"-v\" or \"--verbose\" flag, when executing the program, to show anything loggable instead.\n");
        }

        if (Global.isPortable) {
            SACLogger.pushWarning("Currently running in portable mode, data will NOT be saved locally. Profiles can still be imported/exported.");
        }

        SACLogger.pushInfo("Initializing the main window...");
        WindowManager.init();
    }

    public static void printHelp() {
        System.out.println("""
        Usage: java -jar sac-v0.0.1-alpha.2.jar [OPTIONS]

        A simple program to manage your school grades & subjects.

        Options:
            -h, --help          Show this help message, then exit.
            -v, --verbose       Show additional logs, instead of only important WARNINGS
                                and ERRORS.
            -p, --portable      Run without creating local save data, profiles can still
                                be imported/exported.
        """);
    }
}