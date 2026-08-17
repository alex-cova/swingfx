package swingfx.swing.text;

import swingfx.swing.event.DocumentListener;

/**
 * The Document is a container for text that serves as the model for Swing text components.
 */
public interface Document {
    int getLength();
    void addDocumentListener(DocumentListener listener);
    void removeDocumentListener(DocumentListener listener);
    void insertString(int offset, String str, AttributeSet a) throws BadLocationException;
    void remove(int offs, int len) throws BadLocationException;
    String getText(int offset, int length) throws BadLocationException;
    void getText(int offset, int length, Segment txt) throws BadLocationException;
    Position createPosition(int offs) throws BadLocationException;
    Position getStartPosition();
    Position getEndPosition();
    Element[] getRootElements();
    Element getDefaultRootElement();
    void render(Runnable r);
    Object getProperty(Object key);
    void putProperty(Object key, Object value);
}
