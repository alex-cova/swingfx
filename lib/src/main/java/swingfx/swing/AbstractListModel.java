package swingfx.swing;

import swingfx.swing.event.ListDataEvent;
import swingfx.swing.event.ListDataListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * The abstract definition for the data model that provides a List with its contents.
 */
public abstract class AbstractListModel<E> implements ListModel<E>, Serializable {
    protected List<ListDataListener> listenerList = new ArrayList<>();

    @Override
    public void addListDataListener(ListDataListener l) {
        if (l != null && !listenerList.contains(l)) listenerList.add(l);
    }

    @Override
    public void removeListDataListener(ListDataListener l) {
        listenerList.remove(l);
    }

    protected void fireContentsChanged(Object source, int index0, int index1) {
        ListDataEvent e = new ListDataEvent(source, ListDataEvent.CONTENTS_CHANGED, index0, index1);
        for (ListDataListener l : new ArrayList<>(listenerList)) l.contentsChanged(e);
    }

    protected void fireIntervalAdded(Object source, int index0, int index1) {
        ListDataEvent e = new ListDataEvent(source, ListDataEvent.INTERVAL_ADDED, index0, index1);
        for (ListDataListener l : new ArrayList<>(listenerList)) l.intervalAdded(e);
    }

    protected void fireIntervalRemoved(Object source, int index0, int index1) {
        ListDataEvent e = new ListDataEvent(source, ListDataEvent.INTERVAL_REMOVED, index0, index1);
        for (ListDataListener l : new ArrayList<>(listenerList)) l.intervalRemoved(e);
    }
}
