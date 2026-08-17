package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.Dimension;
import swingfx.awt.Image;
import swingfx.awt.Rectangle;
import java.util.HashMap;
import java.util.Map;

/**
 * This class manages repaint requests, allowing the number of repaints to be minimized,
 * for example by collapsing multiple requests into a single repaint.
 */
public class RepaintManager {

    private static final Map<Thread, RepaintManager> managers = new HashMap<>();
    private static RepaintManager defaultManager = new RepaintManager();
    private boolean doubleBufferingEnabled = true;

    public static RepaintManager currentManager(Component c) {
        return defaultManager;
    }

    public static void setCurrentManager(RepaintManager aRepaintManager) {
        defaultManager = aRepaintManager != null ? aRepaintManager : new RepaintManager();
    }

    public synchronized void addDirtyRegion(JComponent c, int x, int y, int w, int h) {
        if (c != null) {
            c.repaint(x, y, w, h);
        }
    }

    public Rectangle getDirtyRegion(JComponent aComponent) {
        return (aComponent != null) ? new Rectangle(0, 0, aComponent.getWidth(), aComponent.getHeight()) : new Rectangle();
    }

    public void markCompletelyDirty(JComponent aComponent) {
        if (aComponent != null) {
            aComponent.repaint();
        }
    }

    public void markCompletelyClean(JComponent aComponent) {}

    public boolean isCompletelyDirty(JComponent aComponent) {
        return true;
    }

    public boolean isDoubleBufferingEnabled() {
        return doubleBufferingEnabled;
    }

    public void setDoubleBufferingEnabled(boolean aFlag) {
        this.doubleBufferingEnabled = aFlag;
    }

    public void paintDirtyRegions() {}
}
