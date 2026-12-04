import java.awt.*;
import javax.swing.*;

public class MainMenuScreen extends JPanel implements Screen {
    public MainMenuScreen() {
        this.setLayout(new BorderLayout());
        this.setBackground(new Color(25, 25, 25));

        JLabel title = new JLabel("Welcome to SAC!");
        title.setForeground(new Color(255, 255, 255));
        title.setFont(Global.DEFAULT_FONT);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setVerticalAlignment(SwingConstants.CENTER);

        this.add(title, BorderLayout.CENTER);
    }

    @Override
    public JPanel getPanel() {
        return this;
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}

    @Override
    public String getName() {
        return "MainMenuScreen";
    }
}
