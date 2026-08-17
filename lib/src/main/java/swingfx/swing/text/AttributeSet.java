package swingfx.swing.text;

import java.util.Enumeration;

/**
 * A collection of unique attributes.
 */
public interface AttributeSet {
    int getAttributeCount();
    boolean isDefined(Object attrName);
    boolean isEqual(AttributeSet attr);
    AttributeSet copyAttributes();
    Object getAttribute(Object key);
    Enumeration<?> getAttributeNames();
    boolean containsAttribute(Object name, Object value);
    boolean containsAttributes(AttributeSet attributes);
    AttributeSet getResolveParent();
}
