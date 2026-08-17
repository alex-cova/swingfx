package swingfx.swing.event;

import java.util.EventListener;

/**
 * Defines the interface for an object that listens to changes in a TreeModel.
 */
public interface TreeModelListener extends EventListener {
    void treeNodesChanged(TreeModelEvent e);
    void treeNodesInserted(TreeModelEvent e);
    void treeNodesRemoved(TreeModelEvent e);
    void treeStructureChanged(TreeModelEvent e);
}
