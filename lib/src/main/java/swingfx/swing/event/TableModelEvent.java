package swingfx.swing.event;

import java.util.EventObject;

/**
 * TableModelEvent is used to notify listeners that a table model has changed.
 */
public class TableModelEvent extends EventObject {
    public static final int INSERT = 1;
    public static final int UPDATE = 0;
    public static final int DELETE = -1;
    public static final int ALL_COLUMNS = -1;
    public static final int HEADER_ROW = -1;

    protected int type;
    protected int firstRow;
    protected int lastRow;
    protected int column;

    public TableModelEvent(Object source) {
        this(source, 0, Integer.MAX_VALUE, ALL_COLUMNS, UPDATE);
    }

    public TableModelEvent(Object source, int row) {
        this(source, row, row, ALL_COLUMNS, UPDATE);
    }

    public TableModelEvent(Object source, int firstRow, int lastRow) {
        this(source, firstRow, lastRow, ALL_COLUMNS, UPDATE);
    }

    public TableModelEvent(Object source, int firstRow, int lastRow, int column) {
        this(source, firstRow, lastRow, column, UPDATE);
    }

    public TableModelEvent(Object source, int firstRow, int lastRow, int column, int type) {
        super(source);
        this.firstRow = firstRow;
        this.lastRow = lastRow;
        this.column = column;
        this.type = type;
    }

    public int getFirstRow() { return firstRow; }
    public int getLastRow() { return lastRow; }
    public int getColumn() { return column; }
    public int getType() { return type; }
}
