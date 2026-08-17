package swingfx.swing.text;

import swingfx.swing.event.ChangeListener;

/**
 * A collection of attributes to associate with an element in a document.
 */
public interface Style extends MutableAttributeSet {
    String getName();
    void addChangeListener(ChangeListener l);
    void removeChangeListener(ChangeListener l);
}
