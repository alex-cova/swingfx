package swingfx.swing.text;

import swingfx.swing.Action;
import swingfx.swing.KeyStroke;

/**
 * A collection of bindings of KeyStrokes to Actions.
 */
public interface Keymap {
    String getName();
    Action getDefaultAction();
    void setDefaultAction(Action a);
    Action getAction(KeyStroke key);
    KeyStroke[] getBoundKeyStrokes();
    Action[] getBoundActions();
    KeyStroke[] getKeyStrokesForAction(Action a);
    boolean isLocallyDefined(KeyStroke key);
    void addActionForKeyStroke(KeyStroke key, Action a);
    void removeKeyStrokeBinding(KeyStroke key);
    void removeBindings();
    Keymap getResolveParent();
    void setResolveParent(Keymap parent);
}
