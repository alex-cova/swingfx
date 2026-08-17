package swingfx.swing;

import java.util.Collections;
import java.util.List;

/**
 * RowSorter provides the basis for sorting and filtering.
 */
public abstract class RowSorter<M> {

    public static class SortKey {
        private final int column;
        private final SortOrder sortOrder;

        public SortKey(int column, SortOrder sortOrder) {
            this.column = column;
            this.sortOrder = (sortOrder != null) ? sortOrder : SortOrder.UNSORTED;
        }

        public int getColumn() {
            return column;
        }

        public SortOrder getSortOrder() {
            return sortOrder;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o instanceof SortKey sk) {
                return column == sk.column && sortOrder == sk.sortOrder;
            }
            return false;
        }

        @Override
        public int hashCode() {
            return 31 * column + sortOrder.hashCode();
        }
    }

    public RowSorter() {}

    public abstract M getModel();

    public abstract void toggleSortOrder(int column);

    public abstract int convertRowIndexToModel(int index);

    public abstract int convertRowIndexToView(int index);

    public abstract void setSortKeys(List<? extends SortKey> keys);

    public abstract List<? extends SortKey> getSortKeys();

    public abstract int getViewRowCount();

    public abstract int getModelRowCount();

    public abstract void modelStructureChanged();

    public abstract void allRowsChanged();

    public abstract void rowsInserted(int firstRow, int endRow);

    public abstract void rowsDeleted(int firstRow, int endRow);

    public abstract void rowsUpdated(int firstRow, int endRow);

    public abstract void rowsUpdated(int firstRow, int endRow, int column);
}
