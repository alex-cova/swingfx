package swingfx.swing.text;

import java.io.Serializable;

/**
 * A single tab stop in a TabSet.
 */
public class TabStop implements Serializable {
    public static final int ALIGN_LEFT = 0;
    public static final int ALIGN_RIGHT = 1;
    public static final int ALIGN_CENTER = 2;
    public static final int ALIGN_DECIMAL = 3;
    public static final int ALIGN_BAR = 4;

    public static final int LEAD_NONE = 0;
    public static final int LEAD_DOTS = 1;
    public static final int LEAD_HYPHENS = 2;
    public static final int LEAD_UNDERLINE = 3;
    public static final int LEAD_THICKLINE = 4;
    public static final int LEAD_EQUALS = 5;

    private final float position;
    private final int alignment;
    private final int leader;

    public TabStop(float pos) {
        this(pos, ALIGN_LEFT, LEAD_NONE);
    }

    public TabStop(float pos, int align, int leader) {
        this.position = pos;
        this.alignment = align;
        this.leader = leader;
    }

    public float getPosition() {
        return position;
    }

    public int getAlignment() {
        return alignment;
    }

    public int getLeader() {
        return leader;
    }
}
