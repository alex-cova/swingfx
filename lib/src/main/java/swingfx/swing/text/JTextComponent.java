package swingfx.swing.text;

import javafx.scene.control.TextInputControl;
import swingfx.awt.Color;
import swingfx.awt.Insets;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.JComponent;
import swingfx.swing.event.CaretEvent;
import swingfx.swing.event.CaretListener;
import java.util.ArrayList;
import java.util.List;

/**
 * JTextComponent is the base class for swing text components.
 */
public abstract class JTextComponent extends JComponent {

    protected Document doc;
    protected boolean editable = true;
    protected Color caretColor;
    protected Color selectionColor;
    protected Color selectedTextColor;
    protected Color disabledTextColor;
    protected Insets margin = new Insets(0, 0, 0, 0);

    protected final List<CaretListener> caretListeners = new ArrayList<>();

    public JTextComponent() {
        setDocument(new PlainDocument());
    }

    public Document getDocument() {
        return doc;
    }

    public void setDocument(Document doc) {
        Document old = this.doc;
        this.doc = doc;
        changeSupport.firePropertyChange("document", old, doc);
        if (doc != null) {
            try {
                String txt = doc.getText(0, doc.getLength());
                syncFxText(txt);
            } catch (BadLocationException ignored) {}
        }
    }

    protected void syncFxText(String txt) {
        if (fxNode instanceof TextInputControl tic) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (!tic.getText().equals(txt)) {
                    tic.setText(txt);
                }
            });
        }
    }

    public String getText() {
        if (doc != null) {
            try {
                return doc.getText(0, doc.getLength());
            } catch (BadLocationException ignored) {}
        }
        return "";
    }

    public void setText(String t) {
        try {
            if (doc != null) {
                doc.remove(0, doc.getLength());
                if (t != null && !t.isEmpty()) {
                    doc.insertString(0, t, null);
                }
            }
        } catch (BadLocationException ignored) {}
        syncFxText(t != null ? t : "");
    }

    public String getSelectedText() {
        if (fxNode instanceof TextInputControl tic) {
            return tic.getSelectedText();
        }
        return "";
    }

    public boolean isEditable() {
        return editable;
    }

    public void setEditable(boolean b) {
        boolean old = this.editable;
        this.editable = b;
        changeSupport.firePropertyChange("editable", old, b);
        if (fxNode instanceof TextInputControl tic) {
            SwingFxToolkit.runOnFxThread(() -> tic.setEditable(b));
        }
    }

    public int getSelectionStart() {
        if (fxNode instanceof TextInputControl tic) {
            return tic.getSelection().getStart();
        }
        return 0;
    }

    public void setSelectionStart(int start) {
        select(start, getSelectionEnd());
    }

    public int getSelectionEnd() {
        if (fxNode instanceof TextInputControl tic) {
            return tic.getSelection().getEnd();
        }
        return 0;
    }

    public void setSelectionEnd(int end) {
        select(getSelectionStart(), end);
    }

    public void select(int selectionStart, int selectionEnd) {
        if (fxNode instanceof TextInputControl tic) {
            SwingFxToolkit.runOnFxThread(() -> tic.selectRange(selectionStart, selectionEnd));
        }
    }

    public void selectAll() {
        if (fxNode instanceof TextInputControl tic) {
            SwingFxToolkit.runOnFxThread(tic::selectAll);
        }
    }

    public int getCaretPosition() {
        if (fxNode instanceof TextInputControl tic) {
            return tic.getCaretPosition();
        }
        return 0;
    }

    public void setCaretPosition(int position) {
        if (fxNode instanceof TextInputControl tic) {
            SwingFxToolkit.runOnFxThread(() -> tic.positionCaret(position));
        }
    }

    public void cut() {
        if (fxNode instanceof TextInputControl tic) {
            SwingFxToolkit.runOnFxThread(tic::cut);
        }
    }

    public void copy() {
        if (fxNode instanceof TextInputControl tic) {
            SwingFxToolkit.runOnFxThread(tic::copy);
        }
    }

    public void paste() {
        if (fxNode instanceof TextInputControl tic) {
            SwingFxToolkit.runOnFxThread(tic::paste);
        }
    }

    public Insets getMargin() { return margin; }
    public void setMargin(Insets m) { this.margin = m; }

    public Color getCaretColor() { return caretColor; }
    public void setCaretColor(Color c) { this.caretColor = c; }

    public Color getSelectionColor() { return selectionColor; }
    public void setSelectionColor(Color c) { this.selectionColor = c; }

    public Color getSelectedTextColor() { return selectedTextColor; }
    public void setSelectedTextColor(Color c) { this.selectedTextColor = c; }

    public Color getDisabledTextColor() { return disabledTextColor; }
    public void setDisabledTextColor(Color c) { this.disabledTextColor = c; }

    protected Caret caret = new DefaultCaret();
    protected Highlighter highlighter = new DefaultHighlighter();
    protected NavigationFilter navigationFilter;
    protected Keymap keymap;

    public Caret getCaret() {
        return caret;
    }

    public void setCaret(Caret c) {
        if (this.caret != null) {
            this.caret.deinstall(this);
        }
        this.caret = c;
        if (this.caret != null) {
            this.caret.install(this);
        }
    }

    public Highlighter getHighlighter() {
        return highlighter;
    }

    public void setHighlighter(Highlighter h) {
        if (this.highlighter != null) {
            this.highlighter.deinstall(this);
        }
        this.highlighter = h;
        if (this.highlighter != null) {
            this.highlighter.install(this);
        }
    }

    public NavigationFilter getNavigationFilter() {
        return navigationFilter;
    }

    public void setNavigationFilter(NavigationFilter filter) {
        this.navigationFilter = filter;
    }

    public Keymap getKeymap() {
        return keymap;
    }

    public void setKeymap(Keymap map) {
        this.keymap = map;
    }

    public synchronized void addCaretListener(CaretListener l) { if (l != null) caretListeners.add(l); }
    public synchronized void removeCaretListener(CaretListener l) { caretListeners.remove(l); }

    protected void fireCaretUpdate(int dot, int mark) {
        CaretEvent e = new CaretEvent(this) {
            @Override public int getDot() { return dot; }
            @Override public int getMark() { return mark; }
        };
        for (CaretListener l : new ArrayList<>(caretListeners)) {
            l.caretUpdate(e);
        }
    }
}
