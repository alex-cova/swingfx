package swingfx.awt;

import java.io.Serializable;

/**
 * A border layout lays out a container, arranging and resizing its components to fit in five regions:
 * north, south, east, west, and center.
 */
public class BorderLayout implements LayoutManager2, Serializable {
    public static final String NORTH = "North";
    public static final String SOUTH = "South";
    public static final String EAST = "East";
    public static final String WEST = "West";
    public static final String CENTER = "Center";

    public static final String BEFORE_FIRST_LINE = "First";
    public static final String AFTER_LAST_LINE = "Last";
    public static final String BEFORE_LINE_BEGINS = "Before";
    public static final String AFTER_LINE_ENDS = "After";

    public static final String PAGE_START = BEFORE_FIRST_LINE;
    public static final String PAGE_END = AFTER_LAST_LINE;
    public static final String LINE_START = BEFORE_LINE_BEGINS;
    public static final String LINE_END = AFTER_LINE_ENDS;

    private int hgap;
    private int vgap;

    private Component north;
    private Component south;
    private Component east;
    private Component west;
    private Component center;

    public BorderLayout() {
        this(0, 0);
    }

    public BorderLayout(int hgap, int vgap) {
        this.hgap = hgap;
        this.vgap = vgap;
    }

    public int getHgap() { return hgap; }
    public void setHgap(int hgap) { this.hgap = hgap; }
    public int getVgap() { return vgap; }
    public void setVgap(int vgap) { this.vgap = vgap; }

    @Override
    public void addLayoutComponent(Component comp, Object constraints) {
        if (constraints == null || constraints instanceof String) {
            addLayoutComponent((String) constraints, comp);
        } else {
            throw new IllegalArgumentException("cannot add to layout: constraint must be a string");
        }
    }

    @Override
    public void addLayoutComponent(String name, Component comp) {
        if (name == null) name = CENTER;
        switch (name) {
            case NORTH, PAGE_START -> north = comp;
            case SOUTH, PAGE_END -> south = comp;
            case EAST, LINE_END -> east = comp;
            case WEST, LINE_START -> west = comp;
            case CENTER -> center = comp;
            default -> throw new IllegalArgumentException("cannot add to layout: unknown constraint: " + name);
        }
    }

    @Override
    public void removeLayoutComponent(Component comp) {
        if (comp == north) north = null;
        if (comp == south) south = null;
        if (comp == east) east = null;
        if (comp == west) west = null;
        if (comp == center) center = null;
    }

    @Override
    public Dimension preferredLayoutSize(Container target) {
        Dimension dim = new Dimension(0, 0);
        Insets insets = target.getInsets();

        if (east != null && east.isVisible()) {
            Dimension d = east.getPreferredSize();
            dim.width += d.width + hgap;
            dim.height = Math.max(d.height, dim.height);
        }
        if (west != null && west.isVisible()) {
            Dimension d = west.getPreferredSize();
            dim.width += d.width + hgap;
            dim.height = Math.max(d.height, dim.height);
        }
        if (center != null && center.isVisible()) {
            Dimension d = center.getPreferredSize();
            dim.width += d.width;
            dim.height = Math.max(d.height, dim.height);
        }
        if (north != null && north.isVisible()) {
            Dimension d = north.getPreferredSize();
            dim.width = Math.max(d.width, dim.width);
            dim.height += d.height + vgap;
        }
        if (south != null && south.isVisible()) {
            Dimension d = south.getPreferredSize();
            dim.width = Math.max(d.width, dim.width);
            dim.height += d.height + vgap;
        }

        dim.width += insets.left + insets.right;
        dim.height += insets.top + insets.bottom;
        return dim;
    }

    @Override
    public Dimension minimumLayoutSize(Container target) {
        return preferredLayoutSize(target);
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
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
        int top = insets.top;
        int bottom = target.getHeight() - insets.bottom;
        int left = insets.left;
        int right = target.getWidth() - insets.right;

        if (north != null && north.isVisible()) {
            Dimension d = north.getPreferredSize();
            north.setBounds(left, top, right - left, d.height);
            top += d.height + vgap;
        }
        if (south != null && south.isVisible()) {
            Dimension d = south.getPreferredSize();
            south.setBounds(left, bottom - d.height, right - left, d.height);
            bottom -= d.height + vgap;
        }
        if (east != null && east.isVisible()) {
            Dimension d = east.getPreferredSize();
            east.setBounds(right - d.width, top, d.width, Math.max(0, bottom - top));
            right -= d.width + hgap;
        }
        if (west != null && west.isVisible()) {
            Dimension d = west.getPreferredSize();
            west.setBounds(left, top, d.width, Math.max(0, bottom - top));
            left += d.width + hgap;
        }
        if (center != null && center.isVisible()) {
            center.setBounds(left, top, Math.max(0, right - left), Math.max(0, bottom - top));
        }
    }
}
