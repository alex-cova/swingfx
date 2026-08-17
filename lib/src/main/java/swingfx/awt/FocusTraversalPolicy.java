package swingfx.awt;

import java.io.Serializable;

/**
 * A FocusTraversalPolicy defines the order in which Components with a particular focus cycle root are traversed.
 */
public abstract class FocusTraversalPolicy implements Serializable {

    protected FocusTraversalPolicy() {}

    public abstract Component getComponentAfter(Container aContainer, Component aComponent);

    public abstract Component getComponentBefore(Container aContainer, Component aComponent);

    public abstract Component getFirstComponent(Container aContainer);

    public abstract Component getLastComponent(Container aContainer);

    public abstract Component getDefaultComponent(Container aContainer);

    public Component getInitialComponent(Window window) {
        return getDefaultComponent(window);
    }
}
