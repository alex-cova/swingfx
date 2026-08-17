package swingfx.swing;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * InputMap provides a binding between an input event (currently only KeyStrokes are used) and an Object.
 */
public class InputMap implements Serializable {
    private final Map<KeyStroke, Object> arrayTable = new HashMap<>();
    private InputMap parent;

    public InputMap() {}

    public void setParent(InputMap map) {
        this.parent = map;
    }

    public InputMap getParent() {
        return parent;
    }

    public void put(KeyStroke keyStroke, Object actionMapKey) {
        if (keyStroke == null) return;
        if (actionMapKey == null) {
            arrayTable.remove(keyStroke);
        } else {
            arrayTable.put(keyStroke, actionMapKey);
        }
    }

    public Object get(KeyStroke keyStroke) {
        Object value = arrayTable.get(keyStroke);
        if (value == null && parent != null) {
            return parent.get(keyStroke);
        }
        return value;
    }

    public void remove(KeyStroke key) {
        arrayTable.remove(key);
    }

    public void clear() {
        arrayTable.clear();
    }

    public KeyStroke[] keys() {
        return arrayTable.keySet().toArray(new KeyStroke[0]);
    }

    public int size() {
        return arrayTable.size();
    }
}
