package swingfx.awt.event;

import swingfx.awt.Component;
import swingfx.awt.Container;

/**
 * A low-level event which indicates that a container's contents changed because a component was added or removed.
 */
public class ContainerEvent extends ComponentEvent {
    public static final int CONTAINER_FIRST = 300;
    public static final int COMPONENT_ADDED = 300;
    public static final int COMPONENT_REMOVED = 301;
    public static final int CONTAINER_LAST = 301;

    private final Component child;

    public ContainerEvent(Component source, int id, Component child) {
        super(source, id);
        this.child = child;
    }

    public Container getContainer() {
        return (source instanceof Container) ? (Container) source : null;
    }

    public Component getChild() {
        return child;
    }
}
