package swingfx.awt.font;

/**
 * The LineMetrics class allows access to the metrics needed to layout characters along a line
 * and to layout of a set of lines.
 */
public abstract class LineMetrics {
    public abstract int getNumChars();
    public abstract float getAscent();
    public abstract float getDescent();
    public abstract float getLeading();
    public abstract float getHeight();
    public abstract int getBaselineIndex();
    public abstract float[] getBaselineOffsets();
    public abstract float getStrikethroughOffset();
    public abstract float getStrikethroughThickness();
    public abstract float getUnderlineOffset();
    public abstract float getUnderlineThickness();
}
