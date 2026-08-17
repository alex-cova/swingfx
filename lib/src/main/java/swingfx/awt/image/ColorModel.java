package swingfx.awt.image;

import swingfx.awt.Color;
import swingfx.awt.Transparency;

/**
 * The ColorModel abstract class encapsulates the methods for translating a pixel value to color components.
 */
public abstract class ColorModel implements Transparency {
    protected int pixel_bits;
    protected int[] nBits;
    protected int transparency = TRANSLUCENT;
    protected boolean hasAlpha;
    protected boolean isAlphaPremultiplied;

    public ColorModel(int bits) {
        this.pixel_bits = bits;
    }

    public static ColorModel getRGBdefault() {
        return new DirectColorModel(32, 0x00ff0000, 0x0000ff00, 0x000000ff, 0xff000000);
    }

    public boolean hasAlpha() {
        return hasAlpha;
    }

    public boolean isAlphaPremultiplied() {
        return isAlphaPremultiplied;
    }

    public int getPixelSize() {
        return pixel_bits;
    }

    public int getTransparency() {
        return transparency;
    }

    public abstract int getRed(int pixel);
    public abstract int getGreen(int pixel);
    public abstract int getBlue(int pixel);
    public abstract int getAlpha(int pixel);

    public int getRGB(int pixel) {
        return (getAlpha(pixel) << 24) | (getRed(pixel) << 16) | (getGreen(pixel) << 8) | getBlue(pixel);
    }
}
