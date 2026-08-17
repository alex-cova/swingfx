package org.jdesktop.swingx.treetable;

/**
 * Defines the requirements for a tree table node object.
 */
public interface TreeTableNode {
    TreeTableNode getParent();
    TreeTableNode getChildAt(int childIndex);
    int getChildCount();
    int getIndex(TreeTableNode node);
    boolean getAllowsChildren();
    boolean isLeaf();
    int getColumnCount();
    Object getValueAt(int column);
    void setValueAt(Object aValue, int column);
    boolean isEditable(int column);
    Object getUserObject();
    void setUserObject(Object userObject);
}
