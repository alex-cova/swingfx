package org.jdesktop.swingbinding;

import org.jdesktop.beansbinding.*;
import org.jdesktop.observablecollections.ObservableList;
import org.jdesktop.observablecollections.ObservableListListener;

import java.util.ArrayList;
import java.util.List;

/**
 * A binding that connects an {@link ObservableList} of elements to a JTable,
 * using ELProperty column bindings to extract cell values.
 *
 * @param <E>  the element type in the source list
 * @param <SS> the source object type that holds the list property
 */
public class JTableBinding<E, SS> extends AutoBinding<SS, List<E>, Object, List> {

    private final List<ColumnBinding> columnBindings = new ArrayList<>();
    private Object table; // javax.swing.JTable or swingfx.swing.JTable
    private ObservableListListener listListener;
    private List<E> currentList;

    @SuppressWarnings("unchecked")
    public JTableBinding(AutoBinding.UpdateStrategy strategy, SS source,
                         Property<SS, List<E>> sourceProperty, Object table, String name) {
        super(strategy, source, (Property) sourceProperty, table, (Property) BeanProperty.create("model"), name);
        this.table = table;
    }

    /**
     * Adds a column binding that extracts values from elements using an EL expression.
     *
     * @param columnProperty the EL property to evaluate against each element
     * @return the new ColumnBinding, which can be further configured
     */
    public ColumnBinding addColumnBinding(Property<E, ?> columnProperty) {
        ColumnBinding cb = new ColumnBinding(columnBindings.size(), columnProperty);
        columnBindings.add(cb);
        return cb;
    }

    /**
     * Adds a column binding at a specific index.
     */
    public ColumnBinding addColumnBinding(int index, Property<E, ?> columnProperty) {
        ColumnBinding cb = new ColumnBinding(index, columnProperty);
        columnBindings.add(index, cb);
        return cb;
    }

    public List<ColumnBinding> getColumnBindings() {
        return columnBindings;
    }

    @Override
    public void bind() {
        // Don't call super.bind() — we manage table model directly
        populateTable();
        observeList();
    }

    @Override
    public void unbind() {
        unobserveList();
    }

    @SuppressWarnings("unchecked")
    private void populateTable() {
        List<E> list = getSourceProperty().getValue(getSource());
        this.currentList = list;

        if (table == null || list == null) return;

        int colCount = columnBindings.size();
        String[] colNames = new String[colCount];
        for (int i = 0; i < colCount; i++) {
            colNames[i] = columnBindings.get(i).getColumnName() != null
                    ? columnBindings.get(i).getColumnName()
                    : "Column " + (i + 1);
        }

        Object[][] data = new Object[list.size()][colCount];
        for (int row = 0; row < list.size(); row++) {
            E element = list.get(row);
            for (int col = 0; col < colCount; col++) {
                data[row][col] = evaluateColumn(columnBindings.get(col), element);
            }
        }

        // Set model on the table using reflection
        setTableModel(data, colNames);
    }

    @SuppressWarnings("unchecked")
    private Object evaluateColumn(ColumnBinding cb, E element) {
        try {
            Property<E, ?> prop = cb.getColumnProperty();
            if (prop.isReadable(element)) {
                return prop.getValue(element);
            }
        } catch (Exception e) {
            // Fall through
        }
        return null;
    }

    private void setTableModel(Object[][] data, Object[] columnNames) {
        try {
            // Try to create a DefaultTableModel and set it
            // Support both javax.swing.table.DefaultTableModel and swingfx.swing.table.DefaultTableModel
            Class<?> dtmClass;
            try {
                dtmClass = Class.forName("swingfx.swing.table.DefaultTableModel");
            } catch (ClassNotFoundException e) {
                dtmClass = Class.forName("javax.swing.table.DefaultTableModel");
            }

            Object model = dtmClass.getConstructor(Object[][].class, Object[].class)
                    .newInstance(data, columnNames);

            // Set editable flags per column
            for (int i = 0; i < columnBindings.size(); i++) {
                ColumnBinding cb = columnBindings.get(i);
                if (!cb.isEditable()) {
                    // We'll create a wrapper model — for now, use default editability
                }
            }

            // Apply column classes on the model if needed — DefaultTableModel doesn't require this

            // Set model on table
            table.getClass().getMethod("setModel", model.getClass().getInterfaces().length > 0
                    ? findTableModelInterface(model.getClass()) : model.getClass()).invoke(table, model);
        } catch (Exception e) {
            // Try alternative setModel signature
            try {
                java.lang.reflect.Method setModel = findSetModelMethod(table.getClass());
                if (setModel != null) {
                    Class<?> dtmClass;
                    try {
                        dtmClass = Class.forName("swingfx.swing.table.DefaultTableModel");
                    } catch (ClassNotFoundException ex) {
                        dtmClass = Class.forName("javax.swing.table.DefaultTableModel");
                    }
                    Object model = dtmClass.getConstructor(Object[][].class, Object[].class)
                            .newInstance(data, columnNames);
                    setModel.invoke(table, model);
                }
            } catch (Exception ex) {
                // silently fail
            }
        }
    }

    private java.lang.reflect.Method findSetModelMethod(Class<?> clazz) {
        for (java.lang.reflect.Method m : clazz.getMethods()) {
            if (m.getName().equals("setModel") && m.getParameterCount() == 1) {
                return m;
            }
        }
        return null;
    }

    private Class<?> findTableModelInterface(Class<?> clazz) {
        for (Class<?> iface : clazz.getInterfaces()) {
            if (iface.getSimpleName().equals("TableModel")) return iface;
        }
        // Check superclass interfaces
        if (clazz.getSuperclass() != null) {
            return findTableModelInterface(clazz.getSuperclass());
        }
        return clazz;
    }

    @SuppressWarnings("unchecked")
    private void observeList() {
        List<E> list = currentList;
        if (list instanceof ObservableList) {
            listListener = new ObservableListListener() {
                @Override
                public void listElementsAdded(ObservableList oList, int index, int length) {
                    populateTable();
                }

                @Override
                public void listElementsRemoved(ObservableList oList, int index, java.util.List oldElements) {
                    populateTable();
                }

                @Override
                public void listElementReplaced(ObservableList oList, int index, Object oldElement) {
                    populateTable();
                }

                @Override
                public void listElementPropertyChanged(ObservableList oList, int index) {
                    populateTable();
                }
            };
            ((ObservableList<E>) list).addObservableListListener(listListener);
        }
    }

    @SuppressWarnings("unchecked")
    private void unobserveList() {
        if (currentList instanceof ObservableList && listListener != null) {
            ((ObservableList<E>) currentList).removeObservableListListener(listListener);
            listListener = null;
        }
    }

    /**
     * Represents the binding configuration for a single column in the table.
     */
    public class ColumnBinding {

        private final int index;
        private final Property<E, ?> columnProperty;
        private String columnName;
        private Class<?> columnClass = Object.class;
        private boolean editable = true;

        ColumnBinding(int index, Property<E, ?> columnProperty) {
            this.index = index;
            this.columnProperty = columnProperty;
        }

        public Property<E, ?> getColumnProperty() {
            return columnProperty;
        }

        public ColumnBinding setColumnName(String name) {
            this.columnName = name;
            return this;
        }

        public String getColumnName() {
            return columnName;
        }

        public ColumnBinding setColumnClass(Class<?> clazz) {
            this.columnClass = clazz;
            return this;
        }

        public Class<?> getColumnClass() {
            return columnClass;
        }

        public ColumnBinding setEditable(boolean editable) {
            this.editable = editable;
            return this;
        }

        public boolean isEditable() {
            return editable;
        }

        /**
         * Returns the owning JTableBinding.
         */
        public JTableBinding<E, SS> getBinding() {
            return JTableBinding.this;
        }
    }
}
