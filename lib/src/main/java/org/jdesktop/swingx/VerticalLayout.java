package org.jdesktop.swingx;

import swingfx.awt.*;

import java.io.Serializable;

/**
 * A layout manager that arranges components vertically, one below the other,
 * each taking the full width of the container.
 * Drop-in replacement for org.jdesktop.swingx.VerticalLayout.
 */
public class VerticalLayout implements LayoutManager, Serializable {

    private int gap;

    /**
     * Creates a VerticalLayout with no gap between components.
     */
    public VerticalLayout() {
        this(0);
    }

    /**
     * Creates a VerticalLayout with the specified gap between components.
     *
     * @param gap the gap in pixels between components
     */
    public VerticalLayout(int gap) {
        this.gap = gap;
    }

    /**
     * Returns the gap between components.
     */
    public int getGap() {
        return gap;
    }

    /**
     * Sets the gap between components.
     */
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
                width = Math.max(width, d.width);
                height += d.height;
                visibleCount++;
            }
        }

        if (visibleCount > 1) {
            height += gap * (visibleCount - 1);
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
                width = Math.max(width, d.width);
                height += d.height;
                visibleCount++;
            }
        }

        if (visibleCount > 1) {
            height += gap * (visibleCount - 1);
        }

        return new Dimension(
                width + insets.left + insets.right,
                height + insets.top + insets.bottom
        );
    }

    @Override
    public void layoutContainer(Container parent) {
        Insets insets = parent.getInsets();
        int availableWidth = parent.getWidth() - insets.left - insets.right;
        int y = insets.top;

        for (int i = 0; i < parent.getComponentCount(); i++) {
            Component c = parent.getComponent(i);
            if (c.isVisible()) {
                Dimension d = c.getPreferredSize();
                c.setBounds(insets.left, y, availableWidth, d.height);
                y += d.height + gap;
            }
        }
    }
}
