package swingfx.awt.font;

import java.io.Serializable;

/**
 * The NumericShaper class is used to convert Latin-1 (European) digits to other Unicode decimal digits.
 */
public final class NumericShaper implements Serializable {
    public static final int EUROPEAN = 1;
    public static final int ARABIC = 2;
    public static final int EASTERN_ARABIC = 4;
    public static final int DEVANAGARI = 8;
    public static final int BENGALI = 16;
    public static final int GURMUKHI = 32;
    public static final int GUJARATI = 64;
    public static final int ORIYA = 128;
    public static final int TAMIL = 256;
    public static final int TELUGU = 512;
    public static final int KANNADA = 1024;
    public static final int MALAYALAM = 2048;
    public static final int THAI = 4096;
    public static final int LAO = 8192;
    public static final int TIBETAN = 16384;
    public static final int MYANMAR = 32768;
    public static final int ETHIOPIC = 65536;
    public static final int KHMER = 131072;
    public static final int MONGOLIAN = 262144;
    public static final int ALL_RANGES = 524287;

    private final int key;

    private NumericShaper(int key) {
        this.key = key;
    }

    public static NumericShaper getShaper(int singleRange) {
        return new NumericShaper(singleRange);
    }

    public static NumericShaper getContextualShaper(int ranges) {
        return new NumericShaper(ranges);
    }

    public void shape(char[] text, int start, int count) {
        // Simple shaper
    }

    public boolean isContextual() {
        return (key & (key - 1)) != 0;
    }

    public int getRanges() {
        return key;
    }
}
