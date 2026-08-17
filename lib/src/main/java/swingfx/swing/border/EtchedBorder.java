package swingfx.swing.border;

import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.awt.Insets;

/**
 * A class that implements a simple etched border which can either be etched-in or etched-out.
 */
public class EtchedBorder extends AbstractBorder {
    public static final int RAISED = 0;
    public static final int LOWERED = 1;

    protected int etchType;
    protected Color highlight;
    protected Color shadow;

    public EtchedBorder() {
        this(LOWERED);
    }

    public EtchedBorder(int etchType) {
        this(etchType, null, null);
    }

    public EtchedBorder(Color highlight, Color shadow) {
        this(LOWERED, highlight, shadow);
    }

    public EtchedBorder(int etchType, Color highlight, Color shadow) {
        this.etchType = etchType;
        this.highlight = highlight;
        this.shadow = shadow;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        int w = width;
        int h = height;
        Color oldColor = g.getColor();

        Color hl = (highlight != null) ? highlight : (c != null && c.getBackground() != null ? c.getBackground().brighter() : Color.WHITE);
        Color sh = (shadow != null) ? shadow : (c != null && c.getBackground() != null ? c.getBackground().darker() : Color.GRAY);

        g.setColor(etchType == LOWERED ? sh : hl);
        g.drawRect(x, y, w - 2, h - 2);

        g.setColor(etchType == LOWERED ? hl : sh);
        g.drawLine(x + 1, y + h - 2, x + w - 2, y + h - 2);
        g.drawLine(x + w - 2, y + 1, x + w - 2, y + h - 3);
        g.drawLine(x + 1, y + 1, x + w - 3, y + 1);
        g.drawLine(x + 1, y + 1, x + 1, y + h - 3);

        g.setColor(oldColor);
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(2, 2, 2, 2);
    }

    @Override
    public boolean isBorderOpaque() {
        return true;
    }
}
