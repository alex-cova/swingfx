package swingfx.swing.event;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.EventListener;

/**
 * A class that holds a list of EventListeners.
 */
public class EventListenerList implements Serializable {

    protected transient Object[] listenerList = new Object[0];

    public EventListenerList() {}

    public Object[] getListenerList() {
        return listenerList;
    }

    @SuppressWarnings("unchecked")
    public <T extends EventListener> T[] getListeners(Class<T> t) {
        Object[] lList = listenerList;
        int n = getListenerCount(lList, t);
        T[] result = (T[]) Array.newInstance(t, n);
        int j = 0;
        for (int i = lList.length - 2; i >= 0; i -= 2) {
            if (lList[i] == t) {
                result[j++] = (T) lList[i + 1];
            }
        }
        return result;
    }

    public int getListenerCount() {
        return listenerList.length / 2;
    }

    public int getListenerCount(Class<?> t) {
        return getListenerCount(listenerList, t);
    }

    private int getListenerCount(Object[] list, Class<?> t) {
        int count = 0;
        for (int i = 0; i < list.length; i += 2) {
            if (t == list[i]) count++;
        }
        return count;
    }

    public synchronized <T extends EventListener> void add(Class<T> t, T l) {
        if (l == null) return;
        if (!t.isInstance(l)) {
            throw new IllegalArgumentException("Listener " + l + " is not an instance of " + t);
        }
        int len = listenerList.length;
        Object[] tmp = new Object[len + 2];
        System.arraycopy(listenerList, 0, tmp, 0, len);
        tmp[len] = t;
        tmp[len + 1] = l;
        listenerList = tmp;
    }

    public synchronized <T extends EventListener> void remove(Class<T> t, T l) {
        if (l == null) return;
        int index = -1;
        for (int i = listenerList.length - 2; i >= 0; i -= 2) {
            if (listenerList[i] == t && listenerList[i + 1].equals(l)) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            Object[] tmp = new Object[listenerList.length - 2];
            System.arraycopy(listenerList, 0, tmp, 0, index);
            if (index < tmp.length) {
                System.arraycopy(listenerList, index + 2, tmp, index, tmp.length - index);
            }
            listenerList = tmp;
        }
    }
}
