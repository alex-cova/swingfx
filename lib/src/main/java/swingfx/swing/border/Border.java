package swingfx.swing.border;

import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.awt.Insets;
import swingfx.awt.Rectangle;

/**
 * Interface suitable for describing an arbitrary border on the edges of a Swing component.
 */
public interface Border {
    void paintBorder(Component c, Graphics g, int x, int y, int width, int height);
    Insets getBorderInsets(Component c);
    boolean isBorderOpaque();
}
