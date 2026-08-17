package swingfx.swing.border;

import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.awt.Insets;

/**
 * A composite Border class used to compose two Border objects into a single border.
 */
public class CompoundBorder extends AbstractBorder {
    protected Border outsideBorder;
    protected Border insideBorder;

    public CompoundBorder() {
        this(null, null);
    }

    public CompoundBorder(Border outsideBorder, Border insideBorder) {
        this.outsideBorder = outsideBorder;
        this.insideBorder = insideBorder;
    }

    @Override
    public boolean isBorderOpaque() {
        return (outsideBorder != null && outsideBorder.isBorderOpaque()) &&
                (insideBorder != null && insideBorder.isBorderOpaque());
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        int px = x, py = y, pw = width, ph = height;
        if (outsideBorder != null) {
            outsideBorder.paintBorder(c, g, px, py, pw, ph);
            Insets insets = outsideBorder.getBorderInsets(c);
            px += insets.left;
            py += insets.top;
            pw -= (insets.left + insets.right);
            ph -= (insets.top + insets.bottom);
        }
        if (insideBorder != null) {
            insideBorder.paintBorder(c, g, px, py, pw, ph);
        }
    }

    @Override
    public Insets getBorderInsets(Component c) {
        Insets in = new Insets(0, 0, 0, 0);
        if (outsideBorder != null) {
            Insets out = outsideBorder.getBorderInsets(c);
            in.top += out.top; in.left += out.left; in.bottom += out.bottom; in.right += out.right;
        }
        if (insideBorder != null) {
            Insets inb = insideBorder.getBorderInsets(c);
            in.top += inb.top; in.left += inb.left; in.bottom += inb.bottom; in.right += inb.right;
        }
        return in;
    }

    public Border getOutsideBorder() { return outsideBorder; }
    public Border getInsideBorder() { return insideBorder; }
}
