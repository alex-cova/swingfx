package swingfx.swing;

import swingfx.swing.event.ListSelectionEvent;
import swingfx.swing.event.ListSelectionListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/**
 * Default data model for list selections.
 */
public class DefaultListSelectionModel implements ListSelectionModel, Cloneable, Serializable {
    private int selectionMode = MULTIPLE_INTERVAL_SELECTION;
    private final BitSet value = new BitSet();
    private int leadIndex = -1;
    private int anchorIndex = -1;
    private boolean isAdjusting = false;
    private final List<ListSelectionListener> listenerList = new ArrayList<>();

    @Override
    public void setSelectionInterval(int index0, int index1) {
        if (index0 < 0 || index1 < 0) return;
        if (selectionMode == SINGLE_SELECTION) {
            index0 = index1;
        }
        clearSelection();
        int min = Math.min(index0, index1);
        int max = Math.max(index0, index1);
        value.set(min, max + 1);
        anchorIndex = index0;
        leadIndex = index1;
        fireValueChanged(min, max);
    }

    @Override
    public void addSelectionInterval(int index0, int index1) {
        if (index0 < 0 || index1 < 0) return;
        if (selectionMode == SINGLE_SELECTION) {
            setSelectionInterval(index0, index1);
            return;
        }
        int min = Math.min(index0, index1);
        int max = Math.max(index0, index1);
        value.set(min, max + 1);
        anchorIndex = index0;
        leadIndex = index1;
        fireValueChanged(min, max);
    }

    @Override
    public void removeSelectionInterval(int index0, int index1) {
        if (index0 < 0 || index1 < 0) return;
        int min = Math.min(index0, index1);
        int max = Math.max(index0, index1);
        value.clear(min, max + 1);
        fireValueChanged(min, max);
    }

    @Override public int getMinSelectionIndex() { return isSelectionEmpty() ? -1 : value.nextSetBit(0); }
    @Override public int getMaxSelectionIndex() { return isSelectionEmpty() ? -1 : value.length() - 1; }
    @Override public boolean isSelectedIndex(int index) { return index >= 0 && value.get(index); }
    @Override public int getAnchorSelectionIndex() { return anchorIndex; }
    @Override public void setAnchorSelectionIndex(int anchorIndex) { this.anchorIndex = anchorIndex; }
    @Override public int getLeadSelectionIndex() { return leadIndex; }
    @Override public void setLeadSelectionIndex(int leadIndex) { this.leadIndex = leadIndex; }

    @Override
    public void clearSelection() {
        int max = getMaxSelectionIndex();
        if (max >= 0) {
            value.clear();
            fireValueChanged(0, max);
        }
    }

    @Override public boolean isSelectionEmpty() { return value.isEmpty(); }
    @Override public void setValueIsAdjusting(boolean isAdjusting) { this.isAdjusting = isAdjusting; }
    @Override public boolean getValueIsAdjusting() { return isAdjusting; }
    @Override public void setSelectionMode(int selectionMode) { this.selectionMode = selectionMode; }
    @Override public int getSelectionMode() { return selectionMode; }

    @Override public void addListSelectionListener(ListSelectionListener l) { if (l != null && !listenerList.contains(l)) listenerList.add(l); }
    @Override public void removeListSelectionListener(ListSelectionListener l) { listenerList.remove(l); }

    protected void fireValueChanged(int firstIndex, int lastIndex) {
        ListSelectionEvent e = new ListSelectionEvent(this, firstIndex, lastIndex, isAdjusting);
        for (ListSelectionListener l : new ArrayList<>(listenerList)) l.valueChanged(e);
    }
}
