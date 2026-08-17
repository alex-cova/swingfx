package swingfx.awt;

import swingfx.awt.geom.AffineTransform;
import swingfx.awt.image.BufferedImage;
import swingfx.awt.image.ColorModel;
import swingfx.awt.image.DirectColorModel;

/**
 * The GraphicsConfiguration class describes the characteristics of a graphics destination such as a printer or monitor.
 */
public abstract class GraphicsConfiguration {

    protected GraphicsConfiguration() {}

    public abstract GraphicsDevice getDevice();

    public BufferedImage createCompatibleImage(int width, int height) {
        return new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    }

    public BufferedImage createCompatibleImage(int width, int height, int transparency) {
        return new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    }

    public ColorModel getColorModel() {
        return ColorModel.getRGBdefault();
    }

    public ColorModel getColorModel(int transparency) {
        return ColorModel.getRGBdefault();
    }

    public AffineTransform getDefaultTransform() {
        return new AffineTransform();
    }

    public AffineTransform getNormalizingTransform() {
        return new AffineTransform();
    }

    public abstract Rectangle getBounds();
}
