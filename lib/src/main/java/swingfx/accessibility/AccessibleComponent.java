package swingfx.accessibility;

import swingfx.awt.Color;
import swingfx.awt.Cursor;
import swingfx.awt.Dimension;
import swingfx.awt.Font;
import swingfx.awt.FontMetrics;
import swingfx.awt.Point;
import swingfx.awt.Rectangle;
import swingfx.awt.event.FocusListener;

/**
 * The AccessibleComponent interface should be supported by any object that is rendered on the screen.
 */
public interface AccessibleComponent {
    Color getBackground();
    void setBackground(Color c);
    Color getForeground();
    void setForeground(Color c);
    Cursor getCursor();
    void setCursor(Cursor cursor);
    Font getFont();
    void setFont(Font f);
    FontMetrics getFontMetrics(Font f);
    boolean isEnabled();
    void setEnabled(boolean b);
    boolean isVisible();
    void setVisible(boolean b);
    boolean isShowing();
    boolean contains(Point p);
    Point getLocationOnScreen();
    Point getLocation();
    void setLocation(Point p);
    Rectangle getBounds();
    void setBounds(Rectangle r);
    Dimension getSize();
    void setSize(Dimension d);
    Accessible getAccessibleAt(Point p);
    boolean isFocusTraversable();
    void requestFocus();
    void addFocusListener(FocusListener l);
    void removeFocusListener(FocusListener l);
}
