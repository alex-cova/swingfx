package swingfx.awt.geom;

import java.io.Serializable;
import java.util.Objects;

/**
 * The Point2D class defines a point representing a location in (x,y) coordinate space.
 */
public abstract class Point2D implements Cloneable {

    protected Point2D() {}

    public abstract double getX();
    public abstract double getY();
    public abstract void setLocation(double x, double y);

    public void setLocation(Point2D p) {
        setLocation(p.getX(), p.getY());
    }

    public static double distanceSq(double x1, double y1, double x2, double y2) {
        double dx = x1 - x2;
        double dy = y1 - y2;
        return (dx * dx + dy * dy);
    }

    public static double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(distanceSq(x1, y1, x2, y2));
    }

    public double distanceSq(double px, double py) {
        return distanceSq(getX(), getY(), px, py);
    }

    public double distanceSq(Point2D pt) {
        return distanceSq(getX(), getY(), pt.getX(), pt.getY());
    }

    public double distance(double px, double py) {
        return distance(getX(), getY(), px, py);
    }

    public double distance(Point2D pt) {
        return distance(getX(), getY(), pt.getX(), pt.getY());
    }

    @Override
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(getX(), getY());
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Point2D pt) {
            return getX() == pt.getX() && getY() == pt.getY();
        }
        return super.equals(obj);
    }

    public static class Float extends Point2D implements Serializable {
        public float x;
        public float y;

        public Float() {}
        public Float(float x, float y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public double getX() { return x; }
        @Override
        public double getY() { return y; }
        @Override
        public void setLocation(double x, double y) {
            this.x = (float) x;
            this.y = (float) y;
        }
        public void setLocation(float x, float y) {
            this.x = x;
            this.y = y;
        }
        @Override
        public String toString() {
            return "Point2D.Float[" + x + ", " + y + "]";
        }
    }

    public static class Double extends Point2D implements Serializable {
        public double x;
        public double y;

        public Double() {}
        public Double(double x, double y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public double getX() { return x; }
        @Override
        public double getY() { return y; }
        @Override
        public void setLocation(double x, double y) {
            this.x = x;
            this.y = y;
        }
        @Override
        public String toString() {
            return "Point2D.Double[" + x + ", " + y + "]";
        }
    }
}
