package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.Container;
import swingfx.awt.Dimension;
import swingfx.awt.Insets;
import swingfx.awt.LayoutManager2;
import java.io.Serializable;

/**
 * A layout manager that allows multiple components to be laid out either vertically or horizontally.
 */
public class BoxLayout implements LayoutManager2, Serializable {
    public static final int X_AXIS = 0;
    public static final int Y_AXIS = 1;
    public static final int LINE_AXIS = 2;
    public static final int PAGE_AXIS = 3;

    private final int axis;
    private final Container target;

    public BoxLayout(Container target, int axis) {
        if (axis < 0 || axis > 3) {
            throw new IllegalArgumentException("Invalid axis");
        }
        this.target = target;
        this.axis = axis;
    }

    public final int getAxis() { return axis; }
    public final Container getTarget() { return target; }

    @Override public void addLayoutComponent(String name, Component comp) {}
    @Override public void removeLayoutComponent(Component comp) {}
    @Override public void addLayoutComponent(Component comp, Object constraints) {}

    @Override
    public Dimension preferredLayoutSize(Container target) {
        Insets insets = target.getInsets();
        int w = 0, h = 0;
        int count = target.getComponentCount();

        for (int i = 0; i < count; i++) {
            Component c = target.getComponent(i);
            if (c.isVisible()) {
                Dimension d = c.getPreferredSize();
                if (axis == X_AXIS || axis == LINE_AXIS) {
                    w += d.width;
                    h = Math.max(h, d.height);
                } else {
                    w = Math.max(w, d.width);
                    h += d.height;
                }
            }
        }
        return new Dimension(w + insets.left + insets.right, h + insets.top + insets.bottom);
    }

    @Override
    public Dimension minimumLayoutSize(Container target) {
        return preferredLayoutSize(target);
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Short.MAX_VALUE, Short.MAX_VALUE);
    }

    @Override
    public float getLayoutAlignmentX(Container target) { return 0.5f; }

    @Override
    public float getLayoutAlignmentY(Container target) { return 0.5f; }

    @Override
    public void invalidateLayout(Container target) {}

    @Override
    public void layoutContainer(Container target) {
        Insets insets = target.getInsets();
        int availW = target.getWidth() - (insets.left + insets.right);
        int availH = target.getHeight() - (insets.top + insets.bottom);
        int count = target.getComponentCount();

        if (axis == X_AXIS || axis == LINE_AXIS) {
            int curX = insets.left;
            for (int i = 0; i < count; i++) {
                Component c = target.getComponent(i);
                if (c.isVisible()) {
                    Dimension d = c.getPreferredSize();
                    int compH = Math.min(availH, d.height);
                    int compY = insets.top + (availH - compH) / 2;
                    c.setBounds(curX, compY, d.width, compH);
                    curX += d.width;
                }
            }
        } else {
            int curY = insets.top;
            for (int i = 0; i < count; i++) {
                Component c = target.getComponent(i);
                if (c.isVisible()) {
                    Dimension d = c.getPreferredSize();
                    int compW = Math.min(availW, d.width);
                    int compX = insets.left + (availW - compW) / 2;
                    c.setBounds(compX, curY, compW, d.height);
                    curY += d.height;
                }
            }
        }
    }
}
