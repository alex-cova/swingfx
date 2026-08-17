package swingfx.swing.text;

import java.io.Serializable;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/**
 * A straightforward implementation of MutableAttributeSet using a hash table.
 */
public class SimpleAttributeSet implements MutableAttributeSet, Serializable, Cloneable {
    public static final AttributeSet EMPTY = new SimpleAttributeSet();
    private final Map<Object, Object> table = new HashMap<>();
    private AttributeSet resolveParent;

    public SimpleAttributeSet() {}

    public SimpleAttributeSet(AttributeSet source) {
        if (source != null) {
            Enumeration<?> names = source.getAttributeNames();
            while (names.hasMoreElements()) {
                Object name = names.nextElement();
                addAttribute(name, source.getAttribute(name));
            }
        }
    }

    public void addAttribute(Object name, Object value) {
        table.put(name, value);
    }

    public void addAttributes(AttributeSet attributes) {
        Enumeration<?> names = attributes.getAttributeNames();
        while (names.hasMoreElements()) {
            Object name = names.nextElement();
            addAttribute(name, attributes.getAttribute(name));
        }
    }

    public void removeAttribute(Object name) {
        table.remove(name);
    }

    public void removeAttributes(Enumeration<?> names) {
        while (names.hasMoreElements()) {
            removeAttribute(names.nextElement());
        }
    }

    public void removeAttributes(AttributeSet attributes) {
        if (attributes != null) {
            removeAttributes(attributes.getAttributeNames());
        }
    }

    public void setResolveParent(AttributeSet parent) {
        this.resolveParent = parent;
    }

    @Override public int getAttributeCount() { return table.size(); }
    @Override public boolean isDefined(Object attrName) { return table.containsKey(attrName); }
    @Override public boolean isEqual(AttributeSet attr) { return equals(attr); }
    @Override public AttributeSet copyAttributes() { return (AttributeSet) clone(); }
    @Override public Object getAttribute(Object key) {
        Object val = table.get(key);
        if (val == null && resolveParent != null) {
            return resolveParent.getAttribute(key);
        }
        return val;
    }
    @Override public Enumeration<?> getAttributeNames() { return Collections.enumeration(table.keySet()); }
    @Override public boolean containsAttribute(Object name, Object value) {
        return value.equals(getAttribute(name));
    }
    @Override public boolean containsAttributes(AttributeSet attributes) {
        Enumeration<?> names = attributes.getAttributeNames();
        while (names.hasMoreElements()) {
            Object name = names.nextElement();
            if (!containsAttribute(name, attributes.getAttribute(name))) return false;
        }
        return true;
    }
    @Override public AttributeSet getResolveParent() { return resolveParent; }

    @Override public Object clone() {
        SimpleAttributeSet clone = new SimpleAttributeSet();
        clone.table.putAll(this.table);
        return clone;
    }

    @Override public boolean equals(Object obj) {
        if (obj instanceof SimpleAttributeSet s) {
            return table.equals(s.table);
        }
        return false;
    }

    @Override public int hashCode() { return table.hashCode(); }
}
