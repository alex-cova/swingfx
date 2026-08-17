package swingfx.awt.image;

import javafx.scene.image.WritableImage;
import java.util.Hashtable;

/**
 * Standard AWT package alias for BufferedImage in java.awt.image.
 */
public class BufferedImage extends swingfx.awt.BufferedImage {

    public BufferedImage(int width, int height, int imageType) {
        super(width, height, imageType);
    }

    public BufferedImage(int width, int height, int imageType, IndexColorModel cm) {
        super(width, height, imageType);
    }

    public BufferedImage(ColorModel cm, WritableRaster raster, boolean isRasterPremultiplied, Hashtable<?, ?> properties) {
        super(raster != null ? raster.getWidth() : 1, raster != null ? raster.getHeight() : 1, TYPE_INT_ARGB);
    }

    public BufferedImage(WritableImage writableImage) {
        super(writableImage);
    }
}
