package swingfx.awt;

import swingfx.awt.geom.Point2D;
import swingfx.awt.geom.Rectangle2D;

/**
 * The Shape interface provides definitions for objects that represent some form of geometric outline.
 */
public interface Shape {
    Rectangle getBounds();
    Rectangle2D getBounds2D();
    boolean contains(double x, double y);
    boolean contains(Point2D p);
    boolean intersects(double x, double y, double w, double h);
    boolean intersects(Rectangle2D r);
    boolean contains(double x, double y, double w, double h);
    boolean contains(Rectangle2D r);
}
