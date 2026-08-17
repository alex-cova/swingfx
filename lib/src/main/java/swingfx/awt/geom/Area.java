package swingfx.awt.geom;

import swingfx.awt.Rectangle;
import swingfx.awt.Shape;

/**
 * An Area object stores and manipulates a resolution-independent description of an enclosed geometric space.
 */
public class Area implements Shape {

    private java.awt.geom.Area delegate;

    public Area() {
        this.delegate = new java.awt.geom.Area();
    }

    public Area(Shape s) {
        if (s instanceof Area area) {
            this.delegate = new java.awt.geom.Area(area.delegate);
        } else if (s instanceof swingfx.awt.Rectangle rect) {
            this.delegate = new java.awt.geom.Area(new java.awt.Rectangle(rect.x, rect.y, rect.width, rect.height));
        } else if (s instanceof swingfx.awt.geom.Rectangle2D rect) {
            this.delegate = new java.awt.geom.Area(new java.awt.geom.Rectangle2D.Double(
                    rect.getX(), rect.getY(), rect.getWidth(), rect.getHeight()
            ));
        } else {
            this.delegate = new java.awt.geom.Area();
        }
    }

    public void add(Area rhs) {
        if (rhs != null) delegate.add(rhs.delegate);
    }

    public void subtract(Area rhs) {
        if (rhs != null) delegate.subtract(rhs.delegate);
    }

    public void intersect(Area rhs) {
        if (rhs != null) delegate.intersect(rhs.delegate);
    }

    public void exclusiveOr(Area rhs) {
        if (rhs != null) delegate.exclusiveOr(rhs.delegate);
    }

    public boolean isEmpty() {
        return delegate.isEmpty();
    }

    public boolean isPolygonal() {
        return delegate.isPolygonal();
    }

    public boolean isRectangular() {
        return delegate.isRectangular();
    }

    public boolean isSingular() {
        return delegate.isSingular();
    }

    @Override
    public boolean contains(double x, double y) {
        return delegate.contains(x, y);
    }

    @Override
    public boolean contains(swingfx.awt.geom.Point2D p) {
        return p != null && delegate.contains(p.getX(), p.getY());
    }

    @Override
    public boolean contains(double x, double y, double width, double height) {
        return delegate.contains(x, y, width, height);
    }

    @Override
    public boolean contains(swingfx.awt.geom.Rectangle2D r) {
        return r != null && delegate.contains(r.getX(), r.getY(), r.getWidth(), r.getHeight());
    }

    @Override
    public boolean intersects(double x, double y, double width, double height) {
        return delegate.intersects(x, y, width, height);
    }

    @Override
    public boolean intersects(swingfx.awt.geom.Rectangle2D r) {
        return r != null && delegate.intersects(r.getX(), r.getY(), r.getWidth(), r.getHeight());
    }

    @Override
    public Rectangle getBounds() {
        java.awt.Rectangle b = delegate.getBounds();
        return new Rectangle(b.x, b.y, b.width, b.height);
    }

    @Override
    public swingfx.awt.geom.Rectangle2D getBounds2D() {
        java.awt.geom.Rectangle2D b = delegate.getBounds2D();
        swingfx.awt.geom.Rectangle2D r = new swingfx.awt.geom.Rectangle2D.Double();
        r.setRect(b.getX(), b.getY(), b.getWidth(), b.getHeight());
        return r;
    }
}
