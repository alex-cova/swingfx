package swingfx.swing.plaf.basic;

import swingfx.awt.Color;
import swingfx.awt.Dimension;
import swingfx.awt.FontMetrics;
import swingfx.awt.Graphics;
import swingfx.awt.Insets;
import swingfx.swing.AbstractButton;
import swingfx.swing.Icon;

/**
 * Convenient utility methods for Look and Feel delegates.
 */
public class BasicGraphicsUtils {

    public static void drawBezel(Graphics g, int x, int y, int w, int h,
                                 boolean isPressed, boolean isDefault,
                                 Color shadow, Color darkShadow,
                                 Color highlight, Color lightHighlight) {
        Color oldColor = g.getColor();
        if (isPressed) {
            g.setColor(darkShadow);
            g.drawRect(x, y, w - 1, h - 1);
            g.setColor(shadow);
            g.drawRect(x + 1, y + 1, w - 3, h - 3);
        } else {
            g.setColor(lightHighlight);
            g.drawLine(x, y, x + w - 1, y);
            g.drawLine(x, y, x, y + h - 1);
            g.setColor(highlight);
            g.drawLine(x + 1, y + 1, x + w - 2, y + 1);
            g.drawLine(x + 1, y + 1, x + 1, y + h - 2);
            g.setColor(shadow);
            g.drawLine(x + 1, y + h - 2, x + w - 2, y + h - 2);
            g.drawLine(x + w - 2, y + 1, x + w - 2, y + h - 2);
            g.setColor(darkShadow);
            g.drawLine(x, y + h - 1, x + w - 1, y + h - 1);
            g.drawLine(x + w - 1, y, x + w - 1, y + h - 1);
        }
        g.setColor(oldColor);
    }

    public static void drawString(Graphics g, String text, int underlinedChar, int x, int y) {
        if (text == null) return;
        g.drawString(text, x, y);
    }

    public static void drawStringUnderlineCharAt(Graphics g, String text, int underlinedIndex, int x, int y) {
        if (text == null) return;
        g.drawString(text, x, y);
        if (underlinedIndex >= 0 && underlinedIndex < text.length()) {
            FontMetrics fm = g.getFontMetrics();
            int underlineX = x + fm.stringWidth(text.substring(0, underlinedIndex));
            int underlineWidth = fm.charWidth(text.charAt(underlinedIndex));
            int underlineY = y + 1;
            g.drawLine(underlineX, underlineY, underlineX + underlineWidth - 1, underlineY);
        }
    }

    public static Dimension getPreferredButtonSize(AbstractButton b, int textIconGap) {
        if (b == null) return new Dimension(0, 0);
        String text = b.getText();
        Icon icon = (Icon) b.getIcon();
        Insets insets = b.getInsets();
        int width = 0;
        int height = 0;

        if (icon != null) {
            width += icon.getIconWidth();
            height = Math.max(height, icon.getIconHeight());
        }
        if (text != null && !text.isEmpty()) {
            if (icon != null) width += textIconGap;
            FontMetrics fm = b.getFontMetrics(b.getFont());
            width += fm.stringWidth(text);
            height = Math.max(height, fm.getHeight());
        }
        if (insets != null) {
            width += insets.left + insets.right;
            height += insets.top + insets.bottom;
        }
        return new Dimension(width, height);
    }
}
