package swingfx.awt;

import swingfx.awt.geom.AffineTransform;
import swingfx.awt.geom.Point2D;

/**
 * The LinearGradientPaint class provides a way to fill a Shape with a linear color gradient pattern.
 */
public class LinearGradientPaint extends MultipleGradientPaint {

    private final Point2D.Float start;
    private final Point2D.Float end;

    public LinearGradientPaint(float startX, float startY, float endX, float endY,
                               float[] fractions, Color[] colors) {
        this(new Point2D.Float(startX, startY), new Point2D.Float(endX, endY),
                fractions, colors, CycleMethod.NO_CYCLE);
    }

    public LinearGradientPaint(Point2D start, Point2D end, float[] fractions, Color[] colors) {
        this(start, end, fractions, colors, CycleMethod.NO_CYCLE);
    }

    public LinearGradientPaint(Point2D start, Point2D end, float[] fractions, Color[] colors,
                               CycleMethod cycleMethod) {
        this(start, end, fractions, colors, cycleMethod, ColorSpaceType.SRGB, new AffineTransform());
    }

    public LinearGradientPaint(Point2D start, Point2D end, float[] fractions, Color[] colors,
                               CycleMethod cycleMethod, ColorSpaceType colorSpace, AffineTransform gradientTransform) {
        super(fractions, colors, cycleMethod, colorSpace, gradientTransform);
        if (start == null || end == null) {
            throw new NullPointerException("Start and end points must not be null");
        }
        this.start = new Point2D.Float((float) start.getX(), (float) start.getY());
        this.end = new Point2D.Float((float) end.getX(), (float) end.getY());
    }

    public Point2D getStartPoint() {
        return new Point2D.Float(start.x, start.y);
    }

    public Point2D getEndPoint() {
        return new Point2D.Float(end.x, end.y);
    }
}
