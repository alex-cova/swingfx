package swingfx.swing;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * ActionMap provides bindings from Objects (known as keys or Action names) to Actions.
 */
public class ActionMap implements Serializable {
    private final Map<Object, Action> arrayTable = new HashMap<>();
    private ActionMap parent;

    public ActionMap() {}

    public void setParent(ActionMap map) {
        this.parent = map;
    }

    public ActionMap getParent() {
        return parent;
    }

    public void put(Object key, Action action) {
        if (key == null) return;
        if (action == null) {
            arrayTable.remove(key);
        } else {
            arrayTable.put(key, action);
        }
    }

    public Action get(Object key) {
        Action value = arrayTable.get(key);
        if (value == null && parent != null) {
            return parent.get(key);
        }
        return value;
    }

    public void remove(Object key) {
        arrayTable.remove(key);
    }

    public void clear() {
        arrayTable.clear();
    }

    public Object[] keys() {
        return arrayTable.keySet().toArray();
    }

    public int size() {
        return arrayTable.size();
    }
}
