package swingfx.swing;

import swingfx.swing.text.AttributeSet;
import swingfx.swing.text.Document;

/**
 * A text component that can be marked up with attributes that are represented graphically.
 */
public class JTextPane extends JEditorPane {

    public JTextPane() {
        super();
        setContentType("text/html");
    }

    public JTextPane(Document doc) {
        this();
        setDocument(doc);
    }

    public void setCharacterAttributes(AttributeSet attr, boolean replace) {
        // Can style rich content
    }

    public void setParagraphAttributes(AttributeSet attr, boolean replace) {
        // Can style paragraphs
    }

    public void replaceSelection(String content) {
        // Replace selected text with content
        if (content != null) {
            Document doc = getDocument();
            if (doc != null) {
                int pos = getCaretPosition();
                try {
                    doc.insertString(pos, content, null);
                } catch (Exception ignored) {}
            }
        }
    }
}
