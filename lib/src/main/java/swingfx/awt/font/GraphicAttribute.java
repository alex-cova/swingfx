package swingfx.awt.font;

import swingfx.awt.Graphics2D;
import swingfx.awt.Shape;
import swingfx.awt.geom.AffineTransform;
import swingfx.awt.geom.Rectangle2D;

/**
 * This class is used in conjunction with the CHAR_REPLACEMENT attribute.
 */
public abstract class GraphicAttribute {
    public static final int TOP_ALIGNMENT = -1;
    public static final int BOTTOM_ALIGNMENT = -2;
    public static final int ROMAN_BASELINE = 0;
    public static final int CENTER_BASELINE = 1;
    public static final int HANGING_BASELINE = 2;

    private final int alignment;

    protected GraphicAttribute(int alignment) {
        this.alignment = alignment;
    }

    public abstract float getAscent();
    public abstract float getDescent();
    public abstract float getAdvance();

    public Rectangle2D getBounds() {
        float ascent = getAscent();
        return new Rectangle2D.Float(0, -ascent, getAdvance(), ascent + getDescent());
    }

    public Shape getOutline(AffineTransform tx) {
        Shape b = getBounds();
        return (tx != null) ? tx.createTransformedShape(b) : b;
    }

    public abstract void draw(Graphics2D graphics, float x, float y);

    public final int getAlignment() {
        return alignment;
    }

    public int getJustificationInfo() {
        return 0;
    }
}
