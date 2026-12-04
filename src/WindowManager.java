import java.awt.*;
import javax.swing.*;

public class WindowManager {
    private final static JFrame window = new JFrame();
    private static Screen currentScreen;    

    public static void init() {
        window.setTitle("SchoolAverageCalculator");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new BorderLayout());
        window.setMinimumSize(new Dimension(1280, 720));
        window.setSize(1280, 720);
        window.setLocationRelativeTo(null);
        window.setIconImage(Global.APP_ICON);
        window.setVisible(true);
        SACLogger.pushInfo("Main window initialized.");

        switchScreen(new MainMenuScreen());
    }

    public static void switchScreen(Screen screen) {
        SACLogger.pushInfo("Requested screen switch to: " + screen.getName() + ", switching now...");

        if (currentScreen != null) {
            SACLogger.pushInfo("Executing the previous screen's onExit()...");
            currentScreen.onExit();
            window.remove(currentScreen.getPanel());
        }

        currentScreen = screen;
        window.add(currentScreen.getPanel(), BorderLayout.CENTER);

        SACLogger.pushInfo("Executing the new screen's onEnter()...");
        currentScreen.onEnter();

        window.revalidate();
        window.repaint();

        SACLogger.pushInfo("Screens were switched successfully, new screen is: " + currentScreen.getName() + ".");
    }
}
