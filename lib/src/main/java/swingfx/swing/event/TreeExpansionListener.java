package swingfx.swing.event;

import java.util.EventListener;

/**
 * The listener that's notified when a tree expands or collapses a node.
 */
public interface TreeExpansionListener extends EventListener {
    void treeExpanded(TreeExpansionEvent event);
    void treeCollapsed(TreeExpansionEvent event);
}
