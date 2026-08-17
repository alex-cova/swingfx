package swingfx.swing;

import swingfx.awt.Graphics2D;

/**
 * A painting delegate. The Painter interface defines exactly one method,
 * paint, which handles the drawing for a given object on a given Graphics2D instance.
 */
public interface Painter<T> {
    void paint(Graphics2D g, T object, int width, int height);
}
