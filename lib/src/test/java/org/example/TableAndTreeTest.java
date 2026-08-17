package org.example;

import org.junit.jupiter.api.Test;
import swingfx.swing.table.DefaultTableModel;
import swingfx.swing.tree.DefaultMutableTreeNode;
import swingfx.swing.tree.DefaultTreeModel;
import swingfx.swing.tree.TreePath;
import static org.junit.jupiter.api.Assertions.*;

class TableAndTreeTest {

    @Test
    void testDefaultTableModel() {
        String[] cols = {"ID", "Name", "Score"};
        Object[][] data = {
                {1, "Alice", 95},
                {2, "Bob", 80}
        };
        DefaultTableModel model = new DefaultTableModel(data, cols);
        assertEquals(2, model.getRowCount());
        assertEquals(3, model.getColumnCount());
        assertEquals("Name", model.getColumnName(1));
        assertEquals("Alice", model.getValueAt(0, 1));

        model.setValueAt("Alice Cooper", 0, 1);
        assertEquals("Alice Cooper", model.getValueAt(0, 1));

        model.addRow(new Object[]{3, "Charlie", 90});
        assertEquals(3, model.getRowCount());
        assertEquals("Charlie", model.getValueAt(2, 1));

        model.removeRow(1);
        assertEquals(2, model.getRowCount());
        assertEquals("Charlie", model.getValueAt(1, 1));
    }

    @Test
    void testDefaultTreeModel() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Root");
        DefaultMutableTreeNode child1 = new DefaultMutableTreeNode("Child 1");
        DefaultMutableTreeNode child2 = new DefaultMutableTreeNode("Child 2");
        DefaultMutableTreeNode grandChild = new DefaultMutableTreeNode("GrandChild");

        root.add(child1);
        root.add(child2);
        child1.add(grandChild);

        DefaultTreeModel model = new DefaultTreeModel(root);
        assertEquals(root, model.getRoot());
        assertEquals(2, model.getChildCount(root));
        assertEquals(child1, model.getChild(root, 0));
        assertEquals(1, model.getChildCount(child1));
        assertEquals(grandChild, model.getChild(child1, 0));
        assertTrue(model.isLeaf(grandChild));
        assertFalse(model.isLeaf(child1));

        TreePath path = new TreePath(new Object[]{root, child1, grandChild});
        assertEquals(grandChild, path.getLastPathComponent());
        assertEquals(3, path.getPathCount());
    }
}
