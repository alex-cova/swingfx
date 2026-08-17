package swingfx.swing;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import swingfx.awt.Dimension;
import swingfx.awt.ItemSelectable;
import swingfx.awt.event.ActionEvent;
import swingfx.awt.event.ActionListener;
import swingfx.awt.event.ItemEvent;
import swingfx.awt.event.ItemListener;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.ListDataEvent;
import swingfx.swing.event.ListDataListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/**
 * A component that combines a button or editable field and a drop-down list.
 */
public class JComboBox<E> extends JComponent implements ItemSelectable, ActionListener {

    protected ComboBoxModel<E> dataModel;
    protected ListCellRenderer<? super E> renderer;
    protected boolean isEditable = false;
    protected String actionCommand = "comboBoxChanged";
    private final List<ActionListener> actionListeners = new ArrayList<>();
    private final List<ItemListener> itemListeners = new ArrayList<>();
    private final ObservableList<E> fxItems = FXCollections.observableArrayList();

    public JComboBox() {
        this(new DefaultComboBoxModel<>());
    }

    public JComboBox(ComboBoxModel<E> aModel) {
        setModel(aModel);
    }

    public JComboBox(E[] items) {
        this(new DefaultComboBoxModel<>(items));
    }

    public JComboBox(Vector<E> items) {
        this(new DefaultComboBoxModel<>(items));
    }

    @Override
    protected Node createFxNode() {
        ComboBox<E> cb = new ComboBox<>(fxItems);
        cb.setOnAction(e -> {
            if (dataModel != null) {
                dataModel.setSelectedItem(cb.getValue());
            }
            fireActionEvent();
        });
        cb.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            fireItemStateChanged(new ItemEvent(this, ItemEvent.ITEM_STATE_CHANGED, newV, ItemEvent.SELECTED));
        });
        return cb;
    }

    public void setModel(ComboBoxModel<E> aModel) {
        if (aModel == null) throw new IllegalArgumentException("model must be non-null");
        this.dataModel = aModel;
        syncFxItems();
        aModel.addListDataListener(new ListDataListener() {
            @Override public void intervalAdded(ListDataEvent e) { syncFxItems(); }
            @Override public void intervalRemoved(ListDataEvent e) { syncFxItems(); }
            @Override public void contentsChanged(ListDataEvent e) { syncFxItems(); }
        });
    }

    public ComboBoxModel<E> getModel() {
        return dataModel;
    }

    private void syncFxItems() {
        SwingFxToolkit.runOnFxThread(() -> {
            fxItems.clear();
            if (dataModel != null) {
                for (int i = 0; i < dataModel.getSize(); i++) {
                    fxItems.add(dataModel.getElementAt(i));
                }
                if (fxNode instanceof ComboBox<?> cb) {
                    @SuppressWarnings("unchecked")
                    ComboBox<E> typedCb = (ComboBox<E>) cb;
                    typedCb.setValue((E) dataModel.getSelectedItem());
                }
            }
        });
    }

    public void setEditable(boolean aFlag) {
        this.isEditable = aFlag;
        if (fxNode instanceof ComboBox<?> cb) {
            SwingFxToolkit.runOnFxThread(() -> cb.setEditable(aFlag));
        }
    }

    public boolean isEditable() {
        return isEditable;
    }

    public void setRenderer(ListCellRenderer<? super E> aRenderer) {
        this.renderer = aRenderer;
    }

    public ListCellRenderer<? super E> getRenderer() {
        return renderer;
    }

    public void setSelectedItem(Object anObject) {
        if (dataModel != null) {
            dataModel.setSelectedItem(anObject);
        }
        if (fxNode instanceof ComboBox<?> cb) {
            @SuppressWarnings("unchecked")
            ComboBox<Object> typedCb = (ComboBox<Object>) cb;
            SwingFxToolkit.runOnFxThread(() -> typedCb.setValue(anObject));
        }
    }

    public Object getSelectedItem() {
        return dataModel != null ? dataModel.getSelectedItem() : null;
    }

    public void setSelectedIndex(int anIndex) {
        if (dataModel != null) {
            if (anIndex >= 0 && anIndex < dataModel.getSize()) {
                setSelectedItem(dataModel.getElementAt(anIndex));
            } else if (anIndex == -1) {
                setSelectedItem(null);
            }
        }
    }

    public int getSelectedIndex() {
        if (dataModel != null) {
            Object s = dataModel.getSelectedItem();
            for (int i = 0; i < dataModel.getSize(); i++) {
                if (dataModel.getElementAt(i) != null && dataModel.getElementAt(i).equals(s)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public void addItem(E item) {
        if (dataModel instanceof MutableComboBoxModel<E> mcm) {
            mcm.addElement(item);
        }
    }

    public void insertItemAt(E item, int index) {
        if (dataModel instanceof MutableComboBoxModel<E> mcm) {
            mcm.insertElementAt(item, index);
        }
    }

    public void removeItem(Object anObject) {
        if (dataModel instanceof MutableComboBoxModel<E> mcm) {
            mcm.removeElement(anObject);
        }
    }

    public void removeItemAt(int anIndex) {
        if (dataModel instanceof MutableComboBoxModel<E> mcm) {
            mcm.removeElementAt(anIndex);
        }
    }

    public void removeAllItems() {
        if (dataModel instanceof DefaultComboBoxModel<E> dcm) {
            dcm.removeAllElements();
        }
    }

    public int getItemCount() {
        return dataModel != null ? dataModel.getSize() : 0;
    }

    public E getItemAt(int index) {
        return dataModel != null ? dataModel.getElementAt(index) : null;
    }

    public void setActionCommand(String aCommand) {
        this.actionCommand = aCommand;
    }

    public String getActionCommand() {
        return actionCommand;
    }

    public synchronized void addActionListener(ActionListener l) { if (l != null) actionListeners.add(l); }
    public synchronized void removeActionListener(ActionListener l) { actionListeners.remove(l); }
    @Override public synchronized void addItemListener(ItemListener l) { if (l != null) itemListeners.add(l); }
    @Override public synchronized void removeItemListener(ItemListener l) { itemListeners.remove(l); }

    @Override public Object[] getSelectedObjects() {
        Object selected = getSelectedItem();
        return selected != null ? new Object[]{selected} : new Object[0];
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        fireActionEvent();
    }

    protected void fireActionEvent() {
        ActionEvent e = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, actionCommand);
        for (ActionListener l : new ArrayList<>(actionListeners)) l.actionPerformed(e);
    }

    protected void fireItemStateChanged(ItemEvent e) {
        for (ItemListener l : new ArrayList<>(itemListeners)) l.itemStateChanged(e);
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        return new Dimension(140, 26);
    }

    @Override
    public void updateUI() {
        if (ui == null) {
            setUI(new swingfx.swing.plaf.synth.SynthComboBoxUI());
        }
        super.updateUI();
        syncFxItems();
    }

    @Override
    @SuppressWarnings("unchecked")
    public swingfx.swing.plaf.ComboBoxUI getUI() {
        if (ui == null) {
            updateUI();
        }
        return (swingfx.swing.plaf.ComboBoxUI) ui;
    }

    @Override
    public String getUIClassID() {
        return "ComboBoxUI";
    }

    private ComboBoxEditor editor;

    public ComboBoxEditor getEditor() {
        return editor;
    }

    public void setEditor(ComboBoxEditor anEditor) {
        this.editor = anEditor;
    }
}
