package swingfx.awt.image;

/**
 * The IndexColorModel class is a ColorModel class that works with pixel values consisting of a single sample
 * that is an index into a fixed colormap.
 */
public class IndexColorModel extends ColorModel {
    private final int[] rgb;
    private final int map_size;
    private int transparent_index = -1;

    public IndexColorModel(int bits, int size, byte[] r, byte[] g, byte[] b) {
        super(bits);
        this.map_size = size;
        this.rgb = new int[size];
        this.hasAlpha = false;
        for (int i = 0; i < size; i++) {
            this.rgb[i] = 0xff000000 | ((r[i] & 0xff) << 16) | ((g[i] & 0xff) << 8) | (b[i] & 0xff);
        }
    }

    public IndexColorModel(int bits, int size, byte[] r, byte[] g, byte[] b, int trans) {
        this(bits, size, r, g, b);
        this.transparent_index = trans;
        if (trans >= 0 && trans < size) {
            this.hasAlpha = true;
            this.rgb[trans] = 0x00000000;
        }
    }

    public final int getMapSize() {
        return map_size;
    }

    public final int getTransparentPixel() {
        return transparent_index;
    }

    @Override
    public final int getRed(int pixel) {
        return (rgb[pixel] >> 16) & 0xff;
    }

    @Override
    public final int getGreen(int pixel) {
        return (rgb[pixel] >> 8) & 0xff;
    }

    @Override
    public final int getBlue(int pixel) {
        return rgb[pixel] & 0xff;
    }

    @Override
    public final int getAlpha(int pixel) {
        return (rgb[pixel] >> 24) & 0xff;
    }

    @Override
    public final int getRGB(int pixel) {
        return rgb[pixel];
    }
}
