package swingfx.swing.text;

/**
 * A generic interface for a mutable collection of unique attributes.
 */
public interface MutableAttributeSet extends AttributeSet {
    void addAttribute(Object name, Object value);
    void addAttributes(AttributeSet attributes);
    void removeAttribute(Object name);
    void removeAttributes(java.util.Enumeration<?> names);
    void removeAttributes(AttributeSet attributes);
    void setResolveParent(AttributeSet parent);
}
