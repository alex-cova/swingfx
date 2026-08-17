package swingfx.swing.plaf.basic;

import swingfx.awt.Component;
import swingfx.awt.Container;
import swingfx.awt.Dimension;
import swingfx.awt.Graphics;
import swingfx.awt.LayoutManager;
import swingfx.awt.Rectangle;
import swingfx.swing.JButton;
import swingfx.swing.JComponent;
import swingfx.swing.plaf.ScrollBarUI;

/**
 * Implementation of ScrollBarUI for the Basic Look and Feel.
 */
public class BasicScrollBarUI extends ScrollBarUI implements LayoutManager {

    // Direction constants
    public static final int NORTH = 1;
    public static final int EAST = 3;
    public static final int SOUTH = 5;
    public static final int WEST = 7;

    // Highlight constants
    protected static final int DECREASE_HIGHLIGHT = 1;
    protected static final int INCREASE_HIGHLIGHT = 2;

    // Protected fields
    protected Rectangle thumbRect = new Rectangle();
    protected Rectangle trackRect = new Rectangle();
    protected int trackHighlight;

    /**
     * Paints the thumb of the scrollbar.
     */
    protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
    }

    /**
     * Paints the track of the scrollbar.
     */
    protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
    }

    /**
     * Creates the button for decreasing the scrollbar value.
     */
    protected JButton createDecreaseButton(int orientation) {
        return new JButton();
    }

    /**
     * Creates the button for increasing the scrollbar value.
     */
    protected JButton createIncreaseButton(int orientation) {
        return new JButton();
    }

    /**
     * Paints the decrease highlight area.
     */
    protected void paintDecreaseHighlight(Graphics g) {
    }

    /**
     * Paints the increase highlight area.
     */
    protected void paintIncreaseHighlight(Graphics g) {
    }

    /**
     * Returns the preferred size for the scrollbar component.
     */
    public Dimension getPreferredSize(JComponent c) {
        return new Dimension(16, 48);
    }

    // LayoutManager implementation

    @Override
    public void addLayoutComponent(String name, Component comp) {
    }

    @Override
    public void removeLayoutComponent(Component comp) {
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        return getPreferredSize((JComponent) parent);
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return new Dimension(16, 16);
    }

    @Override
    public void layoutContainer(Container parent) {
    }
}
