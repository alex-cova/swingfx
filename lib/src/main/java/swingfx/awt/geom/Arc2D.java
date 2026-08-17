package swingfx.awt.geom;

import swingfx.awt.Rectangle;
import swingfx.awt.Shape;
import java.io.Serializable;

/**
 * Arc2D is the abstract superclass for all objects that store a 2D arc defined by a bounding rectangle,
 * start angle, angular extent (length of the arc), and a closure type.
 */
public abstract class Arc2D implements Shape, Cloneable {
    public static final int OPEN = 0;
    public static final int CHORD = 1;
    public static final int PIE = 2;

    private int type = OPEN;

    protected Arc2D() {
        this(OPEN);
    }

    protected Arc2D(int type) {
        setArcType(type);
    }

    public int getArcType() { return type; }
    public void setArcType(int type) {
        if (type < OPEN || type > PIE) {
            throw new IllegalArgumentException("invalid type: " + type);
        }
        this.type = type;
    }

    public abstract double getX();
    public abstract double getY();
    public abstract double getWidth();
    public abstract double getHeight();
    public abstract double getAngleStart();
    public abstract double getAngleExtent();
    public abstract boolean isEmpty();
    public abstract void setArc(double x, double y, double w, double h, double angSt, double angExt, int closure);

    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) getX(), (int) getY(), (int) getWidth(), (int) getHeight());
    }

    @Override
    public Rectangle2D getBounds2D() {
        return new Rectangle2D.Double(getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public boolean contains(double x, double y) {
        return getBounds2D().contains(x, y);
    }

    @Override
    public boolean contains(Point2D p) {
        return contains(p.getX(), p.getY());
    }

    @Override
    public boolean intersects(double x, double y, double w, double h) {
        return getBounds2D().intersects(x, y, w, h);
    }

    @Override
    public boolean intersects(Rectangle2D r) {
        return getBounds2D().intersects(r);
    }

    @Override
    public boolean contains(double x, double y, double w, double h) {
        return getBounds2D().contains(x, y, w, h);
    }

    @Override
    public boolean contains(Rectangle2D r) {
        return getBounds2D().contains(r);
    }

    public static class Double extends Arc2D implements Serializable {
        public double x, y, width, height, start, extent;

        public Double() { super(OPEN); }
        public Double(int type) { super(type); }
        public Double(double x, double y, double w, double h, double start, double extent, int type) {
            super(type);
            setArc(x, y, w, h, start, extent, type);
        }

        @Override public double getX() { return x; }
        @Override public double getY() { return y; }
        @Override public double getWidth() { return width; }
        @Override public double getHeight() { return height; }
        @Override public double getAngleStart() { return start; }
        @Override public double getAngleExtent() { return extent; }
        @Override public boolean isEmpty() { return (width <= 0.0 || height <= 0.0); }

        @Override
        public void setArc(double x, double y, double w, double h, double angSt, double angExt, int closure) {
            setArcType(closure);
            this.x = x; this.y = y; this.width = w; this.height = h;
            this.start = angSt; this.extent = angExt;
        }
    }

    public static class Float extends Arc2D implements Serializable {
        public float x, y, width, height, start, extent;

        public Float() { super(OPEN); }
        public Float(int type) { super(type); }
        public Float(float x, float y, float w, float h, float start, float extent, int type) {
            super(type);
            setArc(x, y, w, h, start, extent, type);
        }

        @Override public double getX() { return x; }
        @Override public double getY() { return y; }
        @Override public double getWidth() { return width; }
        @Override public double getHeight() { return height; }
        @Override public double getAngleStart() { return start; }
        @Override public double getAngleExtent() { return extent; }
        @Override public boolean isEmpty() { return (width <= 0.0f || height <= 0.0f); }

        @Override
        public void setArc(double x, double y, double w, double h, double angSt, double angExt, int closure) {
            setArcType(closure);
            this.x = (float) x; this.y = (float) y; this.width = (float) w; this.height = (float) h;
            this.start = (float) angSt; this.extent = (float) angExt;
        }
    }
}
