package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import swingfx.awt.Dimension;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.*;
import swingfx.swing.tree.*;
import java.util.ArrayList;
import java.util.List;

/**
 * A control that displays a set of hierarchical data as an outline.
 */
public class JTree extends JComponent implements TreeModelListener {

    protected TreeModel treeModel;
    protected TreeSelectionModel selectionModel;
    protected TreeCellRenderer cellRenderer;
    protected boolean rootVisible = true;
    protected boolean showsRootHandles = true;

    protected final List<TreeSelectionListener> treeSelectionListeners = new ArrayList<>();
    protected final List<TreeExpansionListener> treeExpansionListeners = new ArrayList<>();

    public JTree() {
        this(getDefaultTreeModel());
    }

    public JTree(Object[] value) {
        this(createTreeModel(value));
    }

    public JTree(TreeNode root) {
        this(new DefaultTreeModel(root, false));
    }

    public JTree(TreeNode root, boolean asksAllowsChildren) {
        this(new DefaultTreeModel(root, asksAllowsChildren));
    }

    public JTree(TreeModel newModel) {
        super();
        this.selectionModel = new DefaultTreeSelectionModel();
        this.cellRenderer = new DefaultTreeCellRenderer();
        setModel(newModel);
    }

    protected static TreeModel getDefaultTreeModel() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("JTree");
        DefaultMutableTreeNode parent = new DefaultMutableTreeNode("colors");
        root.add(parent);
        parent.add(new DefaultMutableTreeNode("blue"));
        parent.add(new DefaultMutableTreeNode("violet"));
        parent.add(new DefaultMutableTreeNode("red"));
        parent.add(new DefaultMutableTreeNode("yellow"));
        return new DefaultTreeModel(root);
    }

    protected static TreeModel createTreeModel(Object[] value) {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("root");
        if (value != null) {
            for (Object child : value) {
                root.add(new DefaultMutableTreeNode(child));
            }
        }
        return new DefaultTreeModel(root);
    }

    @Override
    protected Node createFxNode() {
        TreeView<Object> tv = new TreeView<>();
        tv.setShowRoot(rootVisible);
        tv.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if (newV != null) {
                TreePath path = createTreePath(newV);
                if (selectionModel != null) {
                    selectionModel.setSelectionPath(path);
                }
                fireTreeSelectionChanged(path);
            }
        });
        return tv;
    }

    private TreePath createTreePath(TreeItem<Object> item) {
        List<Object> list = new ArrayList<>();
        TreeItem<Object> curr = item;
        while (curr != null) {
            list.add(0, curr.getValue());
            curr = curr.getParent();
        }
        return new TreePath(list.toArray());
    }

    public TreeModel getModel() {
        return treeModel;
    }

    public void setModel(TreeModel newModel) {
        if (this.treeModel != null) {
            this.treeModel.removeTreeModelListener(this);
        }
        this.treeModel = newModel;
        if (this.treeModel != null) {
            this.treeModel.addTreeModelListener(this);
        }
        syncFxTree();
    }

    public TreeSelectionModel getSelectionModel() {
        return selectionModel;
    }

    public void setSelectionModel(TreeSelectionModel selectionModel) {
        this.selectionModel = selectionModel;
    }

    public TreeCellRenderer getCellRenderer() {
        return cellRenderer;
    }

    public void setCellRenderer(TreeCellRenderer x) {
        this.cellRenderer = x;
    }

    public boolean isRootVisible() {
        return rootVisible;
    }

    public void setRootVisible(boolean rootVisible) {
        this.rootVisible = rootVisible;
        if (fxNode instanceof TreeView<?> tv) {
            SwingFxToolkit.runOnFxThread(() -> tv.setShowRoot(rootVisible));
        }
    }

    public boolean getShowsRootHandles() {
        return showsRootHandles;
    }

    public void setShowsRootHandles(boolean newValue) {
        this.showsRootHandles = newValue;
    }

    public TreePath getSelectionPath() {
        return selectionModel != null ? selectionModel.getSelectionPath() : null;
    }

    public void setSelectionPath(TreePath path) {
        if (selectionModel != null) {
            selectionModel.setSelectionPath(path);
        }
    }

    public TreePath[] getSelectionPaths() {
        return selectionModel != null ? selectionModel.getSelectionPaths() : new TreePath[0];
    }

    public void setSelectionPaths(TreePath[] paths) {
        if (selectionModel != null) {
            selectionModel.setSelectionPaths(paths);
        }
    }

    public void expandPath(TreePath path) {
        // Expand in FX Tree
    }

    public void collapsePath(TreePath path) {
        // Collapse in FX Tree
    }

    public boolean isExpanded(TreePath path) {
        return true;
    }

    public boolean isCollapsed(TreePath path) {
        return false;
    }

    @Override
    public void treeNodesChanged(TreeModelEvent e) { syncFxTree(); }
    @Override
    public void treeNodesInserted(TreeModelEvent e) { syncFxTree(); }
    @Override
    public void treeNodesRemoved(TreeModelEvent e) { syncFxTree(); }
    @Override
    public void treeStructureChanged(TreeModelEvent e) { syncFxTree(); }

    private void syncFxTree() {
        if (fxNode instanceof TreeView<?> tv && treeModel != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                @SuppressWarnings("unchecked")
                TreeView<Object> typedTv = (TreeView<Object>) tv;
                Object rootObj = treeModel.getRoot();
                if (rootObj != null) {
                    TreeItem<Object> fxRoot = buildFxTreeItem(rootObj);
                    fxRoot.setExpanded(true);
                    typedTv.setRoot(fxRoot);
                } else {
                    typedTv.setRoot(null);
                }
            });
        }
    }

    private TreeItem<Object> buildFxTreeItem(Object node) {
        TreeItem<Object> item = new TreeItem<>(node);
        if (treeModel != null && !treeModel.isLeaf(node)) {
            int childCount = treeModel.getChildCount(node);
            for (int i = 0; i < childCount; i++) {
                Object child = treeModel.getChild(node, i);
                item.getChildren().add(buildFxTreeItem(child));
            }
            item.setExpanded(true);
        }
        return item;
    }

    public void addTreeSelectionListener(TreeSelectionListener tsl) {
        if (tsl != null && !treeSelectionListeners.contains(tsl)) treeSelectionListeners.add(tsl);
    }

    public void removeTreeSelectionListener(TreeSelectionListener tsl) {
        treeSelectionListeners.remove(tsl);
    }

    public void addTreeExpansionListener(TreeExpansionListener tel) {
        if (tel != null && !treeExpansionListeners.contains(tel)) treeExpansionListeners.add(tel);
    }

    public void removeTreeExpansionListener(TreeExpansionListener tel) {
        treeExpansionListeners.remove(tel);
    }

    protected void fireTreeSelectionChanged(TreePath path) {
        TreeSelectionEvent e = new TreeSelectionEvent(this, path, true, null, path);
        for (TreeSelectionListener l : new ArrayList<>(treeSelectionListeners)) {
            l.valueChanged(e);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        return new Dimension(180, 200);
    }

    @Override
    public void updateUI() {
        super.updateUI();
        syncFxTree();
    }

    @Override
    public String getUIClassID() {
        return "TreeUI";
    }
}
