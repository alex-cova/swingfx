package swingfx.swing.tree;

import java.util.Enumeration;

/**
 * Defines the requirements for an object that can be used as a tree node in a JTree.
 */
public interface TreeNode {
    TreeNode getChildAt(int childIndex);
    int getChildCount();
    TreeNode getParent();
    int getIndex(TreeNode node);
    boolean getAllowsChildren();
    boolean isLeaf();
    Enumeration<? extends TreeNode> children();
}
