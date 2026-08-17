package swingfx.swing.event;

import swingfx.swing.table.TableColumnModel;
import java.util.EventObject;

/**
 * <tt>TableColumnModelEvent</tt> is used to notify listeners that a table
 * column model has changed, such as a column was added, removed, or moved.
 */
public class TableColumnModelEvent extends EventObject {

    protected int fromIndex;
    protected int toIndex;

    public TableColumnModelEvent(TableColumnModel source, int from, int to) {
        super(source);
        this.fromIndex = from;
        this.toIndex = to;
    }

    public int getFromIndex() {
        return fromIndex;
    }

    public int getToIndex() {
        return toIndex;
    }
}
