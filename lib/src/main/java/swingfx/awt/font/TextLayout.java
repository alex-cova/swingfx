package swingfx.awt.font;

import swingfx.awt.Font;
import swingfx.awt.FontMetrics;
import swingfx.awt.Graphics2D;
import swingfx.awt.Shape;
import swingfx.awt.geom.AffineTransform;
import swingfx.awt.geom.Rectangle2D;
import java.text.AttributedCharacterIterator;

/**
 * TextLayout is an immutable graphical representation of styled character data.
 */
public final class TextLayout implements Cloneable {

    private final String string;
    private final Font font;
    private final FontRenderContext frc;
    private final FontMetrics metrics;

    public TextLayout(String string, Font font, FontRenderContext frc) {
        if (string == null) throw new IllegalArgumentException("string cannot be null");
        if (font == null) throw new IllegalArgumentException("font cannot be null");
        if (frc == null) throw new IllegalArgumentException("frc cannot be null");
        this.string = string;
        this.font = font;
        this.frc = frc;
        this.metrics = new FontMetrics(font);
    }

    public TextLayout(AttributedCharacterIterator text, FontRenderContext frc) {
        if (text == null) throw new IllegalArgumentException("text cannot be null");
        if (frc == null) throw new IllegalArgumentException("frc cannot be null");
        StringBuilder sb = new StringBuilder();
        for (char c = text.first(); c != AttributedCharacterIterator.DONE; c = text.next()) {
            sb.append(c);
        }
        this.string = sb.toString();
        Font f = (Font) text.getAttribute(TextAttribute.FONT);
        this.font = (f != null) ? f : new Font(Font.DIALOG, Font.PLAIN, 12);
        this.frc = frc;
        this.metrics = new FontMetrics(this.font);
    }

    public float getAscent() {
        return metrics.getAscent();
    }

    public float getDescent() {
        return metrics.getDescent();
    }

    public float getLeading() {
        return metrics.getLeading();
    }

    public float getAdvance() {
        return metrics.stringWidth(string);
    }

    public float getVisibleAdvance() {
        return getAdvance();
    }

    public Rectangle2D getBounds() {
        return new Rectangle2D.Float(0, -getAscent(), getAdvance(), getAscent() + getDescent());
    }

    public Shape getOutline(AffineTransform tx) {
        Rectangle2D b = getBounds();
        return (tx != null) ? tx.createTransformedShape(b) : b;
    }

    public void draw(Graphics2D g2, float x, float y) {
        Font oldFont = g2.getFont();
        g2.setFont(font);
        g2.drawString(string, x, y);
        g2.setFont(oldFont);
    }

    public int getCharacterCount() {
        return string.length();
    }

    public boolean isLeftToRight() {
        return true;
    }

    @Override
    public Object clone() {
        return this;
    }
}
