import javax.swing.JPanel;

public interface Screen {
    String getName();
    JPanel getPanel();
    void onEnter();
    void onExit();
}
