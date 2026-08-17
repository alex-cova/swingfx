package swingfx.awt;

import javafx.stage.Screen;
import swingfx.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

/**
 * The GraphicsEnvironment class describes the collection of GraphicsDevice objects and Font objects available to a Java(tm) application on a particular platform.
 */
public abstract class GraphicsEnvironment {

    private static GraphicsEnvironment localEnv;

    protected GraphicsEnvironment() {}

    public static synchronized GraphicsEnvironment getLocalGraphicsEnvironment() {
        if (localEnv == null) {
            localEnv = new LocalGraphicsEnvironment();
        }
        return localEnv;
    }

    public static boolean isHeadless() {
        return false;
    }

    public abstract GraphicsDevice[] getScreenDevices();

    public abstract GraphicsDevice getDefaultScreenDevice();

    public abstract Graphics2D createGraphics(BufferedImage img);

    public abstract Font[] getAllFonts();

    public abstract String[] getAvailableFontFamilyNames();

    public abstract Point getCenterPoint();

    public abstract Rectangle getMaximumWindowBounds();

    private static class LocalGraphicsEnvironment extends GraphicsEnvironment {
        private final List<GraphicsDevice> devices = new ArrayList<>();

        public LocalGraphicsEnvironment() {
            try {
                for (Screen s : Screen.getScreens()) {
                    devices.add(new FxGraphicsDevice(s));
                }
            } catch (Exception e) {
                devices.add(new FxGraphicsDevice(null));
            }
        }

        @Override
        public GraphicsDevice[] getScreenDevices() {
            if (devices.isEmpty()) {
                devices.add(new FxGraphicsDevice(null));
            }
            return devices.toArray(new GraphicsDevice[0]);
        }

        @Override
        public GraphicsDevice getDefaultScreenDevice() {
            GraphicsDevice[] devs = getScreenDevices();
            return devs.length > 0 ? devs[0] : new FxGraphicsDevice(null);
        }

        @Override
        public Graphics2D createGraphics(BufferedImage img) {
            return (Graphics2D) img.getGraphics();
        }

        @Override
        public Font[] getAllFonts() {
            return new Font[]{new Font(Font.DIALOG, Font.PLAIN, 12)};
        }

        @Override
        public String[] getAvailableFontFamilyNames() {
            return new String[]{Font.DIALOG, Font.DIALOG_INPUT, Font.SANS_SERIF, Font.SERIF, Font.MONOSPACED};
        }

        @Override
        public Point getCenterPoint() {
            Rectangle r = getMaximumWindowBounds();
            return new Point(r.width / 2, r.height / 2);
        }

        @Override
        public Rectangle getMaximumWindowBounds() {
            try {
                Screen primary = Screen.getPrimary();
                if (primary != null) {
                    javafx.geometry.Rectangle2D bounds = primary.getVisualBounds();
                    return new Rectangle((int) bounds.getMinX(), (int) bounds.getMinY(), (int) bounds.getWidth(), (int) bounds.getHeight());
                }
            } catch (Exception ignored) {}
            return new Rectangle(0, 0, 1920, 1080);
        }
    }

    private static class FxGraphicsDevice extends GraphicsDevice {
        private final Screen screen;
        private final GraphicsConfiguration config;

        public FxGraphicsDevice(Screen screen) {
            this.screen = screen;
            this.config = new FxGraphicsConfiguration(this, screen);
        }

        @Override
        public int getType() {
            return TYPE_RASTER_SCREEN;
        }

        @Override
        public String getIDstring() {
            return (screen != null) ? "Screen:" + screen.hashCode() : "DefaultScreen";
        }

        @Override
        public GraphicsConfiguration[] getConfigurations() {
            return new GraphicsConfiguration[]{config};
        }

        @Override
        public GraphicsConfiguration getDefaultConfiguration() {
            return config;
        }
    }

    private static class FxGraphicsConfiguration extends GraphicsConfiguration {
        private final GraphicsDevice device;
        private final Screen screen;

        public FxGraphicsConfiguration(GraphicsDevice device, Screen screen) {
            this.device = device;
            this.screen = screen;
        }

        @Override
        public GraphicsDevice getDevice() {
            return device;
        }

        @Override
        public Rectangle getBounds() {
            if (screen != null) {
                javafx.geometry.Rectangle2D b = screen.getBounds();
                return new Rectangle((int) b.getMinX(), (int) b.getMinY(), (int) b.getWidth(), (int) b.getHeight());
            }
            return new Rectangle(0, 0, 1920, 1080);
        }
    }
}
