package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving hierarchy changed events.
 */
@FunctionalInterface
public interface HierarchyListener extends EventListener {
    void hierarchyChanged(HierarchyEvent e);
}
