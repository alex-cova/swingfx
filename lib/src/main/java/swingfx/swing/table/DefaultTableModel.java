package swingfx.swing.table;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;

/**
 * This is an implementation of TableModel that uses a Vector of Vectors to store the cell value objects.
 */
public class DefaultTableModel extends AbstractTableModel implements Serializable {

    protected List<List<Object>> dataVector = new ArrayList<>();
    protected List<Object> columnIdentifiers = new ArrayList<>();

    @SuppressWarnings("unchecked")
    public Vector<Vector<Object>> getDataVector() {
        Vector<Vector<Object>> result = new Vector<>();
        for (List<Object> row : dataVector) {
            result.add(new Vector<>(row));
        }
        return result;
    }

    public DefaultTableModel() {
        this(0, 0);
    }

    public DefaultTableModel(int rowCount, int columnCount) {
        setRowCount(rowCount);
        setColumnCount(columnCount);
    }

    public DefaultTableModel(Object[][] data, Object[] columnNames) {
        setDataVector(data, columnNames);
    }

    public void setDataVector(Object[][] data, Object[] columnNames) {
        dataVector.clear();
        columnIdentifiers.clear();
        if (columnNames != null) {
            columnIdentifiers.addAll(Arrays.asList(columnNames));
        }
        if (data != null) {
            for (Object[] row : data) {
                List<Object> rowList = new ArrayList<>(Arrays.asList(row));
                dataVector.add(rowList);
            }
        }
        fireTableStructureChanged();
    }

    @Override
    public int getRowCount() {
        return dataVector.size();
    }

    @Override
    public int getColumnCount() {
        return columnIdentifiers.size();
    }

    @Override
    public String getColumnName(int column) {
        if (column >= 0 && column < columnIdentifiers.size()) {
            Object id = columnIdentifiers.get(column);
            return id != null ? id.toString() : super.getColumnName(column);
        }
        return super.getColumnName(column);
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return true;
    }

    @Override
    public Object getValueAt(int row, int column) {
        if (row >= 0 && row < dataVector.size()) {
            List<Object> rowList = dataVector.get(row);
            if (column >= 0 && column < rowList.size()) {
                return rowList.get(column);
            }
        }
        return null;
    }

    @Override
    public void setValueAt(Object aValue, int row, int column) {
        if (row >= 0 && row < dataVector.size()) {
            List<Object> rowList = dataVector.get(row);
            while (rowList.size() <= column) {
                rowList.add(null);
            }
            rowList.set(column, aValue);
            fireTableCellUpdated(row, column);
        }
    }

    public void addRow(Object[] rowData) {
        List<Object> row = new ArrayList<>();
        if (rowData != null) row.addAll(Arrays.asList(rowData));
        dataVector.add(row);
        fireTableRowsInserted(dataVector.size() - 1, dataVector.size() - 1);
    }

    public void insertRow(int row, Object[] rowData) {
        List<Object> r = new ArrayList<>();
        if (rowData != null) r.addAll(Arrays.asList(rowData));
        dataVector.add(row, r);
        fireTableRowsInserted(row, row);
    }

    public void removeRow(int row) {
        dataVector.remove(row);
        fireTableRowsDeleted(row, row);
    }

    public void setRowCount(int rowCount) {
        while (dataVector.size() > rowCount) {
            dataVector.remove(dataVector.size() - 1);
        }
        while (dataVector.size() < rowCount) {
            dataVector.add(new ArrayList<>());
        }
        fireTableDataChanged();
    }

    public void setColumnCount(int columnCount) {
        while (columnIdentifiers.size() > columnCount) {
            columnIdentifiers.remove(columnIdentifiers.size() - 1);
        }
        while (columnIdentifiers.size() < columnCount) {
            columnIdentifiers.add(super.getColumnName(columnIdentifiers.size()));
        }
        fireTableStructureChanged();
    }

    public void addColumn(Object columnName) {
        addColumn(columnName, (Object[]) null);
    }

    public void addColumn(Object columnName, Object[] columnData) {
        columnIdentifiers.add(columnName);
        if (columnData != null) {
            setRowCount(Math.max(dataVector.size(), columnData.length));
            for (int i = 0; i < columnData.length; i++) {
                setValueAt(columnData[i], i, columnIdentifiers.size() - 1);
            }
        }
        fireTableStructureChanged();
    }
}
