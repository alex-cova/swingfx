package org.jdesktop.swingx.treetable;

/**
 * Defines the requirements for a mutable tree table node object.
 */
public interface MutableTreeTableNode extends TreeTableNode {
    void insert(MutableTreeTableNode child, int index);
    void remove(int index);
    void remove(MutableTreeTableNode node);
    void removeFromParent();
    void setParent(MutableTreeTableNode newParent);
}
