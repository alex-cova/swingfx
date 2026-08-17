package swingfx.awt;

import javafx.stage.Screen;
import swingfx.awt.datatransfer.Clipboard;
import swingfx.awt.event.AWTEventListener;
import swingfx.swing.ImageIcon;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is the abstract superclass of every implementation in the Abstract Window Toolkit.
 */
public abstract class Toolkit {

    private static Toolkit defaultToolkit;
    protected final List<AWTEventListenerWrapper> eventListeners = new ArrayList<>();

    protected static class AWTEventListenerWrapper {
        public final AWTEventListener listener;
        public final long eventMask;

        public AWTEventListenerWrapper(AWTEventListener listener, long eventMask) {
            this.listener = listener;
            this.eventMask = eventMask;
        }
    }

    public static synchronized Toolkit getDefaultToolkit() {
        if (defaultToolkit == null) {
            defaultToolkit = new FxToolkitImpl();
        }
        return defaultToolkit;
    }

    public abstract Dimension getScreenSize();

    public abstract int getScreenResolution();

    public abstract Insets getScreenInsets(GraphicsConfiguration gc);

    public abstract Clipboard getSystemClipboard();

    public abstract void beep();

    public synchronized void addAWTEventListener(AWTEventListener listener, long eventMask) {
        if (listener != null) {
            eventListeners.add(new AWTEventListenerWrapper(listener, eventMask));
        }
    }

    public synchronized void removeAWTEventListener(AWTEventListener listener) {
        eventListeners.removeIf(w -> w.listener == listener);
    }

    public synchronized AWTEventListener[] getAWTEventListeners() {
        return eventListeners.stream().map(w -> w.listener).toArray(AWTEventListener[]::new);
    }

    public synchronized AWTEventListener[] getAWTEventListeners(long eventMask) {
        return eventListeners.stream().filter(w -> (w.eventMask & eventMask) != 0).map(w -> w.listener).toArray(AWTEventListener[]::new);
    }

    public Image getImage(String filename) {
        return new ImageIcon(filename).getImage();
    }

    public Image getImage(URL url) {
        return new ImageIcon(url).getImage();
    }

    public Image createImage(String filename) {
        return getImage(filename);
    }

    public Image createImage(URL url) {
        return getImage(url);
    }

    public Image createImage(byte[] imagedata) {
        return new ImageIcon(imagedata).getImage();
    }

    public int getMenuShortcutKeyMask() {
        return swingfx.awt.event.ActionEvent.CTRL_MASK;
    }

    public int getMenuShortcutKeyMaskEx() {
        return swingfx.awt.event.ActionEvent.CTRL_MASK;
    }

    private static class FxToolkitImpl extends Toolkit {
        @Override
        public Dimension getScreenSize() {
            try {
                Screen primary = Screen.getPrimary();
                if (primary != null) {
                    javafx.geometry.Rectangle2D bounds = primary.getBounds();
                    return new Dimension((int) bounds.getWidth(), (int) bounds.getHeight());
                }
            } catch (Exception ignored) {}
            return new Dimension(1920, 1080);
        }

        @Override
        public int getScreenResolution() {
            try {
                Screen primary = Screen.getPrimary();
                if (primary != null) {
                    return (int) primary.getDpi();
                }
            } catch (Exception ignored) {}
            return 96;
        }

        @Override
        public Insets getScreenInsets(GraphicsConfiguration gc) {
            try {
                Screen primary = Screen.getPrimary();
                if (primary != null) {
                    javafx.geometry.Rectangle2D full = primary.getBounds();
                    javafx.geometry.Rectangle2D visual = primary.getVisualBounds();
                    return new Insets(
                            (int) (visual.getMinY() - full.getMinY()),
                            (int) (visual.getMinX() - full.getMinX()),
                            (int) (full.getMaxY() - visual.getMaxY()),
                            (int) (full.getMaxX() - visual.getMaxX())
                    );
                }
            } catch (Exception ignored) {}
            return new Insets(0, 0, 0, 0);
        }

        @Override
        public Clipboard getSystemClipboard() {
            return Clipboard.getSystemClipboard();
        }

        @Override
        public void beep() {
            java.awt.Toolkit.getDefaultToolkit().beep();
        }
    }
}
