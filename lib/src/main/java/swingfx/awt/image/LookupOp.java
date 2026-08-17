package swingfx.awt.image;

import swingfx.awt.RenderingHints;
import swingfx.awt.geom.Point2D;
import swingfx.awt.geom.Rectangle2D;

/**
 * This class implements a lookup operation from the source to the destination.
 */
public class LookupOp implements BufferedImageOp {

    private final LookupTable ltable;
    private final RenderingHints hints;

    public LookupOp(LookupTable lookup, RenderingHints hints) {
        this.ltable = lookup;
        this.hints = hints;
    }

    public final LookupTable getTable() {
        return ltable;
    }

    @Override
    public BufferedImage filter(swingfx.awt.BufferedImage src, swingfx.awt.BufferedImage dst) {
        if (src == null) throw new NullPointerException("src image is null");
        int width = src.getWidth();
        int height = src.getHeight();

        if (dst == null) {
            dst = createCompatibleDestImage(src, null);
        }

        int[] pixel = new int[4];
        int[] outPixel = new int[4];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int argb = src.getRGB(x, y);
                pixel[0] = (argb >> 16) & 0xff; // R
                pixel[1] = (argb >> 8) & 0xff;  // G
                pixel[2] = argb & 0xff;         // B
                pixel[3] = (argb >> 24) & 0xff; // A

                ltable.lookupPixel(pixel, outPixel);

                int r = Math.min(255, Math.max(0, outPixel[0]));
                int g = Math.min(255, Math.max(0, outPixel[1]));
                int b = Math.min(255, Math.max(0, outPixel[2]));
                int a = (ltable.getNumComponents() > 3) ? Math.min(255, Math.max(0, outPixel[3])) : pixel[3];

                dst.setRGB(x, y, (a << 24) | (r << 16) | (g << 8) | b);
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
