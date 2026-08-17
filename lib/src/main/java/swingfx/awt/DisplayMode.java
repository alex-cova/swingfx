package swingfx.awt;

import java.io.Serializable;

/**
 * The DisplayMode class encapsulates the bit depth, height, width, and refresh rate of a GraphicsDevice.
 */
public final class DisplayMode implements Serializable {
    public static final int BIT_DEPTH_MULTI = -1;
    public static final int REFRESH_RATE_UNKNOWN = 0;

    private final int width;
    private final int height;
    private final int bitDepth;
    private final int refreshRate;

    public DisplayMode(int width, int height, int bitDepth, int refreshRate) {
        this.width = width;
        this.height = height;
        this.bitDepth = bitDepth;
        this.refreshRate = refreshRate;
    }

    public int getHeight() { return height; }
    public int getWidth() { return width; }
    public int getBitDepth() { return bitDepth; }
    public int getRefreshRate() { return refreshRate; }

    @Override
    public boolean equals(Object dm) {
        if (dm instanceof DisplayMode d) {
            return (d.width == width && d.height == height && d.bitDepth == bitDepth && d.refreshRate == refreshRate);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return width + height + bitDepth + refreshRate;
    }

    @Override
    public String toString() {
        return width + "x" + height + " " + bitDepth + "bpp @" + refreshRate + "Hz";
    }
}
