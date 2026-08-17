package swingfx.swing.border;

import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.awt.Insets;

/**
 * A class that implements a simple two-line bevel border.
 */
public class BevelBorder extends AbstractBorder {
    public static final int RAISED = 0;
    public static final int LOWERED = 1;

    protected int bevelType;
    protected Color highlightOuter;
    protected Color highlightInner;
    protected Color shadowInner;
    protected Color shadowOuter;

    public BevelBorder(int bevelType) {
        this.bevelType = bevelType;
    }

    public BevelBorder(int bevelType, Color highlight, Color shadow) {
        this(bevelType, highlight.brighter(), highlight, shadow, shadow.darker());
    }

    public BevelBorder(int bevelType, Color highlightOuter, Color highlightInner,
                       Color shadowOuter, Color shadowInner) {
        this.bevelType = bevelType;
        this.highlightOuter = highlightOuter;
        this.highlightInner = highlightInner;
        this.shadowOuter = shadowOuter;
        this.shadowInner = shadowInner;
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(2, 2, 2, 2);
    }

    @Override
    public boolean isBorderOpaque() {
        return true;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Color oldColor = g.getColor();
        Color bg = (c != null && c.getBackground() != null) ? c.getBackground() : Color.LIGHT_GRAY;

        Color hlo = (highlightOuter != null) ? highlightOuter : bg.brighter().brighter();
        Color hli = (highlightInner != null) ? highlightInner : bg.brighter();
        Color shi = (shadowInner != null) ? shadowInner : bg.darker();
        Color sho = (shadowOuter != null) ? shadowOuter : bg.darker().darker();

        if (bevelType == RAISED) {
            g.setColor(hlo);
            g.drawLine(x, y, x + width - 1, y);
            g.drawLine(x, y, x, y + height - 1);

            g.setColor(hli);
            g.drawLine(x + 1, y + 1, x + width - 2, y + 1);
            g.drawLine(x + 1, y + 1, x + 1, y + height - 2);

            g.setColor(sho);
            g.drawLine(x, y + height - 1, x + width - 1, y + height - 1);
            g.drawLine(x + width - 1, y, x + width - 1, y + height - 1);

            g.setColor(shi);
            g.drawLine(x + 1, y + height - 2, x + width - 2, y + height - 2);
            g.drawLine(x + width - 2, y + 1, x + width - 2, y + height - 2);
        } else {
            g.setColor(shi);
            g.drawLine(x, y, x + width - 1, y);
            g.drawLine(x, y, x, y + height - 1);

            g.setColor(sho);
            g.drawLine(x + 1, y + 1, x + width - 2, y + 1);
            g.drawLine(x + 1, y + 1, x + 1, y + height - 2);

            g.setColor(hlo);
            g.drawLine(x, y + height - 1, x + width - 1, y + height - 1);
            g.drawLine(x + width - 1, y, x + width - 1, y + height - 1);

            g.setColor(hli);
            g.drawLine(x + 1, y + height - 2, x + width - 2, y + height - 2);
            g.drawLine(x + width - 2, y + 1, x + width - 2, y + height - 2);
        }
        g.setColor(oldColor);
    }
}
