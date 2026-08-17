package swingfx.swing.text;

/**
 * This exception is to report bad locations within a document model.
 */
public class BadLocationException extends Exception {
    public BadLocationException(String s, int offs) {
        super(s + " at offset " + offs);
    }
}
