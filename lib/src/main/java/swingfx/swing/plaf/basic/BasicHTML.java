package swingfx.swing.plaf.basic;

import swingfx.swing.JComponent;
import swingfx.swing.text.View;

/**
 * Support for providing HTML views for the basic look and feel.
 */
public class BasicHTML {

    public static final String propertyKey = "html";
    public static final String documentBaseKey = "html.base";

    public static boolean isHTMLString(String s) {
        if (s != null) {
            String lower = s.toLowerCase();
            return lower.startsWith("<html>") || lower.startsWith("<!doctype html");
        }
        return false;
    }

    public static View createHTMLView(JComponent c, String html) {
        return null;
    }

    public static void updateRenderer(JComponent c, String text) {
        if (isHTMLString(text)) {
            c.putClientProperty(propertyKey, createHTMLView(c, text));
        } else {
            c.putClientProperty(propertyKey, null);
        }
    }
}
