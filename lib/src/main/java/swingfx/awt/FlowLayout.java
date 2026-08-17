package swingfx.awt;

import java.io.Serializable;

/**
 * A flow layout arranges components in a directional flow, much like lines of text in a paragraph.
 */
public class FlowLayout implements LayoutManager, Serializable {
    public static final int LEFT = 0;
    public static final int CENTER = 1;
    public static final int RIGHT = 2;
    public static final int LEADING = 3;
    public static final int TRAILING = 4;

    private int align;
    private int hgap;
    private int vgap;
    private boolean alignOnBaseline;

    public FlowLayout() {
        this(CENTER, 5, 5);
    }

    public FlowLayout(int align) {
        this(align, 5, 5);
    }

    public FlowLayout(int align, int hgap, int vgap) {
        this.align = align;
        this.hgap = hgap;
        this.vgap = vgap;
    }

    public int getAlignment() { return align; }
    public void setAlignment(int align) { this.align = align; }
    public int getHgap() { return hgap; }
    public void setHgap(int hgap) { this.hgap = hgap; }
    public int getVgap() { return vgap; }
    public void setVgap(int vgap) { this.vgap = vgap; }
    public boolean getAlignOnBaseline() { return alignOnBaseline; }
    public void setAlignOnBaseline(boolean alignOnBaseline) { this.alignOnBaseline = alignOnBaseline; }

    @Override
    public void addLayoutComponent(String name, Component comp) {}

    @Override
    public void removeLayoutComponent(Component comp) {}

    @Override
    public Dimension preferredLayoutSize(Container target) {
        int count = target.getComponentCount();
        Dimension dim = new Dimension(0, 0);
        int maxRowHeight = 0;
        int rowWidth = 0;
        Insets insets = target.getInsets();
        int visibleCount = 0;

        for (int i = 0; i < count; i++) {
            Component m = target.getComponent(i);
            if (m.isVisible()) {
                Dimension d = m.getPreferredSize();
                maxRowHeight = Math.max(maxRowHeight, d.height);
                if (visibleCount > 0) rowWidth += hgap;
                rowWidth += d.width;
                visibleCount++;
            }
        }
        dim.width = rowWidth + insets.left + insets.right + hgap * 2;
        dim.height = maxRowHeight + insets.top + insets.bottom + vgap * 2;
        return dim;
    }

    @Override
    public Dimension minimumLayoutSize(Container target) {
        return preferredLayoutSize(target);
    }

    @Override
    public void layoutContainer(Container target) {
        Insets insets = target.getInsets();
        int maxwidth = target.getWidth() - (insets.left + insets.right + hgap * 2);
        int count = target.getComponentCount();
        int x = 0;
        int y = insets.top + vgap;
        int rowh = 0;
        int start = 0;

        for (int i = 0; i < count; i++) {
            Component m = target.getComponent(i);
            if (m.isVisible()) {
                Dimension d = m.getPreferredSize();
                m.setSize(d.width, d.height);

                if ((x == 0) || ((x + d.width) <= maxwidth)) {
                    if (x > 0) x += hgap;
                    x += d.width;
                    rowh = Math.max(rowh, d.height);
                } else {
                    moveComponents(target, insets.left + hgap, y, maxwidth - x, rowh, start, i);
                    x = d.width;
                    y += vgap + rowh;
                    rowh = d.height;
                    start = i;
                }
            }
        }
        moveComponents(target, insets.left + hgap, y, maxwidth - x, rowh, start, count);
    }

    private void moveComponents(Container target, int x, int y, int width, int height, int start, int end) {
        switch (align) {
            case LEFT, LEADING -> {}
            case CENTER -> x += width / 2;
            case RIGHT, TRAILING -> x += width;
        }
        for (int i = start; i < end; i++) {
            Component m = target.getComponent(i);
            if (m.isVisible()) {
                int cy = y + (height - m.getHeight()) / 2;
                m.setLocation(x, cy);
                x += m.getWidth() + hgap;
            }
        }
    }
}
