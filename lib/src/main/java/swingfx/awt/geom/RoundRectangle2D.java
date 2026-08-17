package swingfx.awt.geom;

import swingfx.awt.Rectangle;
import swingfx.awt.Shape;
import java.io.Serializable;

/**
 * The RoundRectangle2D class defines a rectangle with rounded corners defined by a location (x,y),
 * a dimension (w x h), and the width and height of an arc with which to round the corners.
 */
public abstract class RoundRectangle2D implements Shape, Cloneable {

    protected RoundRectangle2D() {}

    public abstract double getArcWidth();
    public abstract double getArcHeight();
    public abstract void setRoundRect(double x, double y, double w, double h, double arcW, double arcH);
    public abstract double getX();
    public abstract double getY();
    public abstract double getWidth();
    public abstract double getHeight();
    public abstract boolean isEmpty();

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
        return (x >= getX() && y >= getY() && x < getX() + getWidth() && y < getY() + getHeight());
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
        return intersects(r.getX(), r.getY(), r.getWidth(), r.getHeight());
    }

    @Override
    public boolean contains(double x, double y, double w, double h) {
        return getBounds2D().contains(x, y, w, h);
    }

    @Override
    public boolean contains(Rectangle2D r) {
        return contains(r.getX(), r.getY(), r.getWidth(), r.getHeight());
    }

    public static class Double extends RoundRectangle2D implements Serializable {
        public double x, y, width, height, arcwidth, archeight;

        public Double() {}
        public Double(double x, double y, double w, double h, double arcW, double arcH) {
            setRoundRect(x, y, w, h, arcW, arcH);
        }

        @Override public double getX() { return x; }
        @Override public double getY() { return y; }
        @Override public double getWidth() { return width; }
        @Override public double getHeight() { return height; }
        @Override public double getArcWidth() { return arcwidth; }
        @Override public double getArcHeight() { return archeight; }
        @Override public boolean isEmpty() { return (width <= 0.0 || height <= 0.0); }

        @Override
        public void setRoundRect(double x, double y, double w, double h, double arcW, double arcH) {
            this.x = x; this.y = y; this.width = w; this.height = h;
            this.arcwidth = arcW; this.archeight = arcH;
        }
    }

    public static class Float extends RoundRectangle2D implements Serializable {
        public float x, y, width, height, arcwidth, archeight;

        public Float() {}
        public Float(float x, float y, float w, float h, float arcW, float arcH) {
            setRoundRect(x, y, w, h, arcW, arcH);
        }

        @Override public double getX() { return x; }
        @Override public double getY() { return y; }
        @Override public double getWidth() { return width; }
        @Override public double getHeight() { return height; }
        @Override public double getArcWidth() { return arcwidth; }
        @Override public double getArcHeight() { return archeight; }
        @Override public boolean isEmpty() { return (width <= 0.0f || height <= 0.0f); }

        @Override
        public void setRoundRect(double x, double y, double w, double h, double arcW, double arcH) {
            this.x = (float) x; this.y = (float) y; this.width = (float) w; this.height = (float) h;
            this.arcwidth = (float) arcW; this.archeight = (float) arcH;
        }
    }
}
