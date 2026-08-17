package swingfx.swing.event;

import java.util.EventListener;

/**
 * Interface for an observer to register to receive notifications of changes to a text document.
 */
public interface DocumentListener extends EventListener {
    void insertUpdate(DocumentEvent e);
    void removeUpdate(DocumentEvent e);
    void changedUpdate(DocumentEvent e);
}
