package swingfx.swing.text;

import swingfx.swing.event.DocumentEvent;
import swingfx.swing.event.DocumentListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * An implementation of the document interface to serve as a basis for implementing various documents.
 */
public abstract class AbstractDocument implements Document, Serializable {

    public interface AttributeContext {
        AttributeSet addAttribute(AttributeSet old, Object name, Object value);
        AttributeSet addAttributes(AttributeSet old, AttributeSet attr);
        AttributeSet removeAttribute(AttributeSet old, Object name);
        AttributeSet removeAttributes(AttributeSet old, Enumeration<?> names);
        AttributeSet removeAttributes(AttributeSet old, AttributeSet attr);
        AttributeSet getEmptySet();
        void reclaim(AttributeSet a);
    }

    public interface Content {
        Position createPosition(int offset) throws BadLocationException;
        int length();
        void insertString(int where, String str) throws BadLocationException;
        void remove(int where, int nitems) throws BadLocationException;
        String getString(int where, int len) throws BadLocationException;
        void getChars(int where, int len, Segment txt) throws BadLocationException;
    }

    public abstract class AbstractElement implements Element, MutableAttributeSet, Serializable {
        private final Element parent;
        private final MutableAttributeSet attributes = new SimpleAttributeSet();

        public AbstractElement(Element parent, AttributeSet a) {
            this.parent = parent;
            if (a != null) {
                this.attributes.addAttributes(a);
            }
        }

        @Override public Document getDocument() { return AbstractDocument.this; }
        @Override public Element getParentElement() { return parent; }
        @Override public AttributeSet getAttributes() { return attributes; }
        @Override public int getAttributeCount() { return attributes.getAttributeCount(); }
        @Override public boolean isDefined(Object attrName) { return attributes.isDefined(attrName); }
        @Override public boolean isEqual(AttributeSet attr) { return attributes.isEqual(attr); }
        @Override public AttributeSet copyAttributes() { return attributes.copyAttributes(); }
        @Override public Object getAttribute(Object key) { return attributes.getAttribute(key); }
        @Override public java.util.Enumeration<?> getAttributeNames() { return attributes.getAttributeNames(); }
        @Override public boolean containsAttribute(Object name, Object value) { return attributes.containsAttribute(name, value); }
        @Override public boolean containsAttributes(AttributeSet attrs) { return attributes.containsAttributes(attrs); }
        @Override public AttributeSet getResolveParent() { return attributes.getResolveParent(); }
        @Override public void addAttribute(Object name, Object value) { attributes.addAttribute(name, value); }
        @Override public void addAttributes(AttributeSet attributes) { this.attributes.addAttributes(attributes); }
        @Override public void removeAttribute(Object name) { attributes.removeAttribute(name); }
        @Override public void removeAttributes(java.util.Enumeration<?> names) { attributes.removeAttributes(names); }
        @Override public void removeAttributes(AttributeSet attributes) { this.attributes.removeAttributes(attributes); }
        @Override public void setResolveParent(AttributeSet parent) { attributes.setResolveParent(parent); }
    }

    public class BranchElement extends AbstractElement {
        private final List<Element> children = new ArrayList<>();

        public BranchElement(Element parent, AttributeSet a) {
            super(parent, a);
        }

        @Override public String getName() { return "branch"; }
        @Override public int getStartOffset() { return children.isEmpty() ? 0 : children.get(0).getStartOffset(); }
        @Override public int getEndOffset() { return children.isEmpty() ? 0 : children.get(children.size() - 1).getEndOffset(); }
        @Override public int getElementIndex(int offset) { return 0; }
        @Override public int getElementCount() { return children.size(); }
        @Override public Element getElement(int index) { return (index >= 0 && index < children.size()) ? children.get(index) : null; }
        @Override public boolean isLeaf() { return false; }
    }

    public class LeafElement extends AbstractElement {
        private final int p0;
        private final int p1;

        public LeafElement(Element parent, AttributeSet a, int p0, int p1) {
            super(parent, a);
            this.p0 = p0;
            this.p1 = p1;
        }

        @Override public String getName() { return "content"; }
        @Override public int getStartOffset() { return p0; }
        @Override public int getEndOffset() { return p1; }
        @Override public int getElementIndex(int offset) { return -1; }
        @Override public int getElementCount() { return 0; }
        @Override public Element getElement(int index) { return null; }
        @Override public boolean isLeaf() { return true; }
    }

    protected final StringBuilder content = new StringBuilder();
    protected final List<DocumentListener> listeners = new ArrayList<>();
    protected final Map<Object, Object> properties = new HashMap<>();
    protected DocumentFilter documentFilter;

    protected AbstractDocument() {}

    public DocumentFilter getDocumentFilter() {
        return documentFilter;
    }

    public void setDocumentFilter(DocumentFilter filter) {
        this.documentFilter = filter;
    }

    @Override
    public int getLength() {
        return content.length();
    }

    @Override
    public synchronized void addDocumentListener(DocumentListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    @Override
    public synchronized void removeDocumentListener(DocumentListener listener) {
        listeners.remove(listener);
    }

    @Override
    public synchronized void insertString(int offset, String str, AttributeSet a) throws BadLocationException {
        if (str == null || str.isEmpty()) return;
        if (offset < 0 || offset > content.length()) {
            throw new BadLocationException("Invalid offset", offset);
        }
        if (documentFilter != null) {
            DocumentFilter.FilterBypass fb = new DocumentFilter.FilterBypass() {
                @Override public Document getDocument() { return AbstractDocument.this; }
                @Override public void remove(int offset, int length) throws BadLocationException { handleRemove(offset, length); }
                @Override public void insertString(int offset, String string, AttributeSet attr) throws BadLocationException { handleInsertString(offset, string, attr); }
                @Override public void replace(int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                    handleRemove(offset, length);
                    handleInsertString(offset, text, attrs);
                }
            };
            documentFilter.insertString(fb, offset, str, a);
        } else {
            handleInsertString(offset, str, a);
        }
    }

    protected void handleInsertString(int offset, String str, AttributeSet a) throws BadLocationException {
        if (str == null || str.isEmpty()) return;
        content.insert(offset, str);
        fireInsertUpdate(offset, str.length());
    }

    @Override
    public synchronized void remove(int offs, int len) throws BadLocationException {
        if (len == 0) return;
        if (offs < 0 || offs + len > content.length() || len < 0) {
            throw new BadLocationException("Invalid removal range", offs);
        }
        if (documentFilter != null) {
            DocumentFilter.FilterBypass fb = new DocumentFilter.FilterBypass() {
                @Override public Document getDocument() { return AbstractDocument.this; }
                @Override public void remove(int offset, int length) throws BadLocationException { handleRemove(offset, length); }
                @Override public void insertString(int offset, String string, AttributeSet attr) throws BadLocationException { handleInsertString(offset, string, attr); }
                @Override public void replace(int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                    handleRemove(offset, length);
                    handleInsertString(offset, text, attrs);
                }
            };
            documentFilter.remove(fb, offs, len);
        } else {
            handleRemove(offs, len);
        }
    }

    protected void handleRemove(int offs, int len) throws BadLocationException {
        if (len == 0) return;
        content.delete(offs, offs + len);
        fireRemoveUpdate(offs, len);
    }

    @Override
    public synchronized String getText(int offset, int length) throws BadLocationException {
        if (offset < 0 || offset + length > content.length() || length < 0) {
            throw new BadLocationException("Invalid offset/length", offset);
        }
        return content.substring(offset, offset + length);
    }

    @Override
    public void getText(int offset, int length, Segment txt) throws BadLocationException {
        String s = getText(offset, length);
        txt.array = s.toCharArray();
        txt.offset = 0;
        txt.count = s.length();
    }

    @Override
    public Position createPosition(int offs) throws BadLocationException {
        return () -> offs;
    }

    @Override
    public Position getStartPosition() {
        return () -> 0;
    }

    @Override
    public Position getEndPosition() {
        return () -> getLength();
    }

    @Override
    public Element[] getRootElements() {
        return new Element[]{getDefaultRootElement()};
    }

    @Override
    public Element getDefaultRootElement() {
        return null;
    }

    @Override
    public void render(Runnable r) {
        if (r != null) r.run();
    }

    @Override
    public Object getProperty(Object key) {
        return properties.get(key);
    }

    @Override
    public void putProperty(Object key, Object value) {
        properties.put(key, value);
    }

    protected void fireInsertUpdate(int offset, int length) {
        DocumentEvent e = createEvent(offset, length, DocumentEvent.EventType.INSERT);
        for (DocumentListener l : new ArrayList<>(listeners)) {
            l.insertUpdate(e);
        }
    }

    protected void fireRemoveUpdate(int offset, int length) {
        DocumentEvent e = createEvent(offset, length, DocumentEvent.EventType.REMOVE);
        for (DocumentListener l : new ArrayList<>(listeners)) {
            l.removeUpdate(e);
        }
    }

    protected void fireChangedUpdate(int offset, int length) {
        DocumentEvent e = createEvent(offset, length, DocumentEvent.EventType.CHANGE);
        for (DocumentListener l : new ArrayList<>(listeners)) {
            l.changedUpdate(e);
        }
    }

    protected void fireChangedUpdate() {
        fireChangedUpdate(0, getLength());
    }

    private DocumentEvent createEvent(int offset, int length, DocumentEvent.EventType type) {
        return new DocumentEvent() {
            @Override public int getOffset() { return offset; }
            @Override public int getLength() { return length; }
            @Override public Document getDocument() { return AbstractDocument.this; }
            @Override public EventType getType() { return type; }
            @Override public ElementChange getChange(Element elem) { return null; }
        };
    }
}
