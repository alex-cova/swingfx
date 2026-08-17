package swingfx.awt;

import java.util.Objects;

/**
 * Implements basic alpha compositing rules for combining source and destination pixels.
 */
public final class AlphaComposite implements Composite {
    public static final int CLEAR = 1;
    public static final int SRC = 2;
    public static final int DST = 9;
    public static final int SRC_OVER = 3;
    public static final int DST_OVER = 4;
    public static final int SRC_IN = 5;
    public static final int DST_IN = 6;
    public static final int SRC_OUT = 7;
    public static final int DST_OUT = 8;
    public static final int SRC_ATOP = 10;
    public static final int DST_ATOP = 11;
    public static final int XOR = 12;

    public static final AlphaComposite Clear = new AlphaComposite(CLEAR);
    public static final AlphaComposite Src = new AlphaComposite(SRC);
    public static final AlphaComposite Dst = new AlphaComposite(DST);
    public static final AlphaComposite SrcOver = new AlphaComposite(SRC_OVER);
    public static final AlphaComposite DstOver = new AlphaComposite(DST_OVER);
    public static final AlphaComposite SrcIn = new AlphaComposite(SRC_IN);
    public static final AlphaComposite DstIn = new AlphaComposite(DST_IN);
    public static final AlphaComposite SrcOut = new AlphaComposite(SRC_OUT);
    public static final AlphaComposite DstOut = new AlphaComposite(DST_OUT);
    public static final AlphaComposite SrcAtop = new AlphaComposite(SRC_ATOP);
    public static final AlphaComposite DstAtop = new AlphaComposite(DST_ATOP);
    public static final AlphaComposite Xor = new AlphaComposite(XOR);

    private final int rule;
    private final float extraAlpha;

    private AlphaComposite(int rule) {
        this(rule, 1.0f);
    }

    private AlphaComposite(int rule, float extraAlpha) {
        if (rule < CLEAR || rule > XOR) {
            throw new IllegalArgumentException("Unknown rule: " + rule);
        }
        if (extraAlpha < 0.0f || extraAlpha > 1.0f) {
            throw new IllegalArgumentException("extraAlpha must be between 0 and 1: " + extraAlpha);
        }
        this.rule = rule;
        this.extraAlpha = extraAlpha;
    }

    public static AlphaComposite getInstance(int rule) {
        return switch (rule) {
            case CLEAR -> Clear;
            case SRC -> Src;
            case DST -> Dst;
            case SRC_OVER -> SrcOver;
            case DST_OVER -> DstOver;
            case SRC_IN -> SrcIn;
            case DST_IN -> DstIn;
            case SRC_OUT -> SrcOut;
            case DST_OUT -> DstOut;
            case SRC_ATOP -> SrcAtop;
            case DST_ATOP -> DstAtop;
            case XOR -> Xor;
            default -> throw new IllegalArgumentException("Unknown rule: " + rule);
        };
    }

    public static AlphaComposite getInstance(int rule, float alpha) {
        if (alpha == 1.0f) {
            return getInstance(rule);
        }
        return new AlphaComposite(rule, alpha);
    }

    public float getAlpha() {
        return extraAlpha;
    }

    public int getRule() {
        return rule;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof AlphaComposite ac) {
            return rule == ac.rule && Float.compare(extraAlpha, ac.extraAlpha) == 0;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(rule, extraAlpha);
    }
}
