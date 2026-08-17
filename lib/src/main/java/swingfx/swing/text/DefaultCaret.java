package swingfx.swing.text;

import swingfx.awt.Graphics;
import swingfx.awt.Point;
import swingfx.awt.Rectangle;
import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ChangeListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A default implementation of Caret.
 */
public class DefaultCaret extends Rectangle implements Caret, Serializable {

    public static final int ALWAYS_UPDATE = 0;
    public static final int NEVER_UPDATE = 1;
    public static final int UPDATE_WHEN_ON_EDT = 2;

    private JTextComponent component;
    private int dot = 0;
    private int mark = 0;
    private boolean visible = true;
    private boolean selectionVisible = true;
    private int blinkRate = 500;
    private Point magicCaretPosition;
    private final List<ChangeListener> changeListeners = new ArrayList<>();

    public DefaultCaret() {}

    @Override
    public void install(JTextComponent c) {
        this.component = c;
    }

    @Override
    public void deinstall(JTextComponent c) {
        if (this.component == c) this.component = null;
    }

    @Override
    public void paint(Graphics g) {}

    @Override
    public void addChangeListener(ChangeListener l) {
        if (l != null) changeListeners.add(l);
    }

    @Override
    public void removeChangeListener(ChangeListener l) {
        changeListeners.remove(l);
    }

    @Override
    public boolean isVisible() {
        return visible;
    }

    @Override
    public void setVisible(boolean v) {
        this.visible = v;
        fireStateChanged();
    }

    @Override
    public boolean isSelectionVisible() {
        return selectionVisible;
    }

    @Override
    public void setSelectionVisible(boolean v) {
        this.selectionVisible = v;
        fireStateChanged();
    }

    @Override
    public void setBlinkRate(int rate) {
        this.blinkRate = rate;
    }

    @Override
    public int getBlinkRate() {
        return blinkRate;
    }

    @Override
    public int getDot() {
        return dot;
    }

    @Override
    public int getMark() {
        return mark;
    }

    @Override
    public void setDot(int dot) {
        this.dot = Math.max(0, dot);
        this.mark = this.dot;
        fireStateChanged();
    }

    @Override
    public void moveDot(int dot) {
        this.dot = Math.max(0, dot);
        fireStateChanged();
    }

    @Override
    public void setMagicCaretPosition(Point p) {
        this.magicCaretPosition = p;
    }

    @Override
    public Point getMagicCaretPosition() {
        return magicCaretPosition;
    }

    protected void fireStateChanged() {
        if (!changeListeners.isEmpty()) {
            ChangeEvent e = new ChangeEvent(this);
            for (ChangeListener l : new ArrayList<>(changeListeners)) {
                l.stateChanged(e);
            }
        }
    }
}
