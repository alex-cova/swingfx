package swingfx.swing.plaf;

import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.awt.Insets;
import swingfx.swing.border.Border;
import java.io.Serializable;

/**
 * A wrapper for a Border that implements UIResource.
 */
public class BorderUIResource implements Border, UIResource, Serializable {

    private final Border delegate;

    public BorderUIResource(Border delegate) {
        this.delegate = delegate;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        if (delegate != null) {
            delegate.paintBorder(c, g, x, y, width, height);
        }
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return delegate != null ? delegate.getBorderInsets(c) : new Insets(0, 0, 0, 0);
    }

    @Override
    public boolean isBorderOpaque() {
        return delegate != null && delegate.isBorderOpaque();
    }
}
