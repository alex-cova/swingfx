package swingfx.swing;

import java.beans.PropertyChangeListener;
import java.io.Serializable;
import java.util.Hashtable;

import swingfx.swing.plaf.ComponentUI;

/**
 * A table of defaults for Swing components.
 */
public class UIDefaults extends Hashtable<Object, Object> implements Serializable {

    public interface LazyValue {
        Object createValue(UIDefaults table);
    }

    public interface ActiveValue {
        Object createValue(UIDefaults table);
    }

    public static class LazyInputMap implements LazyValue {
        private final Object[] bindings;

        public LazyInputMap(Object[] bindings) {
            this.bindings = bindings;
        }

        @Override
        public Object createValue(UIDefaults table) {
            InputMap inputMap = new InputMap();
            if (bindings != null) {
                for (int i = 0; i < bindings.length; i += 2) {
                    if (bindings[i] instanceof String s && i + 1 < bindings.length) {
                        inputMap.put(KeyStroke.getKeyStroke(s), bindings[i + 1]);
                    }
                }
            }
            return inputMap;
        }
    }

    public UIDefaults() {
        super();
    }

    public UIDefaults(int initialCapacity, float loadFactor) {
        super(initialCapacity, loadFactor);
    }

    public UIDefaults(Object[] keyValueList) {
        super(keyValueList != null ? Math.max(1, keyValueList.length / 2) : 1);
        if (keyValueList != null) {
            for (int i = 0; i < keyValueList.length; i += 2) {
                if (i + 1 < keyValueList.length) {
                    put(keyValueList[i], keyValueList[i + 1]);
                }
            }
        }
    }

    @Override
    public Object get(Object key) {
        Object value = super.get(key);
        if (value instanceof LazyValue lv) {
            value = lv.createValue(this);
            super.put(key, value);
        } else if (value instanceof ActiveValue av) {
            value = av.createValue(this);
        }
        return value;
    }

    /**
     * Creates a ComponentUI implementation for the specified component.
     */
    public ComponentUI getUI(JComponent target) {
        return null;
    }

    /**
     * If getUI() fails for any reason, it calls this method before returning null.
     */
    protected void getUIError(String msg) {
        System.err.println("UIDefaults.getUI() failed: " + msg);
    }

    /**
     * Returns the L&F class that renders the given component, using the specified classloader.
     */
    @SuppressWarnings("unchecked")
    public Class<? extends ComponentUI> getUIClass(String uiClassID, ClassLoader uiClassLoader) {
        try {
            Object className = get(uiClassID);
            if (className == null) {
                return null;
            }
            String classNameStr = className.toString();
            ClassLoader loader = (uiClassLoader != null) ? uiClassLoader : Thread.currentThread().getContextClassLoader();
            if (loader == null) {
                loader = ClassLoader.getSystemClassLoader();
            }
            return (Class<? extends ComponentUI>) loader.loadClass(classNameStr);
        } catch (ClassNotFoundException e) {
            return null;
        } catch (ClassCastException e) {
            return null;
        }
    }

    /**
     * Returns the L&F class that renders the given component.
     */
    public Class<? extends ComponentUI> getUIClass(String uiClassID) {
        return getUIClass(uiClassID, null);
    }

    /**
     * Adds a resource bundle to the list of resource bundles.
     */
    public void addResourceBundle(String bundleName) {
        // no-op stub
    }

    /**
     * Adds a PropertyChangeListener to the listener list.
     */
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        // stub
    }

    /**
     * Removes a PropertyChangeListener from the listener list.
     */
    public void removePropertyChangeListener(PropertyChangeListener listener) {
        // stub
    }
}
