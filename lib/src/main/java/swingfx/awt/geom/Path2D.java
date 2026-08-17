package swingfx.awt.geom;

import swingfx.awt.Rectangle;
import swingfx.awt.Shape;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * The Path2D class provides a simple, yet flexible shape which represents an arbitrary geometric path.
 */
public abstract class Path2D implements Shape, Cloneable {

    public static final int WIND_EVEN_ODD = 0;
    public static final int WIND_NON_ZERO = 1;

    public enum SegmentType {
        MOVE_TO, LINE_TO, QUAD_TO, CURVE_TO, CLOSE
    }

    public record PathSegment(SegmentType type, double[] coords) {}

    protected final List<PathSegment> segments = new ArrayList<>();
    protected int windingRule = WIND_NON_ZERO;

    protected Path2D() {}

    public abstract void moveTo(double x, double y);
    public abstract void lineTo(double x, double y);
    public abstract void quadTo(double x1, double y1, double x2, double y2);
    public abstract void curveTo(double x1, double y1, double x2, double y2, double x3, double y3);

    public synchronized void closePath() {
        segments.add(new PathSegment(SegmentType.CLOSE, new double[0]));
    }

    public synchronized void reset() {
        segments.clear();
    }

    public synchronized int getWindingRule() {
        return windingRule;
    }

    public synchronized void setWindingRule(int rule) {
        this.windingRule = rule;
    }

    public List<PathSegment> getSegments() {
        return segments;
    }

    @Override
    public Rectangle getBounds() {
        Rectangle2D r = getBounds2D();
        return r.getBounds();
    }

    @Override
    public Rectangle2D getBounds2D() {
        if (segments.isEmpty()) return new Rectangle2D.Double();
        double minX = java.lang.Double.MAX_VALUE, minY = java.lang.Double.MAX_VALUE;
        double maxX = -java.lang.Double.MAX_VALUE, maxY = -java.lang.Double.MAX_VALUE;
        for (PathSegment seg : segments) {
            double[] coords = seg.coords();
            for (int i = 0; i < coords.length; i += 2) {
                double x = coords[i];
                double y = coords[i + 1];
                minX = Math.min(minX, x);
                minY = Math.min(minY, y);
                maxX = Math.max(maxX, x);
                maxY = Math.max(maxY, y);
            }
        }
        return new Rectangle2D.Double(minX, minY, Math.max(0, maxX - minX), Math.max(0, maxY - minY));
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

    public static class Float extends Path2D implements Serializable {
        public Float() {}
        public Float(int rule) { setWindingRule(rule); }

        @Override
        public synchronized void moveTo(double x, double y) {
            segments.add(new PathSegment(SegmentType.MOVE_TO, new double[]{x, y}));
        }

        @Override
        public synchronized void lineTo(double x, double y) {
            segments.add(new PathSegment(SegmentType.LINE_TO, new double[]{x, y}));
        }

        @Override
        public synchronized void quadTo(double x1, double y1, double x2, double y2) {
            segments.add(new PathSegment(SegmentType.QUAD_TO, new double[]{x1, y1, x2, y2}));
        }

        @Override
        public synchronized void curveTo(double x1, double y1, double x2, double y2, double x3, double y3) {
            segments.add(new PathSegment(SegmentType.CURVE_TO, new double[]{x1, y1, x2, y2, x3, y3}));
        }
    }

    public static class Double extends Path2D implements Serializable {
        public Double() {}
        public Double(int rule) { setWindingRule(rule); }

        @Override
        public synchronized void moveTo(double x, double y) {
            segments.add(new PathSegment(SegmentType.MOVE_TO, new double[]{x, y}));
        }

        @Override
        public synchronized void lineTo(double x, double y) {
            segments.add(new PathSegment(SegmentType.LINE_TO, new double[]{x, y}));
        }

        @Override
        public synchronized void quadTo(double x1, double y1, double x2, double y2) {
            segments.add(new PathSegment(SegmentType.QUAD_TO, new double[]{x1, y1, x2, y2}));
        }

        @Override
        public synchronized void curveTo(double x1, double y1, double x2, double y2, double x3, double y3) {
            segments.add(new PathSegment(SegmentType.CURVE_TO, new double[]{x1, y1, x2, y2, x3, y3}));
        }
    }
}
