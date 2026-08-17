package swingfx.swing.event;

import java.util.EventListener;

/**
 * AncestorListener interface to support notification when changes occur to a JComponent or one of its ancestors.
 */
public interface AncestorListener extends EventListener {
    void ancestorAdded(AncestorEvent event);
    void ancestorRemoved(AncestorEvent event);
    void ancestorMoved(AncestorEvent event);
}
