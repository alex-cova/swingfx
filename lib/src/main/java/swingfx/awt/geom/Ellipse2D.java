package swingfx.awt.geom;

import swingfx.awt.Rectangle;
import swingfx.awt.Shape;
import java.io.Serializable;

/**
 * Ellipse2D describes an ellipse defined by a framing rectangle.
 */
public abstract class Ellipse2D implements Shape, Cloneable {

    protected Ellipse2D() {}

    public abstract double getX();
    public abstract double getY();
    public abstract double getWidth();
    public abstract double getHeight();
    public abstract boolean isEmpty();
    public abstract void setFrame(double x, double y, double w, double h);

    @Override
    public Rectangle getBounds() {
        return getBounds2D().getBounds();
    }

    @Override
    public Rectangle2D getBounds2D() {
        return new Rectangle2D.Double(getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public boolean contains(double x, double y) {
        double ellw = getWidth();
        if (ellw <= 0.0) return false;
        double normx = (x - getX()) / ellw - 0.5;
        double ellh = getHeight();
        if (ellh <= 0.0) return false;
        double normy = (y - getY()) / ellh - 0.5;
        return (normx * normx + normy * normy) <= 0.25;
    }

    @Override
    public boolean contains(Point2D p) {
        return contains(p.getX(), p.getY());
    }

    @Override
    public boolean intersects(double x, double y, double w, double h) {
        if (w <= 0.0 || h <= 0.0) return false;
        return getBounds2D().intersects(x, y, w, h);
    }

    @Override
    public boolean intersects(Rectangle2D r) {
        return intersects(r.getX(), r.getY(), r.getWidth(), r.getHeight());
    }

    @Override
    public boolean contains(double x, double y, double w, double h) {
        return contains(x, y) && contains(x + w, y) && contains(x, y + h) && contains(x + w, y + h);
    }

    @Override
    public boolean contains(Rectangle2D r) {
        return contains(r.getX(), r.getY(), r.getWidth(), r.getHeight());
    }

    @Override
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    public static class Float extends Ellipse2D implements Serializable {
        public float x;
        public float y;
        public float width;
        public float height;

        public Float() {}
        public Float(float x, float y, float w, float h) {
            setFrame(x, y, w, h);
        }

        @Override public double getX() { return x; }
        @Override public double getY() { return y; }
        @Override public double getWidth() { return width; }
        @Override public double getHeight() { return height; }
        @Override public boolean isEmpty() { return (width <= 0.0f) || (height <= 0.0f); }

        @Override
        public void setFrame(double x, double y, double w, double h) {
            this.x = (float) x;
            this.y = (float) y;
            this.width = (float) w;
            this.height = (float) h;
        }
    }

    public static class Double extends Ellipse2D implements Serializable {
        public double x;
        public double y;
        public double width;
        public double height;

        public Double() {}
        public Double(double x, double y, double w, double h) {
            setFrame(x, y, w, h);
        }

        @Override public double getX() { return x; }
        @Override public double getY() { return y; }
        @Override public double getWidth() { return width; }
        @Override public double getHeight() { return height; }
        @Override public boolean isEmpty() { return (width <= 0.0) || (height <= 0.0); }

        @Override
        public void setFrame(double x, double y, double w, double h) {
            this.x = x;
            this.y = y;
            this.width = w;
            this.height = h;
        }
    }
}
