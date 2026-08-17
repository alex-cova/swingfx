package swingfx.awt;

import swingfx.awt.event.KeyEvent;

/**
 * The default KeyboardFocusManager implementation.
 */
public class DefaultKeyboardFocusManager extends KeyboardFocusManager {

    private Component focusOwner;
    private Window activeWindow;
    private Window focusedWindow;

    @Override
    public boolean dispatchKeyEvent(KeyEvent e) {
        for (KeyEventDispatcher d : getKeyEventDispatchers()) {
            if (d.dispatchKeyEvent(e)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean postProcessKeyEvent(KeyEvent e) {
        for (KeyEventPostProcessor p : getKeyEventPostProcessors()) {
            if (p.postProcessKeyEvent(e)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Component getFocusOwner() {
        return focusOwner;
    }

    public void setFocusOwner(Component c) {
        this.focusOwner = c;
    }

    @Override
    public Window getActiveWindow() {
        return activeWindow;
    }

    public void setActiveWindow(Window w) {
        this.activeWindow = w;
    }

    @Override
    public Window getFocusedWindow() {
        return focusedWindow;
    }

    public void setFocusedWindow(Window w) {
        this.focusedWindow = w;
    }

    @Override
    public void clearGlobalFocusOwner() {
        this.focusOwner = null;
    }
}
