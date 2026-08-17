package swingfx.awt;

import swingfx.awt.geom.AffineTransform;
import java.util.Arrays;

/**
 * This is the superclass for Paints which use a multiple color gradient to fill their raster.
 */
public abstract class MultipleGradientPaint implements Paint {

    public enum CycleMethod {
        NO_CYCLE,
        REFLECT,
        REPEAT
    }

    public enum ColorSpaceType {
        SRGB,
        LINEAR_RGB
    }

    protected final float[] fractions;
    protected final Color[] colors;
    protected final CycleMethod cycleMethod;
    protected final ColorSpaceType colorSpace;
    protected final AffineTransform gradientTransform;

    public MultipleGradientPaint(float[] fractions, Color[] colors,
                                 CycleMethod cycleMethod, ColorSpaceType colorSpace,
                                 AffineTransform gradientTransform) {
        if (fractions == null || colors == null) {
            throw new NullPointerException("Fractions and colors must not be null");
        }
        if (fractions.length != colors.length) {
            throw new IllegalArgumentException("fractions and colors must have same length");
        }
        this.fractions = Arrays.copyOf(fractions, fractions.length);
        this.colors = Arrays.copyOf(colors, colors.length);
        this.cycleMethod = cycleMethod != null ? cycleMethod : CycleMethod.NO_CYCLE;
        this.colorSpace = colorSpace != null ? colorSpace : ColorSpaceType.SRGB;
        this.gradientTransform = gradientTransform != null ? new AffineTransform(gradientTransform) : new AffineTransform();
    }

    public float[] getFractions() {
        return Arrays.copyOf(fractions, fractions.length);
    }

    public Color[] getColors() {
        return Arrays.copyOf(colors, colors.length);
    }

    public CycleMethod getCycleMethod() {
        return cycleMethod;
    }

    public ColorSpaceType getColorSpace() {
        return colorSpace;
    }

    public AffineTransform getTransform() {
        return new AffineTransform(gradientTransform);
    }

    @Override
    public int getTransparency() {
        return 3;
    }
}
