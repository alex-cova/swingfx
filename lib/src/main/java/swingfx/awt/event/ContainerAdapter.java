package swingfx.awt.event;

/**
 * An abstract adapter class for receiving container events.
 */
public abstract class ContainerAdapter implements ContainerListener {
    @Override public void componentAdded(ContainerEvent e) {}
    @Override public void componentRemoved(ContainerEvent e) {}
}
