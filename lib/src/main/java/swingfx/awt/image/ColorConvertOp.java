package swingfx.awt.image;

import swingfx.awt.RenderingHints;
import swingfx.awt.color.ColorSpace;
import swingfx.awt.geom.Point2D;
import swingfx.awt.geom.Rectangle2D;

/**
 * This class performs a pixel-by-pixel color conversion of the data in the source image.
 */
public class ColorConvertOp implements BufferedImageOp, RasterOp {

    private final ColorSpace srcSpace;
    private final ColorSpace dstSpace;
    private final RenderingHints hints;

    public ColorConvertOp(RenderingHints hints) {
        this(null, null, hints);
    }

    public ColorConvertOp(ColorSpace cspace, RenderingHints hints) {
        this(null, cspace, hints);
    }

    public ColorConvertOp(ColorSpace srcCspace, ColorSpace dstCspace, RenderingHints hints) {
        this.srcSpace = srcCspace;
        this.dstSpace = dstCspace != null ? dstCspace : ColorSpace.getInstance(ColorSpace.CS_sRGB);
        this.hints = hints;
    }

    @Override
    public BufferedImage filter(swingfx.awt.BufferedImage src, swingfx.awt.BufferedImage dest) {
        if (src == null) throw new NullPointerException("Source image cannot be null");
        if (dest == null) {
            dest = createCompatibleDestImage(src, null);
        }
        int w = src.getWidth();
        int h = src.getHeight();

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int rgb = src.getRGB(x, y);
                if (dstSpace.getType() == ColorSpace.TYPE_GRAY) {
                    int a = (rgb >> 24) & 0xff;
                    int r = (rgb >> 16) & 0xff;
                    int g = (rgb >> 8) & 0xff;
                    int b = rgb & 0xff;
                    int gray = (int) (0.299 * r + 0.587 * g + 0.114 * b);
                    int outRgb = (a << 24) | (gray << 16) | (gray << 8) | gray;
                    dest.setRGB(x, y, outRgb);
                } else {
                    dest.setRGB(x, y, rgb);
                }
            }
        }
        return (BufferedImage) dest;
    }

    @Override
    public Rectangle2D getBounds2D(swingfx.awt.BufferedImage src) {
        return new Rectangle2D.Double(0, 0, src.getWidth(), src.getHeight());
    }

    @Override
    public BufferedImage createCompatibleDestImage(swingfx.awt.BufferedImage src, ColorModel destCM) {
        return new BufferedImage(src.getWidth(), src.getHeight(),
                dstSpace.getType() == ColorSpace.TYPE_GRAY ? BufferedImage.TYPE_BYTE_GRAY : BufferedImage.TYPE_INT_ARGB);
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

    @Override
    public WritableRaster filter(Raster src, WritableRaster dest) {
        return (dest != null) ? dest : src.createCompatibleWritableRaster();
    }

    @Override
    public Rectangle2D getBounds2D(Raster src) {
        return new Rectangle2D.Double(0, 0, src.getWidth(), src.getHeight());
    }

    @Override
    public WritableRaster createCompatibleDestRaster(Raster src) {
        return src.createCompatibleWritableRaster();
    }
}
