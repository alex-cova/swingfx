package swingfx.swing.table;

import java.util.Comparator;

/**
 * An implementation of RowSorter that provides sorting and filtering around a TableModel.
 */
public class TableRowSorter<M extends TableModel> {
    private M model;

    public TableRowSorter() {
        this(null);
    }

    public TableRowSorter(M model) {
        setModel(model);
    }

    public void setModel(M model) {
        this.model = model;
    }

    public M getModel() {
        return model;
    }

    public void setComparator(int column, Comparator<?> comparator) {}
    public void sort() {}
}
