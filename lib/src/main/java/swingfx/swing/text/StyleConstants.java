package swingfx.swing.text;

import swingfx.awt.Color;
import swingfx.awt.Font;

/**
 * A collection of standard attribute keys and methods to access them.
 */
public class StyleConstants {
    public static final Object FontFamily = "family";
    public static final Object FontSize = "size";
    public static final Object Bold = "bold";
    public static final Object Italic = "italic";
    public static final Object Underline = "underline";
    public static final Object Foreground = "foreground";
    public static final Object Background = "background";
    public static final Object Alignment = "alignment";

    public static final int ALIGN_LEFT = 0;
    public static final int ALIGN_CENTER = 1;
    public static final int ALIGN_RIGHT = 2;
    public static final int ALIGN_JUSTIFIED = 3;

    public static void setFontFamily(MutableAttributeSet a, String fam) { a.addAttribute(FontFamily, fam); }
    public static void setFontSize(MutableAttributeSet a, int s) { a.addAttribute(FontSize, s); }
    public static void setBold(MutableAttributeSet a, boolean b) { a.addAttribute(Bold, b); }
    public static void setItalic(MutableAttributeSet a, boolean b) { a.addAttribute(Italic, b); }
    public static void setUnderline(MutableAttributeSet a, boolean b) { a.addAttribute(Underline, b); }
    public static void setForeground(MutableAttributeSet a, Color fg) { a.addAttribute(Foreground, fg); }
    public static void setBackground(MutableAttributeSet a, Color bg) { a.addAttribute(Background, bg); }
    public static void setAlignment(MutableAttributeSet a, int align) { a.addAttribute(Alignment, align); }

    public static String getFontFamily(AttributeSet a) {
        Object val = a.getAttribute(FontFamily);
        return (val instanceof String s) ? s : Font.DIALOG;
    }

    public static int getFontSize(AttributeSet a) {
        Object val = a.getAttribute(FontSize);
        return (val instanceof Number n) ? n.intValue() : 12;
    }

    public static boolean isBold(AttributeSet a) {
        Object val = a.getAttribute(Bold);
        return Boolean.TRUE.equals(val);
    }

    public static boolean isItalic(AttributeSet a) {
        Object val = a.getAttribute(Italic);
        return Boolean.TRUE.equals(val);
    }

    public static boolean isUnderline(AttributeSet a) {
        Object val = a.getAttribute(Underline);
        return Boolean.TRUE.equals(val);
    }

    public static Color getForeground(AttributeSet a) {
        Object val = a.getAttribute(Foreground);
        return (val instanceof Color c) ? c : Color.BLACK;
    }

    public static Color getBackground(AttributeSet a) {
        Object val = a.getAttribute(Background);
        return (val instanceof Color c) ? c : Color.WHITE;
    }

    public static int getAlignment(AttributeSet a) {
        Object val = a.getAttribute(Alignment);
        return (val instanceof Number n) ? n.intValue() : ALIGN_LEFT;
    }
}
