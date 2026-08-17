package swingfx.swing.tree;

import swingfx.swing.event.TreeModelEvent;
import swingfx.swing.event.TreeModelListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A simple tree data model that uses TreeNodes.
 */
public class DefaultTreeModel implements TreeModel, javax.swing.tree.TreeModel, Serializable {
    protected TreeNode root;
    protected List<TreeModelListener> listenerList = new ArrayList<>();
    protected boolean asksAllowsChildren;

    public DefaultTreeModel(TreeNode root) {
        this(root, false);
    }

    public DefaultTreeModel(TreeNode root, boolean asksAllowsChildren) {
        this.root = root;
        this.asksAllowsChildren = asksAllowsChildren;
    }

    @Override
    public Object getRoot() {
        return root;
    }

    public void setRoot(TreeNode root) {
        Object oldRoot = this.root;
        this.root = root;
        if (root == null && oldRoot != null) {
            fireTreeStructureChanged(this, null);
        } else {
            nodeStructureChanged(root);
        }
    }

    @Override
    public Object getChild(Object parent, int index) {
        return ((TreeNode) parent).getChildAt(index);
    }

    @Override
    public int getChildCount(Object parent) {
        return ((TreeNode) parent).getChildCount();
    }

    @Override
    public boolean isLeaf(Object node) {
        if (asksAllowsChildren) return !((TreeNode) node).getAllowsChildren();
        return ((TreeNode) node).isLeaf();
    }

    @Override
    public void valueForPathChanged(TreePath path, Object newValue) {
        MutableTreeNode aNode = (MutableTreeNode) path.getLastPathComponent();
        aNode.setUserObject(newValue);
        nodeChanged(aNode);
    }

    @Override
    public int getIndexOfChild(Object parent, Object child) {
        if (parent == null || child == null) return -1;
        return ((TreeNode) parent).getIndex((TreeNode) child);
    }

    @Override
    public void addTreeModelListener(TreeModelListener l) {
        if (l != null && !listenerList.contains(l)) listenerList.add(l);
    }

    @Override
    public void removeTreeModelListener(TreeModelListener l) {
        listenerList.remove(l);
    }

    public void reload() {
        reload(root);
    }

    public void reload(TreeNode node) {
        if (node != null) {
            fireTreeStructureChanged(this, getPathToRoot(node), null, null);
        }
    }

    public void nodeStructureChanged(TreeNode node) {
        if (node != null) {
            fireTreeStructureChanged(this, getPathToRoot(node), null, null);
        }
    }

    public void nodeChanged(TreeNode node) {
        if (listenerList != null && node != null) {
            TreeNode parent = node.getParent();
            if (parent != null) {
                int anIndex = parent.getIndex(node);
                if (anIndex != -1) {
                    int[] cIndexs = new int[1];
                    cIndexs[0] = anIndex;
                    Object[] cChildren = new Object[1];
                    cChildren[0] = node;
                    nodesChanged(parent, cIndexs);
                }
            } else if (node == getRoot()) {
                nodesChanged(node, null);
            }
        }
    }

    public void nodesChanged(TreeNode node, int[] childIndices) {
        if (node != null) {
            if (childIndices != null) {
                int cCount = childIndices.length;
                if (cCount > 0) {
                    Object[] cChildren = new Object[cCount];
                    for (int i = 0; i < cCount; i++) cChildren[i] = node.getChildAt(childIndices[i]);
                    fireTreeNodesChanged(this, getPathToRoot(node), childIndices, cChildren);
                }
            } else if (node == getRoot()) {
                fireTreeNodesChanged(this, getPathToRoot(node), null, null);
            }
        }
    }

    public TreeNode[] getPathToRoot(TreeNode aNode) {
        return getPathToRoot(aNode, 0);
    }

    protected TreeNode[] getPathToRoot(TreeNode aNode, int depth) {
        TreeNode[] retNodes;
        if (aNode == null) {
            if (depth == 0) return null;
            else retNodes = new TreeNode[depth];
        } else {
            depth++;
            if (aNode == root) retNodes = new TreeNode[depth];
            else retNodes = getPathToRoot(aNode.getParent(), depth);
            retNodes[retNodes.length - depth] = aNode;
        }
        return retNodes;
    }

    protected void fireTreeNodesChanged(Object source, Object[] path, int[] childIndices, Object[] children) {
        TreeModelEvent e = new TreeModelEvent(source, path, childIndices, children);
        for (TreeModelListener l : new ArrayList<>(listenerList)) l.treeNodesChanged(e);
    }

    protected void fireTreeStructureChanged(Object source, Object[] path, int[] childIndices, Object[] children) {
        TreeModelEvent e = new TreeModelEvent(source, path, childIndices, children);
        for (TreeModelListener l : new ArrayList<>(listenerList)) l.treeStructureChanged(e);
    }

    private void fireTreeStructureChanged(Object source, TreePath path) {
        TreeModelEvent e = new TreeModelEvent(source, path);
        for (TreeModelListener l : new ArrayList<>(listenerList)) l.treeStructureChanged(e);
    }

    // javax.swing.tree.TreeModel compatibility methods
    public void valueForPathChanged(javax.swing.tree.TreePath path, Object newValue) {
        if (path != null) {
            Object last = path.getLastPathComponent();
            if (last instanceof MutableTreeNode mtn) {
                mtn.setUserObject(newValue);
                nodeChanged(mtn);
            }
        }
    }

    public void addTreeModelListener(javax.swing.event.TreeModelListener l) {
        // stub - javax listener compatibility
    }

    public void removeTreeModelListener(javax.swing.event.TreeModelListener l) {
        // stub - javax listener compatibility
    }
}
