import java.awt.Font;
import java.awt.Image;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class Global {
    public final static int PROJECT_MAJOR = 0;
    public final static int PROJECT_MINOR = 0;
    public final static int PROJECT_PATCH = 1;
    public final static String PROJECT_VERSION_STRING = "alpha.2";

    public static boolean isVerbose = false;
    public static boolean isPortable = false;

    public final static Image APP_ICON = loadIcon("/icons/sac_icon.png");

    public final static Font DEFAULT_FONT = loadFont("/fonts/inter_regular.ttf");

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

            return Font.createFont(Font.TRUETYPE_FONT, stream).deriveFont(48f);
        } catch (IOException | java.awt.FontFormatException e) {
            SACLogger.pushError("Could not load font (" + path + "). An I/O exception occured or the font is invalid. Returning fallback font.");
            return new Font("Arial", Font.PLAIN, 48);
        }
    }
}
