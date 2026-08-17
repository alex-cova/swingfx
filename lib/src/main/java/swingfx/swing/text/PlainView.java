package swingfx.swing.text;

import swingfx.awt.Color;
import swingfx.awt.FontMetrics;
import swingfx.awt.Graphics;
import swingfx.awt.Rectangle;
import swingfx.awt.Shape;

/**
 * Implements View interface for a simple multi-line text view that has only one font and color.
 */
public class PlainView extends View implements TabExpander {

    protected FontMetrics metrics;
    protected Element longLine;
    protected LineBuffer lineBuffer;
    protected int tabSize = 8;
    protected int tabBase = 0;

    static class LineBuffer {
        char[] buffer = new char[128];
    }

    public PlainView(Element elem) {
        super(elem);
    }

    protected Segment getLineBuffer() {
        return new Segment();
    }

    public int getTabSize() {
        return tabSize;
    }

    @Override
    public float nextTabStop(float x, int tabOffset) {
        if (tabSize == 0) return x;
        int ntabs = (((int) x - tabBase) / tabSize);
        return tabBase + ((ntabs + 1) * tabSize);
    }

    @Override
    public float getPreferredSpan(int axis) {
        return 100.0f;
    }

    @Override
    public void paint(Graphics g, Shape a) {
        Rectangle alloc = (a instanceof Rectangle r) ? r : a.getBounds();
        try {
            drawUnselectedText(g, 0, getDocument().getLength(), alloc.x, alloc.y + 15);
        } catch (BadLocationException e) {
            // ignore
        }
    }

    @Override
    public Shape modelToView(int pos, Shape a, Position.Bias b) throws BadLocationException {
        Rectangle alloc = a.getBounds();
        return new Rectangle(alloc.x, alloc.y, 1, 15);
    }

    @Override
    public int viewToModel(float x, float y, Shape a, Position.Bias[] biasReturn) {
        biasReturn[0] = Position.Bias.Forward;
        return 0;
    }

    protected void drawLine(int lineIndex, Graphics g, int x, int y) throws BadLocationException {
        Element line = getElement().getElement(lineIndex);
        if (line != null) {
            drawUnselectedText(g, line.getStartOffset(), line.getEndOffset(), x, y);
        }
    }

    protected int drawUnselectedText(Graphics g, int p0, int p1, int x, int y) throws BadLocationException {
        try {
            String text = getDocument().getText(p0, p1 - p0);
            g.drawString(text, x, y);
            return x + (g.getFontMetrics() != null ? g.getFontMetrics().stringWidth(text) : 10 * text.length());
        } catch (BadLocationException e) {
            return x;
        }
    }

    protected int drawSelectedText(Graphics g, int p0, int p1, int x, int y) throws BadLocationException {
        return drawUnselectedText(g, p0, p1, x, y);
    }
}
