package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.PasswordField;
import swingfx.swing.text.BadLocationException;
import swingfx.swing.text.Document;

/**
 * JPasswordField is a lightweight component that allows the editing of a single line of text where
 * the view indicates something was typed, but does not show the original characters.
 */
public class JPasswordField extends JTextField {
    private char echoChar = '*';

    public JPasswordField() {
        this(null, null, 0);
    }

    public JPasswordField(String text) {
        this(null, text, 0);
    }

    public JPasswordField(int columns) {
        this(null, null, columns);
    }

    public JPasswordField(String text, int columns) {
        this(null, text, columns);
    }

    public JPasswordField(Document doc, String txt, int columns) {
        super(doc, txt, columns);
    }

    @Override
    protected Node createFxNode() {
        PasswordField pf = new PasswordField();
        pf.setOnAction(e -> postActionEvent());
        pf.textProperty().addListener((obs, oldV, newV) -> {
            if (doc != null && !getText().equals(newV)) {
                try {
                    doc.remove(0, doc.getLength());
                    if (newV != null && !newV.isEmpty()) {
                        doc.insertString(0, newV, null);
                    }
                } catch (BadLocationException ignored) {}
            }
        });
        pf.caretPositionProperty().addListener((obs, oldV, newV) -> {
            fireCaretUpdate(newV.intValue(), pf.getAnchor());
        });
        return pf;
    }

    public char getEchoChar() {
        return echoChar;
    }

    public void setEchoChar(char c) {
        this.echoChar = c;
    }

    public boolean echoCharIsSet() {
        return echoChar != 0;
    }

    public char[] getPassword() {
        String txt = getText();
        return txt != null ? txt.toCharArray() : new char[0];
    }
}
