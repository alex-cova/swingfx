package swingfx.swing.event;

import java.util.EventObject;

/**
 * MenuEvent is used to notify interested parties that a menu which is the event source
 * has been posted, selected, or canceled.
 */
public class MenuEvent extends EventObject {
    public MenuEvent(Object source) {
        super(source);
    }
}
