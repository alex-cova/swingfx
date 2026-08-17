package swingfx.swing.text;

import swingfx.awt.Graphics;
import swingfx.awt.Shape;
import swingfx.swing.SwingConstants;

/**
 * A very important part of the text package is the View class. As the name suggests it represents a view of the text model.
 */
public abstract class View implements SwingConstants {

    public static final int BadBreakWeight = 0;
    public static final int GoodBreakWeight = 1000;
    public static final int ExcellentBreakWeight = 2000;
    public static final int ForcedBreakWeight = 3000;

    public static final int X_AXIS = 0;
    public static final int Y_AXIS = 1;

    private Element elem;
    private View parent;

    public View(Element elem) {
        this.elem = elem;
    }

    public View getParent() {
        return parent;
    }

    public void setParent(View parent) {
        this.parent = parent;
    }

    public Element getElement() {
        return elem;
    }

    public Document getDocument() {
        return elem != null ? elem.getDocument() : null;
    }

    public int getStartOffset() {
        return elem != null ? elem.getStartOffset() : 0;
    }

    public int getEndOffset() {
        return elem != null ? elem.getEndOffset() : 0;
    }

    public abstract float getPreferredSpan(int axis);

    public float getMinimumSpan(int axis) {
        return getPreferredSpan(axis);
    }

    public float getMaximumSpan(int axis) {
        return Integer.MAX_VALUE;
    }

    public abstract void paint(Graphics g, Shape allocation);

    public void setSize(float width, float height) {}

    public abstract Shape modelToView(int pos, Shape a, Position.Bias b) throws BadLocationException;

    public abstract int viewToModel(float x, float y, Shape a, Position.Bias[] biasReturn);
}
