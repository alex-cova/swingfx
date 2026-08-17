package swingfx.swing.tree;

/**
 * Defines the requirements for a tree node object that can change by having children added or removed.
 */
public interface MutableTreeNode extends TreeNode {
    void insert(MutableTreeNode child, int index);
    void remove(int index);
    void remove(MutableTreeNode node);
    void setUserObject(Object object);
    void removeFromParent();
    void setParent(MutableTreeNode newParent);
}
