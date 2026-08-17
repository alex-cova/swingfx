package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.TextArea;
import swingfx.awt.Dimension;
import swingfx.awt.Font;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.text.BadLocationException;
import swingfx.swing.text.Document;
import swingfx.swing.text.JTextComponent;

/**
 * A JTextArea is a multi-line area that displays plain text.
 */
public class JTextArea extends JTextComponent {
    private int rows;
    private int columns;
    private boolean lineWrap = false;
    private boolean wrapStyleWord = false;

    public JTextArea() {
        this(null, null, 0, 0);
    }

    public JTextArea(String text) {
        this(null, text, 0, 0);
    }

    public JTextArea(int rows, int columns) {
        this(null, null, rows, columns);
    }

    public JTextArea(String text, int rows, int columns) {
        this(null, text, rows, columns);
    }

    public JTextArea(Document doc) {
        this(doc, null, 0, 0);
    }

    public JTextArea(Document doc, String text, int rows, int columns) {
        if (doc != null) setDocument(doc);
        if (text != null) setText(text);
        setRows(rows);
        setColumns(columns);
    }

    @Override
    protected Node createFxNode() {
        TextArea ta = new TextArea();
        ta.textProperty().addListener((obs, oldV, newV) -> {
            if (doc != null && !getText().equals(newV)) {
                try {
                    doc.remove(0, doc.getLength());
                    if (newV != null && !newV.isEmpty()) {
                        doc.insertString(0, newV, null);
                    }
                } catch (BadLocationException ignored) {}
            }
        });
        ta.caretPositionProperty().addListener((obs, oldV, newV) -> {
            fireCaretUpdate(newV.intValue(), ta.getAnchor());
        });
        return ta;
    }

    public int getRows() { return rows; }
    public void setRows(int rows) {
        if (rows < 0) throw new IllegalArgumentException("rows less than zero.");
        int old = this.rows;
        this.rows = rows;
        if (rows != old) {
            if (fxNode instanceof TextArea ta && rows > 0) {
                SwingFxToolkit.runOnFxThread(() -> ta.setPrefRowCount(rows));
            }
            revalidate();
        }
    }

    public int getColumns() { return columns; }
    public void setColumns(int columns) {
        if (columns < 0) throw new IllegalArgumentException("columns less than zero.");
        int old = this.columns;
        this.columns = columns;
        if (columns != old) {
            if (fxNode instanceof TextArea ta && columns > 0) {
                SwingFxToolkit.runOnFxThread(() -> ta.setPrefColumnCount(columns));
            }
            revalidate();
        }
    }

    public boolean getLineWrap() { return lineWrap; }
    public void setLineWrap(boolean wrap) {
        this.lineWrap = wrap;
        if (fxNode instanceof TextArea ta) {
            SwingFxToolkit.runOnFxThread(() -> ta.setWrapText(wrap));
        }
    }

    public boolean getWrapStyleWord() { return wrapStyleWord; }
    public void setWrapStyleWord(boolean word) { this.wrapStyleWord = word; }

    public void append(String str) {
        try {
            if (doc != null) {
                doc.insertString(doc.getLength(), str, null);
            }
        } catch (BadLocationException ignored) {}
        syncFxText(getText());
    }

    public void insert(String str, int pos) {
        try {
            if (doc != null) {
                doc.insertString(pos, str, null);
            }
        } catch (BadLocationException ignored) {}
        syncFxText(getText());
    }

    public void replaceRange(String str, int start, int end) {
        try {
            if (doc != null) {
                doc.remove(start, end - start);
                doc.insertString(start, str, null);
            }
        } catch (BadLocationException ignored) {}
        syncFxText(getText());
    }

    public int getLineCount() {
        String txt = getText();
        if (txt == null || txt.isEmpty()) return 1;
        int count = 1;
        for (int i = 0; i < txt.length(); i++) {
            if (txt.charAt(i) == '\n') count++;
        }
        return count;
    }

    public int getLineStartOffset(int line) throws BadLocationException {
        String txt = getText();
        if (line < 0 || line >= getLineCount()) throw new BadLocationException("Invalid line", line);
        int curLine = 0;
        int offset = 0;
        while (curLine < line) {
            int next = txt.indexOf('\n', offset);
            if (next == -1) break;
            offset = next + 1;
            curLine++;
        }
        return offset;
    }

    public int getLineEndOffset(int line) throws BadLocationException {
        String txt = getText();
        int start = getLineStartOffset(line);
        int end = txt.indexOf('\n', start);
        return end == -1 ? txt.length() : end + 1;
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        Font f = getFont();
        int charW = f != null ? (int) (f.getSize2D() * 0.6) : 8;
        int charH = f != null ? (int) (f.getSize2D() * 1.5) : 20;
        int col = columns > 0 ? columns : 20;
        int r = rows > 0 ? rows : 5;
        return new Dimension(col * charW + 16, r * charH + 16);
    }
}
