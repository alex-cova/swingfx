package swingfx.awt.image;

/**
 * The DirectColorModel class is a ColorModel class that works with pixel values that represent RGB color and alpha components.
 */
public class DirectColorModel extends ColorModel {
    private final int red_mask;
    private final int green_mask;
    private final int blue_mask;
    private final int alpha_mask;

    private final int red_offset;
    private final int green_offset;
    private final int blue_offset;
    private final int alpha_offset;

    public DirectColorModel(int bits, int rmask, int gmask, int bmask, int amask) {
        super(bits);
        this.red_mask = rmask;
        this.green_mask = gmask;
        this.blue_mask = bmask;
        this.alpha_mask = amask;
        this.hasAlpha = (amask != 0);

        this.red_offset = Integer.numberOfTrailingZeros(rmask);
        this.green_offset = Integer.numberOfTrailingZeros(gmask);
        this.blue_offset = Integer.numberOfTrailingZeros(bmask);
        this.alpha_offset = (amask != 0) ? Integer.numberOfTrailingZeros(amask) : 0;
    }

    public DirectColorModel(int bits, int rmask, int gmask, int bmask) {
        this(bits, rmask, gmask, bmask, 0);
    }

    public final int getRedMask() {
        return red_mask;
    }

    public final int getGreenMask() {
        return green_mask;
    }

    public final int getBlueMask() {
        return blue_mask;
    }

    public final int getAlphaMask() {
        return alpha_mask;
    }

    @Override
    public final int getRed(int pixel) {
        return (red_mask != 0) ? ((pixel & red_mask) >>> red_offset) : 0;
    }

    @Override
    public final int getGreen(int pixel) {
        return (green_mask != 0) ? ((pixel & green_mask) >>> green_offset) : 0;
    }

    @Override
    public final int getBlue(int pixel) {
        return (blue_mask != 0) ? ((pixel & blue_mask) >>> blue_offset) : 0;
    }

    @Override
    public final int getAlpha(int pixel) {
        return (alpha_mask != 0) ? ((pixel & alpha_mask) >>> alpha_offset) : 255;
    }
}
