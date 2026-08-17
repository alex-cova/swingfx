package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.TextField;
import swingfx.awt.Dimension;
import swingfx.awt.Font;
import swingfx.awt.event.ActionEvent;
import swingfx.awt.event.ActionListener;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.text.BadLocationException;
import swingfx.swing.text.Document;
import swingfx.swing.text.JTextComponent;
import java.util.ArrayList;
import java.util.List;

/**
 * JTextField is a lightweight component that allows the editing of a single line of text.
 */
public class JTextField extends JTextComponent implements SwingConstants {

    private int columns;
    private int horizontalAlignment = LEADING;
    private final List<ActionListener> actionListeners = new ArrayList<>();
    private String actionCommand;

    public JTextField() {
        this(null, null, 0);
    }

    public JTextField(String text) {
        this(null, text, 0);
    }

    public JTextField(int columns) {
        this(null, null, columns);
    }

    public JTextField(String text, int columns) {
        this(null, text, columns);
    }

    public JTextField(Document doc, String text, int columns) {
        if (doc != null) setDocument(doc);
        if (text != null) setText(text);
        setColumns(columns);
    }

    @Override
    protected Node createFxNode() {
        TextField tf = new TextField();
        tf.setOnAction(e -> postActionEvent());
        tf.textProperty().addListener((obs, oldV, newV) -> {
            if (doc != null && !getText().equals(newV)) {
                try {
                    doc.remove(0, doc.getLength());
                    if (newV != null && !newV.isEmpty()) {
                        doc.insertString(0, newV, null);
                    }
                } catch (BadLocationException ignored) {}
            }
        });
        tf.caretPositionProperty().addListener((obs, oldV, newV) -> {
            fireCaretUpdate(newV.intValue(), tf.getAnchor());
        });
        return tf;
    }

    public int getColumns() {
        return columns;
    }

    public void setColumns(int columns) {
        if (columns < 0) throw new IllegalArgumentException("columns less than zero.");
        int old = this.columns;
        this.columns = columns;
        if (columns != old) {
            if (fxNode instanceof TextField tf && columns > 0) {
                SwingFxToolkit.runOnFxThread(() -> tf.setPrefColumnCount(columns));
            }
            revalidate();
        }
    }

    public int getHorizontalAlignment() {
        return horizontalAlignment;
    }

    public void setHorizontalAlignment(int alignment) {
        this.horizontalAlignment = alignment;
    }

    public void setActionCommand(String command) {
        this.actionCommand = command;
    }

    public String getActionCommand() {
        return actionCommand != null ? actionCommand : getText();
    }

    public synchronized void addActionListener(ActionListener l) {
        if (l != null && !actionListeners.contains(l)) actionListeners.add(l);
    }

    public synchronized void removeActionListener(ActionListener l) {
        actionListeners.remove(l);
    }

    public void postActionEvent() {
        ActionEvent e = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, getActionCommand());
        for (ActionListener l : new ArrayList<>(actionListeners)) {
            l.actionPerformed(e);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        Font f = getFont();
        int charW = f != null ? (int) (f.getSize2D() * 0.6) : 8;
        int charH = f != null ? (int) (f.getSize2D() * 1.5) : 20;
        int col = columns > 0 ? columns : 10;
        return new Dimension(col * charW + 16, charH + 8);
    }

    @Override
    public boolean isValidateRoot() {
        return true;
    }

    @Override
    public String getUIClassID() {
        return "TextFieldUI";
    }

    protected int getColumnWidth() {
        Font f = getFont();
        return f != null ? (int) (f.getSize2D() * 0.6) : 8;
    }
}
