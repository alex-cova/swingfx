package swingfx.swing.plaf;

import swingfx.awt.Dimension;
import swingfx.awt.Graphics;
import swingfx.swing.JComponent;

/**
 * The base class for all pluggable look-and-feel (UI) delegate objects.
 */
public abstract class ComponentUI {

    public ComponentUI() {}

    public void installUI(JComponent c) {}

    public void uninstallUI(JComponent c) {}

    public void paint(Graphics g, JComponent c) {}

    public void update(Graphics g, JComponent c) {
        if (c.isOpaque()) {
            g.setColor(c.getBackground());
            g.fillRect(0, 0, c.getWidth(), c.getHeight());
        }
        paint(g, c);
    }

    public Dimension getPreferredSize(JComponent c) {
        return null;
    }

    public Dimension getMinimumSize(JComponent c) {
        return getPreferredSize(c);
    }

    public Dimension getMaximumSize(JComponent c) {
        return getPreferredSize(c);
    }

    public boolean contains(JComponent c, int x, int y) {
        return c.inside(x, y);
    }

    public static ComponentUI createUI(JComponent c) {
        throw new Error("ComponentUI.createUI not implemented.");
    }
}
