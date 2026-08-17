package swingfx.swing.event;

import java.util.EventObject;

/**
 * PopupMenuEvent is used to notify interested parties that a popup menu will become visible,
 * will become invisible, or will be canceled.
 */
public class PopupMenuEvent extends EventObject {
    public PopupMenuEvent(Object source) {
        super(source);
    }
}
