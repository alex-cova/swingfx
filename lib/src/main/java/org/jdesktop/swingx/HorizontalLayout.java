package org.jdesktop.swingx;

import swingfx.awt.*;

import java.io.Serializable;

/**
 * A layout manager that arranges components horizontally, one after the other,
 * each taking its preferred width.
 * Drop-in replacement for org.jdesktop.swingx.HorizontalLayout.
 */
public class HorizontalLayout implements LayoutManager, Serializable {

    private int gap;

    public HorizontalLayout() {
        this(0);
    }

    public HorizontalLayout(int gap) {
        this.gap = gap;
    }

    public int getGap() {
        return gap;
    }

    public void setGap(int gap) {
        this.gap = gap;
    }

    @Override
    public void addLayoutComponent(String name, Component comp) {
    }

    @Override
    public void removeLayoutComponent(Component comp) {
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        Insets insets = parent.getInsets();
        int width = 0;
        int height = 0;
        int visibleCount = 0;

        for (int i = 0; i < parent.getComponentCount(); i++) {
            Component c = parent.getComponent(i);
            if (c.isVisible()) {
                Dimension d = c.getPreferredSize();
                width += d.width;
                height = Math.max(height, d.height);
                visibleCount++;
            }
        }

        if (visibleCount > 1) {
            width += gap * (visibleCount - 1);
        }

        return new Dimension(
                width + insets.left + insets.right,
                height + insets.top + insets.bottom
        );
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        Insets insets = parent.getInsets();
        int width = 0;
        int height = 0;
        int visibleCount = 0;

        for (int i = 0; i < parent.getComponentCount(); i++) {
            Component c = parent.getComponent(i);
            if (c.isVisible()) {
                Dimension d = c.getMinimumSize();
                width += d.width;
                height = Math.max(height, d.height);
                visibleCount++;
            }
        }

        if (visibleCount > 1) {
            width += gap * (visibleCount - 1);
        }

        return new Dimension(
                width + insets.left + insets.right,
                height + insets.top + insets.bottom
        );
    }

    @Override
    public void layoutContainer(Container parent) {
        Insets insets = parent.getInsets();
        int availableHeight = parent.getHeight() - insets.top - insets.bottom;
        int x = insets.left;

        for (int i = 0; i < parent.getComponentCount(); i++) {
            Component c = parent.getComponent(i);
            if (c.isVisible()) {
                Dimension d = c.getPreferredSize();
                c.setBounds(x, insets.top, d.width, availableHeight);
                x += d.width + gap;
            }
        }
    }
}
