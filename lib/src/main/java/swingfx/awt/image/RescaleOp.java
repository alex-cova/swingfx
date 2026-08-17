package swingfx.awt.image;

import swingfx.awt.RenderingHints;
import swingfx.awt.geom.Point2D;
import swingfx.awt.geom.Rectangle2D;

/**
 * This class performs a pixel-by-pixel rescaling of the data in the source image
 * by multiplying the pixel values for each channel by a scale factor and then adding an offset.
 */
public class RescaleOp implements BufferedImageOp {

    private final float[] scaleFactors;
    private final float[] offsets;
    private final RenderingHints hints;

    public RescaleOp(float[] scaleFactors, float[] offsets, RenderingHints hints) {
        this.scaleFactors = scaleFactors.clone();
        this.offsets = offsets.clone();
        this.hints = hints;
    }

    public RescaleOp(float scaleFactor, float offset, RenderingHints hints) {
        this.scaleFactors = new float[]{scaleFactor};
        this.offsets = new float[]{offset};
        this.hints = hints;
    }

    public final float[] getScaleFactors(float[] scaleFactors) {
        if (scaleFactors == null) scaleFactors = new float[this.scaleFactors.length];
        System.arraycopy(this.scaleFactors, 0, scaleFactors, 0, Math.min(this.scaleFactors.length, scaleFactors.length));
        return scaleFactors;
    }

    public final float[] getOffsets(float[] offsets) {
        if (offsets == null) offsets = new float[this.offsets.length];
        System.arraycopy(this.offsets, 0, offsets, 0, Math.min(this.offsets.length, offsets.length));
        return offsets;
    }

    public final int getNumFactors() {
        return scaleFactors.length;
    }

    @Override
    public BufferedImage filter(swingfx.awt.BufferedImage src, swingfx.awt.BufferedImage dst) {
        if (src == null) throw new NullPointerException("src image is null");
        int width = src.getWidth();
        int height = src.getHeight();

        if (dst == null) {
            dst = createCompatibleDestImage(src, null);
        }

        boolean single = (scaleFactors.length == 1);
        float rScale = scaleFactors[0];
        float rOff = offsets[0];
        float gScale = single ? rScale : scaleFactors[1];
        float gOff = single ? rOff : offsets[1];
        float bScale = single ? rScale : scaleFactors[2];
        float bOff = single ? rOff : offsets[2];
        float aScale = (scaleFactors.length > 3) ? scaleFactors[3] : 1.0f;
        float aOff = (offsets.length > 3) ? offsets[3] : 0.0f;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int argb = src.getRGB(x, y);
                int a = (argb >> 24) & 0xff;
                int r = (argb >> 16) & 0xff;
                int g = (argb >> 8) & 0xff;
                int b = argb & 0xff;

                int nr = Math.min(255, Math.max(0, Math.round(r * rScale + rOff)));
                int ng = Math.min(255, Math.max(0, Math.round(g * gScale + gOff)));
                int nb = Math.min(255, Math.max(0, Math.round(b * bScale + bOff)));
                int na = (scaleFactors.length > 3) ? Math.min(255, Math.max(0, Math.round(a * aScale + aOff))) : a;

                dst.setRGB(x, y, (na << 24) | (nr << 16) | (ng << 8) | nb);
            }
        }
        return (BufferedImage) dst;
    }

    @Override
    public Rectangle2D getBounds2D(swingfx.awt.BufferedImage src) {
        return new Rectangle2D.Double(0, 0, src.getWidth(), src.getHeight());
    }

    @Override
    public BufferedImage createCompatibleDestImage(swingfx.awt.BufferedImage src, ColorModel destCM) {
        return new BufferedImage(src.getWidth(), src.getHeight(), src.getType());
    }

    @Override
    public Point2D getPoint2D(Point2D srcPt, Point2D dstPt) {
        if (dstPt == null) dstPt = new Point2D.Double();
        dstPt.setLocation(srcPt.getX(), srcPt.getY());
        return dstPt;
    }

    @Override
    public RenderingHints getRenderingHints() {
        return hints;
    }
}
