package swingfx.swing;

import javafx.application.Platform;
import swingfx.awt.Component;
import swingfx.awt.Container;
import swingfx.awt.EventQueue;
import swingfx.awt.Point;
import swingfx.awt.Rectangle;
import swingfx.awt.Window;
import swingfx.core.SwingFxToolkit;
import java.lang.reflect.InvocationTargetException;

/**
 * A collection of utility methods for Swing.
 */
public class SwingUtilities {

    private SwingUtilities() {}

    public static void invokeLater(Runnable doRun) {
        EventQueue.invokeLater(doRun);
    }

    public static void invokeAndWait(Runnable doRun) throws InterruptedException, InvocationTargetException {
        EventQueue.invokeAndWait(doRun);
    }

    public static boolean isEventDispatchThread() {
        return EventQueue.isDispatchThread();
    }

    public static boolean isLeftMouseButton(swingfx.awt.event.MouseEvent anEvent) {
        return anEvent != null && (anEvent.getButton() == swingfx.awt.event.MouseEvent.BUTTON1
                || (anEvent.getModifiersEx() & swingfx.awt.event.MouseEvent.BUTTON1_DOWN_MASK) != 0);
    }

    public static boolean isRightMouseButton(swingfx.awt.event.MouseEvent anEvent) {
        return anEvent != null && (anEvent.getButton() == swingfx.awt.event.MouseEvent.BUTTON3
                || (anEvent.getModifiersEx() & swingfx.awt.event.MouseEvent.BUTTON3_DOWN_MASK) != 0);
    }

    public static boolean isMiddleMouseButton(swingfx.awt.event.MouseEvent anEvent) {
        return anEvent != null && (anEvent.getButton() == swingfx.awt.event.MouseEvent.BUTTON2
                || (anEvent.getModifiersEx() & swingfx.awt.event.MouseEvent.BUTTON2_DOWN_MASK) != 0);
    }

    public static Component getRoot(Component c) {
        Component max = c;
        while (c != null) {
            if (c instanceof Window) {
                return c;
            }
            max = c;
            c = c.getParent();
        }
        return max;
    }

    public static Window getWindowAncestor(Component c) {
        for (Component p = c; p != null; p = p.getParent()) {
            if (p instanceof Window w) {
                return w;
            }
        }
        return null;
    }

    public static Point convertPoint(Component source, Point aPoint, Component destination) {
        if (source == null && destination == null) return aPoint;
        Point sOnScreen = (source != null) ? source.getLocationOnScreen() : new Point(0, 0);
        Point dOnScreen = (destination != null) ? destination.getLocationOnScreen() : new Point(0, 0);
        return new Point(aPoint.x + sOnScreen.x - dOnScreen.x, aPoint.y + sOnScreen.y - dOnScreen.y);
    }

    public static Point convertPoint(Component source, int x, int y, Component destination) {
        return convertPoint(source, new Point(x, y), destination);
    }

    public static Rectangle convertRectangle(Component source, Rectangle aRectangle, Component destination) {
        Point p = convertPoint(source, new Point(aRectangle.x, aRectangle.y), destination);
        return new Rectangle(p.x, p.y, aRectangle.width, aRectangle.height);
    }

    public static void updateComponentTreeUI(Component c) {
        if (c == null) return;
        c.invalidate();
        c.repaint();
        if (c instanceof Container cont) {
            for (Component child : cont.getComponents()) {
                updateComponentTreeUI(child);
            }
        }
    }

    public static JRootPane getRootPane(Component c) {
        if (c instanceof RootPaneContainer rpc) {
            return rpc.getRootPane();
        }
        for (Component p = c; p != null; p = p.getParent()) {
            if (p instanceof JRootPane rp) {
                return rp;
            }
            if (p instanceof RootPaneContainer rpc) {
                return rpc.getRootPane();
            }
        }
        return null;
    }

    public static Container getAncestorOfClass(Class<?> c, Component comp) {
        if (comp == null || c == null) return null;
        Container parent = comp.getParent();
        while (parent != null && !c.isInstance(parent)) {
            parent = parent.getParent();
        }
        return parent;
    }

    public static boolean isDescendingFrom(Component a, Component b) {
        if (a == null || b == null) return false;
        if (a == b) return true;
        for (Component p = a.getParent(); p != null; p = p.getParent()) {
            if (p == b) return true;
        }
        return false;
    }

    public static String layoutCompoundLabel(JComponent c,
            swingfx.awt.FontMetrics fm, String text, Icon icon,
            int verticalAlignment, int horizontalAlignment,
            int verticalTextPosition, int horizontalTextPosition,
            Rectangle viewR, Rectangle iconR, Rectangle textR,
            int textIconGap) {
        return layoutCompoundLabel(fm, text, icon,
                verticalAlignment, horizontalAlignment,
                verticalTextPosition, horizontalTextPosition,
                viewR, iconR, textR, textIconGap);
    }

    public static String layoutCompoundLabel(
            swingfx.awt.FontMetrics fm, String text, Icon icon,
            int verticalAlignment, int horizontalAlignment,
            int verticalTextPosition, int horizontalTextPosition,
            Rectangle viewR, Rectangle iconR, Rectangle textR,
            int textIconGap) {
        // Simplified layout - place icon and text
        int iconWidth = (icon != null) ? icon.getIconWidth() : 0;
        int iconHeight = (icon != null) ? icon.getIconHeight() : 0;

        iconR.width = iconWidth;
        iconR.height = iconHeight;

        int textWidth = (fm != null && text != null) ? fm.stringWidth(text) : 0;
        int textHeight = (fm != null) ? fm.getHeight() : 0;

        textR.width = textWidth;
        textR.height = textHeight;

        // Simple horizontal layout
        int totalWidth = iconWidth + ((iconWidth > 0 && textWidth > 0) ? textIconGap : 0) + textWidth;
        int x = viewR.x;
        if (horizontalAlignment == SwingConstants.CENTER) {
            x = viewR.x + (viewR.width - totalWidth) / 2;
        } else if (horizontalAlignment == SwingConstants.RIGHT || horizontalAlignment == SwingConstants.TRAILING) {
            x = viewR.x + viewR.width - totalWidth;
        }

        iconR.x = x;
        iconR.y = viewR.y + (viewR.height - iconHeight) / 2;
        textR.x = x + iconWidth + ((iconWidth > 0) ? textIconGap : 0);
        textR.y = viewR.y + (viewR.height - textHeight) / 2;

        return text != null ? text : "";
    }
}
