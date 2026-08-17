package swingfx.awt.image;

import swingfx.awt.RenderingHints;
import swingfx.awt.geom.Point2D;
import swingfx.awt.geom.Rectangle2D;

/**
 * This class implements a convolution from the source to the destination.
 */
public class ConvolveOp implements BufferedImageOp {

    public static final int EDGE_ZERO_FILL = 0;
    public static final int EDGE_NO_OP = 1;

    private final Kernel kernel;
    private final int edgeHint;
    private final RenderingHints hints;

    public ConvolveOp(Kernel kernel, int edgeHint, RenderingHints hints) {
        this.kernel = kernel;
        this.edgeHint = edgeHint;
        this.hints = hints;
    }

    public ConvolveOp(Kernel kernel) {
        this(kernel, EDGE_ZERO_FILL, null);
    }

    public int getEdgeCondition() {
        return edgeHint;
    }

    public final Kernel getKernel() {
        return (Kernel) kernel.clone();
    }

    @Override
    public BufferedImage filter(swingfx.awt.BufferedImage src, swingfx.awt.BufferedImage dst) {
        if (src == null) throw new NullPointerException("src image is null");
        if (src == dst) throw new IllegalArgumentException("src cannot be == dst");

        int width = src.getWidth();
        int height = src.getHeight();

        if (dst == null) {
            dst = createCompatibleDestImage(src, null);
        }

        int kw = kernel.getWidth();
        int kh = kernel.getHeight();
        int kx = kernel.getXOrigin();
        int ky = kernel.getYOrigin();
        float[] kdata = kernel.getKernelData(null);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (x < kx || x >= width - (kw - 1 - kx) || y < ky || y >= height - (kh - 1 - ky)) {
                    if (edgeHint == EDGE_NO_OP) {
                        dst.setRGB(x, y, src.getRGB(x, y));
                    } else {
                        dst.setRGB(x, y, 0);
                    }
                    continue;
                }

                float r = 0, g = 0, b = 0, a = 0;
                int kidx = 0;
                for (int ky_i = 0; ky_i < kh; ky_i++) {
                    int srcY = y - ky + ky_i;
                    for (int kx_i = 0; kx_i < kw; kx_i++) {
                        int srcX = x - kx + kx_i;
                        int argb = src.getRGB(srcX, srcY);
                        float weight = kdata[kidx++];

                        int sa = (argb >> 24) & 0xff;
                        int sr = (argb >> 16) & 0xff;
                        int sg = (argb >> 8) & 0xff;
                        int sb = argb & 0xff;

                        a += sa * weight;
                        r += sr * weight;
                        g += sg * weight;
                        b += sb * weight;
                    }
                }

                int ia = Math.min(255, Math.max(0, Math.round(a)));
                int ir = Math.min(255, Math.max(0, Math.round(r)));
                int ig = Math.min(255, Math.max(0, Math.round(g)));
                int ib = Math.min(255, Math.max(0, Math.round(b)));

                int dstArgb = (ia << 24) | (ir << 16) | (ig << 8) | ib;
                dst.setRGB(x, y, dstArgb);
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
