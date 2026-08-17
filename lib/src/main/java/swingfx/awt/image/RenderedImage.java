package swingfx.awt.image;

import swingfx.awt.Rectangle;

/**
 * RenderedImage is a common interface for objects which contain or can produce image data in the form of Rasters.
 */
public interface RenderedImage {
    int getWidth();
    int getHeight();
    int getMinX();
    int getMinY();
    int getNumXTiles();
    int getNumYTiles();
    int getMinTileX();
    int getMinTileY();
    int getTileWidth();
    int getTileHeight();
    int getTileGridXOffset();
    int getTileGridYOffset();
    Raster getData();
    Raster getData(Rectangle rect);
    Raster getTile(int tileX, int tileY);
    ColorModel getColorModel();
    SampleModel getSampleModel();
}
