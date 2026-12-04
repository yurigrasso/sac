import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class Global {
    public final static int PROJECT_MAJOR = 0;
    public final static int PROJECT_MINOR = 0;
    public final static int PROJECT_PATCH = 1;
    public final static String PROJECT_VERSION_STRING = "alpha.2";

    public static boolean isVerbose = false;
    public static boolean isPortable = false;

    public static Random rnd = new Random();

    public final static Image APP_ICON = loadIcon("/icons/sac_icon.png");

    public final static ImageIcon IMGICON_CREATE_PROFILE = loadImageIcon("/icons/buttons/create_profile.png");
    public final static ImageIcon IMGICON_LOAD_PROFILE = loadImageIcon("/icons/buttons/load_profile.png");
    public final static ImageIcon IMGICON_IMPORT_PROFILE = loadImageIcon("/icons/buttons/import_profile.png");
    public final static ImageIcon IMGICON_TUTORIAL = loadImageIcon("/icons/buttons/tutorial.png");
    public final static ImageIcon IMGICON_GLOBAL_SETTINGS = loadImageIcon("/icons/buttons/global_settings.png");
    public final static ImageIcon IMGICON_QUIT = loadImageIcon("/icons/buttons/quit.png");

    public final static Font DEFAULT_FONT = loadFont("/fonts/inter_regular.ttf");

    public final static Color BACKGROUND_COLOR = new Color(25, 25, 25);
    public final static Color DEFAULT_TEXT_COLOR = new Color(225, 225, 225);
    public final static Color SECONDARY_TEXT_COLOR = new Color(165, 165, 165);

    private static ImageIcon loadImageIcon(String path) {
        URL resource = Global.class.getResource(path);

        if (resource == null) {
            SACLogger.pushError("Could not load imageicon (" + path + "). Missing resource. Returning null.");
            return null;
        }

        return new ImageIcon(resource);
    }
    
    private static Image loadIcon(String path) {
        try (InputStream stream = Global.class.getResourceAsStream(path)) {
            if (stream == null) {
                SACLogger.pushError("Could not load icon (" + path + "). Missing resource. Returning null.");
                return null;
            }

            Image icon = ImageIO.read(stream);
            if (icon == null) {
                SACLogger.pushError("Invalid icon: " + path + ". Returning null.");
                return null;
            }
            return icon;
        } catch (IOException e) {
            SACLogger.pushError("Could not load icon (" + path + "). An I/O exception occured or the icon is invalid. Returning null.");
            SACLogger.pushError("(Exception message from previous error: " + e + ")");
            return null;
        }
    }
    
    private static Font loadFont(String path) {
        try (InputStream stream = Global.class.getResourceAsStream(path)) {
            if (stream == null) {
                SACLogger.pushError("Could not load font (" + path + "). Missing resource. Returning fallback font.");
                return new Font("Arial", Font.PLAIN, 48);
            }

            return Font.createFont(Font.TRUETYPE_FONT, stream);
        } catch (IOException | java.awt.FontFormatException e) {
            SACLogger.pushError("Could not load font (" + path + "). An I/O exception occured or the font is invalid. Returning fallback font.");
            return new Font("Arial", Font.PLAIN, 48);
        }
    }
}
