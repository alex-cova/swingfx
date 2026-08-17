package swingfx.awt.geom;

import swingfx.awt.Shape;

/**
 * The GeneralPath class represents a geometric path constructed from straight lines, and quadratic and cubic (Bézier) curves.
 */
public class GeneralPath extends Path2D.Float {

    public GeneralPath() {
        super();
    }

    public GeneralPath(int rule) {
        super(rule);
    }

    public GeneralPath(Shape s) {
        super();
        if (s != null) {
            Rectangle2D r = s.getBounds2D();
            moveTo(r.getX(), r.getY());
            lineTo(r.getX() + r.getWidth(), r.getY());
            lineTo(r.getX() + r.getWidth(), r.getY() + r.getHeight());
            lineTo(r.getX(), r.getY() + r.getHeight());
            closePath();
        }
    }
}
