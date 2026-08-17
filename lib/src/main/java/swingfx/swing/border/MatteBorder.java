package swingfx.swing.border;

import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.swing.Icon;
import swingfx.awt.Insets;

/**
 * A class that provides a matte-like border of either a solid color or a tiled icon.
 */
public class MatteBorder extends EmptyBorder {
    protected Color color;
    protected Icon tileIcon;

    public MatteBorder(int top, int left, int bottom, int right, Color color) {
        super(top, left, bottom, right);
        this.color = color;
    }

    public MatteBorder(Insets borderInsets, Color color) {
        super(borderInsets);
        this.color = color;
    }

    public MatteBorder(int top, int left, int bottom, int right, Icon tileIcon) {
        super(top, left, bottom, right);
        this.tileIcon = tileIcon;
    }

    public MatteBorder(Icon tileIcon) {
        this(-1, -1, -1, -1, tileIcon);
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Insets insets = getBorderInsets(c);
        Color oldColor = g.getColor();
        g.setColor(color != null ? color : Color.BLACK);

        // Top
        g.fillRect(x, y, width, insets.top);
        // Left
        g.fillRect(x, y + insets.top, insets.left, height - insets.top - insets.bottom);
        // Bottom
        g.fillRect(x, y + height - insets.bottom, width, insets.bottom);
        // Right
        g.fillRect(x + width - insets.right, y + insets.top, insets.right, height - insets.top - insets.bottom);

        g.setColor(oldColor);
    }

    public Color getMatteColor() { return color; }
    public Icon getTileIcon() { return tileIcon; }
}
