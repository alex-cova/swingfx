package swingfx.swing.border;

import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.awt.Insets;
import swingfx.awt.Rectangle;
import java.io.Serializable;

/**
 * A class that implements an empty border with no size of its own.
 */
public abstract class AbstractBorder implements Border, Serializable {
    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {}

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(0, 0, 0, 0);
    }

    public Insets getBorderInsets(Component c, Insets insets) {
        Insets in = getBorderInsets(c);
        insets.top = in.top;
        insets.left = in.left;
        insets.bottom = in.bottom;
        insets.right = in.right;
        return insets;
    }

    @Override
    public boolean isBorderOpaque() {
        return false;
    }

    public Rectangle getInteriorRectangle(Component c, int x, int y, int width, int height) {
        Insets insets = getBorderInsets(c);
        return new Rectangle(x + insets.left,
                y + insets.top,
                width - insets.right - insets.left,
                height - insets.top - insets.bottom);
    }
}
