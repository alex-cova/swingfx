package swingfx.swing.text;

import swingfx.swing.Action;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;

/**
 * Establishes the set of things needed by a text component to be a reasonably functioning editor for some type of text content.
 */
public abstract class EditorKit implements Cloneable, Serializable {

    public EditorKit() {}

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    public void install(JTextComponent c) {}

    public void deinstall(JTextComponent c) {}

    public abstract String getContentType();

    public abstract Document createDefaultDocument();

    public abstract Action[] getActions();

    public abstract void read(InputStream in, Document doc, int pos) throws IOException, BadLocationException;

    public abstract void write(OutputStream out, Document doc, int pos, int len) throws IOException, BadLocationException;

    public abstract void read(Reader in, Document doc, int pos) throws IOException, BadLocationException;

    public abstract void write(Writer out, Document doc, int pos, int len) throws IOException, BadLocationException;

    public ViewFactory getViewFactory() {
        return null;
    }
}
