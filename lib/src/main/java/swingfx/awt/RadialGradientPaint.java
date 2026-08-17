package swingfx.awt;

import swingfx.awt.geom.AffineTransform;
import swingfx.awt.geom.Point2D;
import swingfx.awt.geom.Rectangle2D;

/**
 * The RadialGradientPaint class provides a way to fill a shape with a circular radial color gradient pattern.
 */
public class RadialGradientPaint extends MultipleGradientPaint {

    private final Point2D.Float center;
    private final float radius;
    private final Point2D.Float focus;

    public RadialGradientPaint(float cx, float cy, float radius, float[] fractions, Color[] colors) {
        this(new Point2D.Float(cx, cy), radius, new Point2D.Float(cx, cy), fractions, colors, CycleMethod.NO_CYCLE);
    }

    public RadialGradientPaint(Rectangle2D gradientBounds, float[] fractions, Color[] colors, CycleMethod cycleMethod) {
        this(
                new Point2D.Double(gradientBounds.getX() + gradientBounds.getWidth() / 2.0, gradientBounds.getY() + gradientBounds.getHeight() / 2.0),
                (float) Math.max(gradientBounds.getWidth(), gradientBounds.getHeight()) / 2f,
                new Point2D.Double(gradientBounds.getX() + gradientBounds.getWidth() / 2.0, gradientBounds.getY() + gradientBounds.getHeight() / 2.0),
                fractions,
                colors,
                cycleMethod
        );
    }

    public RadialGradientPaint(Point2D center, float radius, Point2D focus, float[] fractions, Color[] colors) {
        this(center, radius, focus, fractions, colors, CycleMethod.NO_CYCLE);
    }

    public RadialGradientPaint(Point2D center, float radius, Point2D focus, float[] fractions, Color[] colors,
                               CycleMethod cycleMethod) {
        this(center, radius, focus, fractions, colors, cycleMethod, ColorSpaceType.SRGB, new AffineTransform());
    }

    public RadialGradientPaint(Point2D center, float radius, Point2D focus, float[] fractions, Color[] colors,
                               CycleMethod cycleMethod, ColorSpaceType colorSpace, AffineTransform gradientTransform) {
        super(fractions, colors, cycleMethod, colorSpace, gradientTransform);
        if (center == null || focus == null) {
            throw new NullPointerException("Arguments cannot be null");
        }
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than zero");
        }
        this.center = new Point2D.Float((float) center.getX(), (float) center.getY());
        this.radius = radius;
        this.focus = new Point2D.Float((float) focus.getX(), (float) focus.getY());
    }

    public Point2D getCenterPoint() { return new Point2D.Float(center.x, center.y); }
    public Point2D getFocusPoint() { return new Point2D.Float(focus.x, focus.y); }
    public float getRadius() { return radius; }
}
