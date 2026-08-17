package swingfx.awt;

import java.util.Arrays;
import java.util.Objects;

/**
 * The BasicStroke class defines a basic set of rendering attributes for the outlines of graphics primitives.
 */
public class BasicStroke implements Stroke {
    public static final int JOIN_MITER = 0;
    public static final int JOIN_ROUND = 1;
    public static final int JOIN_BEVEL = 2;

    public static final int CAP_BUTT = 0;
    public static final int CAP_ROUND = 1;
    public static final int CAP_SQUARE = 2;

    private final float width;
    private final int cap;
    private final int join;
    private final float miterlimit;
    private final float[] dash;
    private final float dash_phase;

    public BasicStroke(float width, int cap, int join, float miterlimit, float[] dash, float dash_phase) {
        if (width < 0.0f) {
            throw new IllegalArgumentException("negative width");
        }
        if (cap != CAP_BUTT && cap != CAP_ROUND && cap != CAP_SQUARE) {
            throw new IllegalArgumentException("illegal cap");
        }
        if (join != JOIN_MITER && join != JOIN_ROUND && join != JOIN_BEVEL) {
            throw new IllegalArgumentException("illegal join");
        }
        if (join == JOIN_MITER && miterlimit < 1.0f) {
            throw new IllegalArgumentException("miter limit < 1");
        }
        if (dash != null) {
            if (dash_phase < 0.0f) {
                throw new IllegalArgumentException("negative dash phase");
            }
            boolean allzero = true;
            for (float d : dash) {
                if (d < 0.0f) throw new IllegalArgumentException("negative dash length");
                if (d > 0.0f) allzero = false;
            }
            if (allzero) throw new IllegalArgumentException("dash lengths all zero");
        }
        this.width = width;
        this.cap = cap;
        this.join = join;
        this.miterlimit = miterlimit;
        this.dash = (dash != null) ? dash.clone() : null;
        this.dash_phase = dash_phase;
    }

    public BasicStroke(float width, int cap, int join, float miterlimit) {
        this(width, cap, join, miterlimit, null, 0.0f);
    }

    public BasicStroke(float width, int cap, int join) {
        this(width, cap, join, 10.0f, null, 0.0f);
    }

    public BasicStroke(float width) {
        this(width, CAP_SQUARE, JOIN_MITER, 10.0f, null, 0.0f);
    }

    public BasicStroke() {
        this(1.0f, CAP_SQUARE, JOIN_MITER, 10.0f, null, 0.0f);
    }

    public float getLineWidth() { return width; }
    public int getEndCap() { return cap; }
    public int getLineJoin() { return join; }
    public float getMiterLimit() { return miterlimit; }
    public float[] getDashArray() { return (dash != null) ? dash.clone() : null; }
    public float getDashPhase() { return dash_phase; }

    @Override
    public Shape createStrokedShape(Shape p) {
        return p;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof BasicStroke bs) {
            return width == bs.width &&
                    cap == bs.cap &&
                    join == bs.join &&
                    miterlimit == bs.miterlimit &&
                    dash_phase == bs.dash_phase &&
                    Arrays.equals(dash, bs.dash);
        }
        return false;
    }

    @Override
    public int hashCode() {
        int hash = Objects.hash(width, cap, join, miterlimit, dash_phase);
        return 31 * hash + Arrays.hashCode(dash);
    }
}
