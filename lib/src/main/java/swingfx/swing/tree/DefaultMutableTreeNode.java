package swingfx.swing.tree;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

/**
 * A DefaultMutableTreeNode is a general-purpose node in a tree data structure.
 */
public class DefaultMutableTreeNode implements Cloneable, MutableTreeNode, Serializable {
    public static final Enumeration<TreeNode> EMPTY_ENUMERATION = Collections.emptyEnumeration();

    protected MutableTreeNode parent;
    protected List<MutableTreeNode> children;
    protected transient Object userObject;
    protected boolean allowsChildren;

    public DefaultMutableTreeNode() {
        this(null, true);
    }

    public DefaultMutableTreeNode(Object userObject) {
        this(userObject, true);
    }

    public DefaultMutableTreeNode(Object userObject, boolean allowsChildren) {
        this.userObject = userObject;
        this.allowsChildren = allowsChildren;
    }

    @Override
    public void insert(MutableTreeNode newChild, int childIndex) {
        if (!allowsChildren) throw new IllegalStateException("node does not allow children");
        if (newChild == null) throw new IllegalArgumentException("new child is null");
        if (isNodeAncestor(newChild)) throw new IllegalArgumentException("new child is an ancestor");

        MutableTreeNode oldParent = (MutableTreeNode) newChild.getParent();
        if (oldParent != null) {
            oldParent.remove(newChild);
        }
        newChild.setParent(this);
        if (children == null) {
            children = new ArrayList<>();
        }
        children.add(childIndex, newChild);
    }

    @Override
    public void remove(int childIndex) {
        MutableTreeNode child = (MutableTreeNode) getChildAt(childIndex);
        children.remove(childIndex);
        child.setParent(null);
    }

    @Override
    public void remove(MutableTreeNode aChild) {
        if (aChild == null) throw new IllegalArgumentException("argument is null");
        if (!isNodeChild(aChild)) throw new IllegalArgumentException("argument is not a child");
        remove(getIndex(aChild));
    }

    public void removeAllChildren() {
        for (int i = getChildCount() - 1; i >= 0; i--) {
            remove(i);
        }
    }

    public void add(MutableTreeNode newChild) {
        if (newChild != null && newChild.getParent() == this) {
            insert(newChild, getChildCount() - 1);
        } else {
            insert(newChild, getChildCount());
        }
    }

    @Override
    public void setParent(MutableTreeNode newParent) {
        this.parent = newParent;
    }

    @Override
    public TreeNode getParent() {
        return parent;
    }

    @Override
    public TreeNode getChildAt(int index) {
        if (children == null) throw new ArrayIndexOutOfBoundsException("node has no children");
        return children.get(index);
    }

    @Override
    public int getChildCount() {
        return children == null ? 0 : children.size();
    }

    @Override
    public int getIndex(TreeNode aChild) {
        if (aChild == null) throw new IllegalArgumentException("argument is null");
        if (!isNodeChild(aChild)) return -1;
        return children.indexOf(aChild);
    }

    @Override
    public boolean getAllowsChildren() {
        return allowsChildren;
    }

    public void setAllowsChildren(boolean allows) {
        if (allows != allowsChildren) {
            allowsChildren = allows;
            if (!allowsChildren) {
                removeAllChildren();
            }
        }
    }

    @Override
    public boolean isLeaf() {
        return getChildCount() == 0;
    }

    @Override
    public void setUserObject(Object userObject) {
        this.userObject = userObject;
    }

    public Object getUserObject() {
        return userObject;
    }

    @Override
    public void removeFromParent() {
        MutableTreeNode parent = (MutableTreeNode) getParent();
        if (parent != null) {
            parent.remove(this);
        }
    }

    public boolean isNodeAncestor(TreeNode anotherNode) {
        if (anotherNode == null) return false;
        TreeNode ancestor = this;
        do {
            if (ancestor == anotherNode) return true;
        } while ((ancestor = ancestor.getParent()) != null);
        return false;
    }

    public boolean isNodeChild(TreeNode aNode) {
        return (aNode != null && getChildCount() != 0 && aNode.getParent() == this);
    }

    public TreeNode getRoot() {
        TreeNode ancestor = this;
        TreeNode previous;
        do {
            previous = ancestor;
            ancestor = ancestor.getParent();
        } while (ancestor != null);
        return previous;
    }

    public int getLevel() {
        TreeNode ancestor = this;
        int levels = 0;
        while ((ancestor = ancestor.getParent()) != null) {
            levels++;
        }
        return levels;
    }

    public TreeNode[] getPath() {
        return getPathToRoot(this, 0);
    }

    protected TreeNode[] getPathToRoot(TreeNode aNode, int depth) {
        TreeNode[] retNodes;
        if (aNode == null) {
            if (depth == 0) return null;
            else retNodes = new TreeNode[depth];
        } else {
            depth++;
            if (aNode == this) retNodes = new TreeNode[depth];
            else retNodes = getPathToRoot(aNode.getParent(), depth);
            retNodes[retNodes.length - depth] = aNode;
        }
        return retNodes;
    }

    @Override
    public Enumeration<? extends TreeNode> children() {
        return children == null ? EMPTY_ENUMERATION : Collections.enumeration(children);
    }

    @Override
    public String toString() {
        return userObject == null ? "" : userObject.toString();
    }
}
