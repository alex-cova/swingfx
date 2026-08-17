package swingfx.swing.table;

import java.io.Serializable;

/**
 * A TableColumn represents all the attributes of a column in a JTable.
 */
public class TableColumn implements Serializable {
    public static final String COLUMN_WIDTH_PROPERTY = "columWidth";
    public static final String HEADER_VALUE_PROPERTY = "headerValue";
    public static final String HEADER_RENDERER_PROPERTY = "headerRenderer";
    public static final String CELL_RENDERER_PROPERTY = "cellRenderer";

    protected int modelIndex;
    protected Object identifier;
    protected int width;
    protected int minWidth = 15;
    protected int preferredWidth;
    protected int maxWidth = Integer.MAX_VALUE;
    protected TableCellRenderer headerRenderer;
    protected Object headerValue;
    protected TableCellRenderer cellRenderer;
    protected TableCellEditor cellEditor;
    protected boolean isResizable = true;

    public TableColumn() {
        this(0, 75, null, null);
    }

    public TableColumn(int modelIndex) {
        this(modelIndex, 75, null, null);
    }

    public TableColumn(int modelIndex, int width) {
        this(modelIndex, width, null, null);
    }

    public TableColumn(int modelIndex, int width, TableCellRenderer cellRenderer, TableCellEditor cellEditor) {
        this.modelIndex = modelIndex;
        this.width = width;
        this.preferredWidth = width;
        this.cellRenderer = cellRenderer;
        this.cellEditor = cellEditor;
    }

    public int getModelIndex() { return modelIndex; }
    public void setModelIndex(int modelIndex) { this.modelIndex = modelIndex; }

    public Object getIdentifier() { return identifier != null ? identifier : getHeaderValue(); }
    public void setIdentifier(Object identifier) { this.identifier = identifier; }

    public Object getHeaderValue() { return headerValue; }
    public void setHeaderValue(Object headerValue) { this.headerValue = headerValue; }

    public int getWidth() { return width; }
    public void setWidth(int width) {
        this.width = Math.min(maxWidth, Math.max(minWidth, width));
    }

    public int getPreferredWidth() { return preferredWidth; }
    public void setPreferredWidth(int preferredWidth) { this.preferredWidth = preferredWidth; }

    public int getMinWidth() { return minWidth; }
    public void setMinWidth(int minWidth) { this.minWidth = minWidth; }

    public int getMaxWidth() { return maxWidth; }
    public void setMaxWidth(int maxWidth) { this.maxWidth = maxWidth; }

    public boolean getResizable() { return isResizable; }
    public void setResizable(boolean isResizable) { this.isResizable = isResizable; }

    public TableCellRenderer getCellRenderer() { return cellRenderer; }
    public void setCellRenderer(TableCellRenderer cellRenderer) { this.cellRenderer = cellRenderer; }

    public TableCellEditor getCellEditor() { return cellEditor; }
    public void setCellEditor(TableCellEditor cellEditor) { this.cellEditor = cellEditor; }

    public TableCellRenderer getHeaderRenderer() { return headerRenderer; }
    public void setHeaderRenderer(TableCellRenderer headerRenderer) { this.headerRenderer = headerRenderer; }
}
