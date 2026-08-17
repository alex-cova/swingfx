package swingfx.swing.border;

import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.awt.Insets;
import java.io.Serializable;

/**
 * A class which provides an empty, transparent border which takes up space but does no drawing.
 */
public class EmptyBorder extends AbstractBorder implements Serializable {
    protected int top, left, bottom, right;

    public EmptyBorder(int top, int left, int bottom, int right) {
        this.top = top;
        this.left = left;
        this.bottom = bottom;
        this.right = right;
    }

    public EmptyBorder(Insets borderInsets) {
        this(borderInsets.top, borderInsets.left, borderInsets.bottom, borderInsets.right);
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(top, left, bottom, right);
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        insets.left = left;
        insets.top = top;
        insets.right = right;
        insets.bottom = bottom;
        return insets;
    }

    public Insets getBorderInsets() {
        return new Insets(top, left, bottom, right);
    }

    @Override
    public boolean isBorderOpaque() {
        return false;
    }
}
