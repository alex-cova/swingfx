package swingfx.awt.image;

import swingfx.awt.Graphics2D;
import swingfx.awt.RenderingHints;
import swingfx.awt.geom.AffineTransform;
import swingfx.awt.geom.Point2D;
import swingfx.awt.geom.Rectangle2D;

/**
 * This class uses an affine transform to perform a linear mapping from 2D coordinates in the source image
 * to 2D coordinates in the destination image.
 */
public class AffineTransformOp implements BufferedImageOp {

    public static final int TYPE_NEAREST_NEIGHBOR = 1;
    public static final int TYPE_BILINEAR = 2;
    public static final int TYPE_BICUBIC = 3;

    private final AffineTransform xform;
    private final int interpolationType;
    private final RenderingHints hints;

    public AffineTransformOp(AffineTransform xform, RenderingHints hints) {
        this.xform = (AffineTransform) xform.clone();
        this.hints = hints;
        this.interpolationType = TYPE_NEAREST_NEIGHBOR;
    }

    public AffineTransformOp(AffineTransform xform, int interpolationType) {
        this.xform = (AffineTransform) xform.clone();
        this.interpolationType = interpolationType;
        this.hints = null;
    }

    public final int getInterpolationType() {
        return interpolationType;
    }

    public final AffineTransform getTransform() {
        return (AffineTransform) xform.clone();
    }

    @Override
    public BufferedImage filter(swingfx.awt.BufferedImage src, swingfx.awt.BufferedImage dst) {
        if (src == null) throw new NullPointerException("src image is null");
        if (src == dst) throw new IllegalArgumentException("src cannot be == dst");

        Rectangle2D bounds = getBounds2D(src);
        int dw = Math.max(1, (int) Math.ceil(bounds.getWidth()));
        int dh = Math.max(1, (int) Math.ceil(bounds.getHeight()));

        if (dst == null) {
            dst = new BufferedImage(dw, dh, src.getType());
        }

        Graphics2D g2 = dst.createGraphics();
        if (hints != null) {
            g2.addRenderingHints(hints);
        }
        g2.drawImage(src, xform, null);
        g2.dispose();

        return (BufferedImage) dst;
    }

    @Override
    public Rectangle2D getBounds2D(swingfx.awt.BufferedImage src) {
        Rectangle2D srcBounds = new Rectangle2D.Double(0, 0, src.getWidth(), src.getHeight());
        return xform.createTransformedShape(srcBounds).getBounds2D();
    }

    @Override
    public BufferedImage createCompatibleDestImage(swingfx.awt.BufferedImage src, ColorModel destCM) {
        Rectangle2D r = getBounds2D(src);
        return new BufferedImage(Math.max(1, (int) Math.ceil(r.getWidth())),
                Math.max(1, (int) Math.ceil(r.getHeight())),
                src.getType());
    }

    @Override
    public Point2D getPoint2D(Point2D srcPt, Point2D dstPt) {
        return xform.transform(srcPt, dstPt);
    }

    @Override
    public RenderingHints getRenderingHints() {
        return hints;
    }
}
