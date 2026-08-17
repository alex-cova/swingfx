package swingfx.awt.image;

import swingfx.awt.RenderingHints;
import swingfx.awt.geom.Point2D;
import swingfx.awt.geom.Rectangle2D;

/**
 * This interface describes single-input/single-output operations performed on BufferedImage objects.
 */
public interface BufferedImageOp {
    BufferedImage filter(swingfx.awt.BufferedImage src, swingfx.awt.BufferedImage dest);
    Rectangle2D getBounds2D(swingfx.awt.BufferedImage src);
    BufferedImage createCompatibleDestImage(swingfx.awt.BufferedImage src, ColorModel destCM);
    Point2D getPoint2D(Point2D srcPt, Point2D dstPt);
    RenderingHints getRenderingHints();
}
