package swingfx.swing.text;

import swingfx.awt.FontMetrics;
import swingfx.awt.Graphics;

/**
 * A collection of static methods that treat text with tabs and model positioning.
 */
public class Utilities {

    public static int drawTabbedText(Segment s, int x, int y, Graphics g, TabExpander e, int startOffset) {
        if (s == null || s.array == null) return x;
        String str = new String(s.array, s.offset, s.count);
        g.drawString(str, x, y);
        FontMetrics fm = g.getFontMetrics();
        return x + (fm != null ? fm.stringWidth(str) : 10 * str.length());
    }

    public static int getTabbedTextWidth(Segment s, FontMetrics metrics, int x, TabExpander e, int startOffset) {
        if (s == null || s.array == null) return 0;
        String str = new String(s.array, s.offset, s.count);
        return metrics != null ? metrics.stringWidth(str) : 10 * str.length();
    }

    public static int getTabbedTextOffset(Segment s, FontMetrics metrics, int x0, int x, TabExpander e, int startOffset) {
        if (s == null || s.array == null) return 0;
        int width = getTabbedTextWidth(s, metrics, x0, e, startOffset);
        if (x >= x0 + width) return s.count;
        return 0;
    }

    public static int getRowStart(JTextComponent c, int offs) throws BadLocationException {
        String text = c.getText();
        if (offs < 0 || offs > text.length()) throw new BadLocationException("Invalid offset", offs);
        int lastNl = text.lastIndexOf('\n', offs - 1);
        return (lastNl != -1) ? lastNl + 1 : 0;
    }

    public static int getRowEnd(JTextComponent c, int offs) throws BadLocationException {
        String text = c.getText();
        if (offs < 0 || offs > text.length()) throw new BadLocationException("Invalid offset", offs);
        int nextNl = text.indexOf('\n', offs);
        return (nextNl != -1) ? nextNl : text.length();
    }

    public static int getWordStart(JTextComponent c, int offs) throws BadLocationException {
        String text = c.getText();
        if (offs < 0 || offs > text.length()) throw new BadLocationException("Invalid offset", offs);
        int pos = offs;
        while (pos > 0 && Character.isLetterOrDigit(text.charAt(pos - 1))) {
            pos--;
        }
        return pos;
    }

    public static int getWordEnd(JTextComponent c, int offs) throws BadLocationException {
        String text = c.getText();
        if (offs < 0 || offs > text.length()) throw new BadLocationException("Invalid offset", offs);
        int pos = offs;
        while (pos < text.length() && Character.isLetterOrDigit(text.charAt(pos))) {
            pos++;
        }
        return pos;
    }
}
