package swingfx.awt;

/**
 * Defines an interface for classes that know how to layout Containers based on a layout constraints object.
 */
public interface LayoutManager2 extends LayoutManager {
    void addLayoutComponent(Component comp, Object constraints);
    Dimension maximumLayoutSize(Container target);
    float getLayoutAlignmentX(Container target);
    float getLayoutAlignmentY(Container target);
    void invalidateLayout(Container target);
}
