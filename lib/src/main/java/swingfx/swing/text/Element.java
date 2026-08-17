package swingfx.swing.text;

/**
 * Interface that describes a structural piece of a document.
 */
public interface Element {
    Document getDocument();
    Element getParentElement();
    String getName();
    AttributeSet getAttributes();
    int getStartOffset();
    int getEndOffset();
    int getElementIndex(int offset);
    int getElementCount();
    Element getElement(int index);
    boolean isLeaf();
}
