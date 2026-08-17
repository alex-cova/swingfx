package swingfx.swing.border;

import swingfx.awt.*;

/**
 * A class which implements an arbitrary border with the addition of a String title.
 */
public class TitledBorder extends AbstractBorder {
    public static final int DEFAULT_POSITION = 0;
    public static final int ABOVE_TOP = 1;
    public static final int TOP = 2;
    public static final int BELOW_TOP = 3;
    public static final int ABOVE_BOTTOM = 4;
    public static final int BOTTOM = 5;
    public static final int BELOW_BOTTOM = 6;

    public static final int DEFAULT_JUSTIFICATION = 0;
    public static final int LEFT = 1;
    public static final int CENTER = 2;
    public static final int RIGHT = 3;
    public static final int LEADING = 4;
    public static final int TRAILING = 5;

    protected String title;
    protected Border border;
    protected int titlePosition;
    protected int titleJustification;
    protected Font titleFont;
    protected Color titleColor;

    public TitledBorder(String title) {
        this(null, title, LEADING, DEFAULT_POSITION, null, null);
    }

    public TitledBorder(Border border) {
        this(border, "", LEADING, DEFAULT_POSITION, null, null);
    }

    public TitledBorder(Border border, String title) {
        this(border, title, LEADING, DEFAULT_POSITION, null, null);
    }

    public TitledBorder(Border border, String title, int titleJustification, int titlePosition) {
        this(border, title, titleJustification, titlePosition, null, null);
    }

    public TitledBorder(Border border, String title, int titleJustification, int titlePosition, Font titleFont) {
        this(border, title, titleJustification, titlePosition, titleFont, null);
    }

    public TitledBorder(Border border, String title, int titleJustification, int titlePosition, Font titleFont, Color titleColor) {
        this.title = title;
        this.border = (border != null) ? border : new EtchedBorder();
        this.titleJustification = titleJustification;
        this.titlePosition = titlePosition;
        this.titleFont = titleFont;
        this.titleColor = titleColor;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Border getBorder() { return border; }
    public void setBorder(Border border) { this.border = border; }
    public int getTitlePosition() { return titlePosition; }
    public void setTitlePosition(int titlePosition) { this.titlePosition = titlePosition; }
    public int getTitleJustification() { return titleJustification; }
    public void setTitleJustification(int titleJustification) { this.titleJustification = titleJustification; }
    public Font getTitleFont() { return titleFont; }
    public void setTitleFont(Font titleFont) { this.titleFont = titleFont; }
    public Color getTitleColor() { return titleColor; }
    public void setTitleColor(Color titleColor) { this.titleColor = titleColor; }

    @Override
    public Insets getBorderInsets(Component c) {
        Insets in = border != null ? border.getBorderInsets(c) : new Insets(0, 0, 0, 0);
        return new Insets(in.top + 16, in.left + 4, in.bottom + 4, in.right + 4);
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        if (border != null) {
            border.paintBorder(c, g, x, y + 8, width, height - 8);
        }
        if (title != null && !title.isEmpty()) {
            Font oldFont = g.getFont();
            Color oldColor = g.getColor();
            if (titleFont != null) g.setFont(titleFont);
            if (titleColor != null) g.setColor(titleColor);
            g.drawString(title, x + 10, y + 12);
            g.setFont(oldFont);
            g.setColor(oldColor);
        }
    }
}
