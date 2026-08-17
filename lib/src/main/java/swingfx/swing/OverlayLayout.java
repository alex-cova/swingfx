package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.Container;
import swingfx.awt.Dimension;
import swingfx.awt.Insets;
import swingfx.awt.LayoutManager2;
import java.io.Serializable;

/**
 * A layout manager to arrange components on top of each other.
 */
public class OverlayLayout implements LayoutManager2, Serializable {
    private final Container target;

    public OverlayLayout(Container target) {
        this.target = target;
    }

    public Container getTarget() { return target; }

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
                w = Math.max(w, d.width);
                h = Math.max(h, d.height);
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

    @Override public float getLayoutAlignmentX(Container target) { return 0.5f; }
    @Override public float getLayoutAlignmentY(Container target) { return 0.5f; }
    @Override public void invalidateLayout(Container target) {}

    @Override
    public void layoutContainer(Container target) {
        Insets insets = target.getInsets();
        int w = target.getWidth() - (insets.left + insets.right);
        int h = target.getHeight() - (insets.top + insets.bottom);
        int count = target.getComponentCount();
        for (int i = 0; i < count; i++) {
            Component c = target.getComponent(i);
            c.setBounds(insets.left, insets.top, w, h);
        }
    }
}
