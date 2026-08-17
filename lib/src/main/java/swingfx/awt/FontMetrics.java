package swingfx.awt;

import javafx.scene.text.Text;
import java.io.Serializable;

/**
 * The FontMetrics class defines a font metrics object, which encapsulates information about
 * the rendering of a particular font on a particular screen.
 */
public class FontMetrics implements Serializable {
    protected Font font;

    public FontMetrics(Font font) {
        this.font = font != null ? font : new Font(Font.DIALOG, Font.PLAIN, 12);
    }

    public Font getFont() {
        return font;
    }

    public int getLeading() {
        return (int) Math.ceil(font.getSize2D() * 0.05);
    }

    public int getAscent() {
        return (int) Math.ceil(font.getSize2D() * 0.85);
    }

    public int getDescent() {
        return (int) Math.ceil(font.getSize2D() * 0.20);
    }

    public int getHeight() {
        return getLeading() + getAscent() + getDescent();
    }

    public int stringWidth(String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        try {
            Text text = new Text(str);
            text.setFont(font.toFxFont());
            return (int) Math.ceil(text.getLayoutBounds().getWidth());
        } catch (Throwable t) {
            // Fallback estimation if toolkit not initialized
            return (int) Math.ceil(str.length() * (font.getSize2D() * 0.6));
        }
    }

    public int charWidth(char ch) {
        return stringWidth(String.valueOf(ch));
    }

    public int charWidth(int codePoint) {
        return stringWidth(new String(Character.toChars(codePoint)));
    }

    public int charsWidth(char[] data, int off, int len) {
        return stringWidth(new String(data, off, len));
    }

    public swingfx.awt.geom.Rectangle2D getStringBounds(String str, Graphics context) {
        int width = stringWidth(str);
        int height = getHeight();
        return new swingfx.awt.geom.Rectangle2D.Float(0, -getAscent(), width, height);
    }

    public swingfx.awt.geom.Rectangle2D getStringBounds(String str, int beginIndex, int limit, Graphics context) {
        return getStringBounds(str.substring(beginIndex, limit), context);
    }

    public swingfx.awt.geom.Rectangle2D getStringBounds(char[] chars, int beginIndex, int limit, Graphics context) {
        return getStringBounds(new String(chars, beginIndex, limit - beginIndex), context);
    }
}
