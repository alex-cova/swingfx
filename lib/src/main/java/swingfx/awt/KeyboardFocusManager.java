package swingfx.awt;

import swingfx.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * The KeyboardFocusManager is responsible for managing the active and focused Windows, and the current focus owner.
 */
public abstract class KeyboardFocusManager {

    private static KeyboardFocusManager currentManager;
    protected final List<KeyEventDispatcher> keyEventDispatchers = new ArrayList<>();
    protected final List<KeyEventPostProcessor> keyEventPostProcessors = new ArrayList<>();

    public static synchronized KeyboardFocusManager getCurrentKeyboardFocusManager() {
        if (currentManager == null) {
            currentManager = new DefaultKeyboardFocusManager();
        }
        return currentManager;
    }

    public static synchronized void setCurrentKeyboardFocusManager(KeyboardFocusManager newManager) {
        currentManager = newManager;
    }

    public void addKeyEventDispatcher(KeyEventDispatcher dispatcher) {
        if (dispatcher != null && !keyEventDispatchers.contains(dispatcher)) {
            keyEventDispatchers.add(dispatcher);
        }
    }

    public void removeKeyEventDispatcher(KeyEventDispatcher dispatcher) {
        keyEventDispatchers.remove(dispatcher);
    }

    public List<KeyEventDispatcher> getKeyEventDispatchers() {
        return new ArrayList<>(keyEventDispatchers);
    }

    public void addKeyEventPostProcessor(KeyEventPostProcessor processor) {
        if (processor != null && !keyEventPostProcessors.contains(processor)) {
            keyEventPostProcessors.add(processor);
        }
    }

    public void removeKeyEventPostProcessor(KeyEventPostProcessor processor) {
        keyEventPostProcessors.remove(processor);
    }

    public List<KeyEventPostProcessor> getKeyEventPostProcessors() {
        return new ArrayList<>(keyEventPostProcessors);
    }

    public abstract boolean dispatchKeyEvent(KeyEvent e);

    public abstract boolean postProcessKeyEvent(KeyEvent e);

    public abstract Component getFocusOwner();

    public Component getPermanentFocusOwner() {
        return getFocusOwner();
    }

    public abstract Window getActiveWindow();

    public abstract Window getFocusedWindow();

    public abstract void clearGlobalFocusOwner();

    public void focusNextComponent() {
        Component focusOwner = getFocusOwner();
        if (focusOwner != null) {
            focusOwner.transferFocus();
        }
    }
}
