package swingfx.swing.text;

import swingfx.awt.Graphics;
import swingfx.awt.Point;
import swingfx.swing.event.ChangeListener;

/**
 * A place on the canvas where a glyph is to be inserted into the text model.
 */
public interface Caret {
    void install(JTextComponent c);
    void deinstall(JTextComponent c);
    void paint(Graphics g);
    void addChangeListener(ChangeListener l);
    void removeChangeListener(ChangeListener l);
    boolean isVisible();
    void setVisible(boolean v);
    boolean isSelectionVisible();
    void setSelectionVisible(boolean v);
    void setBlinkRate(int rate);
    int getBlinkRate();
    int getDot();
    int getMark();
    void setDot(int dot);
    void moveDot(int dot);
    void setMagicCaretPosition(Point p);
    Point getMagicCaretPosition();
}
