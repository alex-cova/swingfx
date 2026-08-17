package swingfx.awt.image;

import swingfx.awt.Point;
import swingfx.awt.Rectangle;

/**
 * WriteableRenderedImage is a common interface for objects which contain or can produce image data
 * in the form of Rasters and which can be modified and/or written over.
 */
public interface WritableRenderedImage extends RenderedImage {
    void addTileObserver(TileObserver to);
    void removeTileObserver(TileObserver to);
    WritableRaster getWritableTile(int tileX, int tileY);
    void releaseWritableTile(int tileX, int tileY);
    boolean isTileWritable(int tileX, int tileY);
    Point[] getWritableTileIndices();
    boolean hasTileWriters();
    void setData(Raster r);
}
