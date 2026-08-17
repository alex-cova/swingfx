package swingfx.swing;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import swingfx.awt.Dimension;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.ListDataEvent;
import swingfx.swing.event.ListDataListener;
import swingfx.swing.event.ListSelectionEvent;
import swingfx.swing.event.ListSelectionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A component that displays a list of objects and allows the user to select one or more items.
 */
public class JList<E> extends JComponent {

    public static final int VERTICAL = 0;
    public static final int VERTICAL_WRAP = 1;
    public static final int HORIZONTAL_WRAP = 2;

    private ListModel<E> dataModel;
    private ListSelectionModel selectionModel;
    private ListCellRenderer<? super E> cellRenderer;
    private int visibleRowCount = 8;
    private int fixedCellHeight = -1;
    private final List<ListSelectionListener> selectionListeners = new ArrayList<>();
    private final ObservableList<E> fxItems = FXCollections.observableArrayList();

    public JList() {
        this(new DefaultListModel<>());
    }

    public JList(ListModel<E> dataModel) {
        setModel(dataModel);
        setSelectionModel(new DefaultListSelectionModel());
        setCellRenderer(new DefaultListCellRenderer());
    }

    public JList(E[] listData) {
        DefaultListModel<E> m = new DefaultListModel<>();
        if (listData != null) {
            for (E item : listData) m.addElement(item);
        }
        setModel(m);
        setSelectionModel(new DefaultListSelectionModel());
        setCellRenderer(new DefaultListCellRenderer());
    }

    @Override
    protected Node createFxNode() {
        ListView<E> lv = new ListView<>(fxItems);
        lv.getSelectionModel().selectedIndexProperty().addListener((obs, oldV, newV) -> {
            int idx = newV.intValue();
            if (selectionModel != null && !selectionModel.isSelectedIndex(idx)) {
                selectionModel.setSelectionInterval(idx, idx);
            }
            fireSelectionValueChanged(idx, idx, false);
        });
        return lv;
    }

    public ListModel<E> getModel() {
        return dataModel;
    }

    public void setModel(ListModel<E> model) {
        if (model == null) throw new IllegalArgumentException("model must be non-null");
        this.dataModel = model;
        syncFxItems();
        model.addListDataListener(new ListDataListener() {
            @Override public void intervalAdded(ListDataEvent e) { syncFxItems(); }
            @Override public void intervalRemoved(ListDataEvent e) { syncFxItems(); }
            @Override public void contentsChanged(ListDataEvent e) { syncFxItems(); }
        });
    }

    public void setListData(E[] listData) {
        DefaultListModel<E> m = new DefaultListModel<>();
        if (listData != null) {
            for (E item : listData) m.addElement(item);
        }
        setModel(m);
    }

    private void syncFxItems() {
        SwingFxToolkit.runOnFxThread(() -> {
            fxItems.clear();
            if (dataModel != null) {
                for (int i = 0; i < dataModel.getSize(); i++) {
                    fxItems.add(dataModel.getElementAt(i));
                }
            }
        });
    }

    public ListSelectionModel getSelectionModel() {
        return selectionModel;
    }

    public void setSelectionModel(ListSelectionModel selectionModel) {
        this.selectionModel = selectionModel;
    }

    public ListCellRenderer<? super E> getCellRenderer() {
        return cellRenderer;
    }

    public void setCellRenderer(ListCellRenderer<? super E> cellRenderer) {
        this.cellRenderer = cellRenderer;
    }

    public int getSelectionMode() {
        return selectionModel != null ? selectionModel.getSelectionMode() : ListSelectionModel.MULTIPLE_INTERVAL_SELECTION;
    }

    public void setSelectionMode(int selectionMode) {
        if (selectionModel != null) selectionModel.setSelectionMode(selectionMode);
        if (fxNode instanceof ListView<?> lv) {
            SwingFxToolkit.runOnFxThread(() ->
                    lv.getSelectionModel().setSelectionMode(
                            selectionMode == ListSelectionModel.SINGLE_SELECTION ? SelectionMode.SINGLE : SelectionMode.MULTIPLE));
        }
    }

    public int getSelectedIndex() {
        return selectionModel != null ? selectionModel.getMinSelectionIndex() : -1;
    }

    public void setSelectedIndex(int index) {
        if (selectionModel != null) {
            if (index < 0) selectionModel.clearSelection();
            else selectionModel.setSelectionInterval(index, index);
        }
        if (fxNode instanceof ListView<?> lv) {
            SwingFxToolkit.runOnFxThread(() -> lv.getSelectionModel().select(index));
        }
    }

    public E getSelectedValue() {
        int i = getSelectedIndex();
        return (i >= 0 && dataModel != null && i < dataModel.getSize()) ? dataModel.getElementAt(i) : null;
    }

    public void setSelectedValue(Object anObject, boolean shouldScroll) {
        if (anObject == null) {
            setSelectedIndex(-1);
        } else if (dataModel != null) {
            for (int i = 0; i < dataModel.getSize(); i++) {
                if (anObject.equals(dataModel.getElementAt(i))) {
                    setSelectedIndex(i);
                    return;
                }
            }
            setSelectedIndex(-1);
        }
    }

    public List<E> getSelectedValuesList() {
        List<E> list = new ArrayList<>();
        if (selectionModel != null && dataModel != null) {
            for (int i = 0; i < dataModel.getSize(); i++) {
                if (selectionModel.isSelectedIndex(i)) {
                    list.add(dataModel.getElementAt(i));
                }
            }
        }
        return list;
    }

    public int[] getSelectedIndices() {
        if (selectionModel == null) return new int[0];
        List<Integer> list = new ArrayList<>();
        int max = dataModel != null ? dataModel.getSize() : 0;
        for (int i = 0; i < max; i++) {
            if (selectionModel.isSelectedIndex(i)) list.add(i);
        }
        int[] res = new int[list.size()];
        for (int i = 0; i < res.length; i++) res[i] = list.get(i);
        return res;
    }

    public int getVisibleRowCount() { return visibleRowCount; }
    public void setVisibleRowCount(int visibleRowCount) { this.visibleRowCount = visibleRowCount; }

    public void setFixedCellHeight(int height) {
        this.fixedCellHeight = height;
        if (fxNode instanceof ListView<?> lv) {
            SwingFxToolkit.runOnFxThread(() -> lv.setFixedCellSize(height > 0 ? height : -1));
        }
    }

    public int getFixedCellHeight() {
        return fixedCellHeight;
    }

    public void addListSelectionListener(ListSelectionListener listener) {
        if (listener != null && !selectionListeners.contains(listener)) selectionListeners.add(listener);
    }

    public void removeListSelectionListener(ListSelectionListener listener) {
        selectionListeners.remove(listener);
    }

    protected void fireSelectionValueChanged(int firstIndex, int lastIndex, boolean isAdjusting) {
        ListSelectionEvent e = new ListSelectionEvent(this, firstIndex, lastIndex, isAdjusting);
        for (ListSelectionListener l : new ArrayList<>(selectionListeners)) {
            l.valueChanged(e);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        return new Dimension(120, visibleRowCount * 24 + 10);
    }

    @Override
    public void updateUI() {
        super.updateUI();
        syncFxItems();
    }

    @Override
    public String getUIClassID() {
        return "ListUI";
    }

    public void setDragEnabled(boolean b) {
        // stub - drag not supported in SwingFx
    }

    public void setDropMode(DropMode dropMode) {
        // stub - drop mode not supported in SwingFx
    }

    public void setLayoutOrientation(int layoutOrientation) {
        // stub - layout orientation not supported in SwingFx
    }

    public int getLayoutOrientation() {
        return VERTICAL;
    }
}
