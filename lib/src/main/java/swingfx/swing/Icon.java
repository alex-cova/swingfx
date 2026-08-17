package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.Graphics;

/**
 * A small fixed size picture, typically used to decorate components.
 */
public interface Icon {

    void paintIcon(Component c, Graphics g, int x, int y);

    int getIconWidth();

    int getIconHeight();
}
