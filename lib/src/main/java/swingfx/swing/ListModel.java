package swingfx.swing;

import swingfx.swing.event.ListDataEvent;
import swingfx.swing.event.ListDataListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This interface defines the methods components like JList use to get the value of each cell in a list
 * and the length of the list.
 */
public interface ListModel<E> {
    int getSize();
    E getElementAt(int index);
    void addListDataListener(ListDataListener l);
    void removeListDataListener(ListDataListener l);
}
