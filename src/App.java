public class App {
    public static void main(String[] args) {
        if (args.length >= 1 && (args[0].equals("--verbose") || args[0].equals("-v"))) {
            Global.isVerbose = true;
        }
        
        if (!Global.isVerbose) {
            System.out.println("Welcome to SAC! Errors and warnings will be shown here.");
            System.out.println("Append a '--verbose' or '-v' flag, when executing the program, to show anything loggable instead.\n");
        } else {
            System.out.println("Welcome to SAC! Errors, warnings and any loggable info will be shown here.\n");
        }

        Logger.pushInfo("Initializing the main window...");
        WindowManager.init();
    }
}