package swingfx.awt.image;

import swingfx.awt.RenderingHints;
import swingfx.awt.geom.Point2D;
import swingfx.awt.geom.Rectangle2D;

/**
 * This interface describes single-input/single-output operations performed on Raster objects.
 */
public interface RasterOp {
    WritableRaster filter(Raster src, WritableRaster dest);
    Rectangle2D getBounds2D(Raster src);
    WritableRaster createCompatibleDestRaster(Raster src);
    Point2D getPoint2D(Point2D srcPt, Point2D dstPt);
    RenderingHints getRenderingHints();
}
