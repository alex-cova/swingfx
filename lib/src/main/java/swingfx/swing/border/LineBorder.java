package swingfx.swing.border;

import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.awt.Insets;

/**
 * A class that implements a line border of arbitrary thickness and of a single color.
 */
public class LineBorder extends AbstractBorder {
    protected int thickness;
    protected Color lineColor;
    protected boolean roundedCorners;

    public LineBorder(Color color) {
        this(color, 1, false);
    }

    public LineBorder(Color color, int thickness) {
        this(color, thickness, false);
    }

    public LineBorder(Color color, int thickness, boolean roundedCorner) {
        this.lineColor = color;
        this.thickness = thickness;
        this.roundedCorners = roundedCorner;
    }

    public static Border createBlackLineBorder() {
        return new LineBorder(Color.black, 1);
    }

    public static Border createGrayLineBorder() {
        return new LineBorder(Color.gray, 1);
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Color oldColor = g.getColor();
        g.setColor(lineColor);
        for (int i = 0; i < thickness; i++) {
            if (!roundedCorners) {
                g.drawRect(x + i, y + i, width - i * 2 - 1, height - i * 2 - 1);
            } else {
                g.drawRoundRect(x + i, y + i, width - i * 2 - 1, height - i * 2 - 1, thickness, thickness);
            }
        }
        g.setColor(oldColor);
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(thickness, thickness, thickness, thickness);
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        insets.left = insets.top = insets.right = insets.bottom = thickness;
        return insets;
    }

    public Color getLineColor() { return lineColor; }
    public int getThickness() { return thickness; }
    public boolean getRoundedCorners() { return roundedCorners; }
    @Override public boolean isBorderOpaque() { return !roundedCorners; }
}
