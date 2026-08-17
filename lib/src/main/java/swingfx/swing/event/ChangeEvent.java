package swingfx.swing.event;

import java.util.EventObject;

/**
 * ChangeEvent is used to notify interested parties that state has changed in the event source.
 */
public class ChangeEvent extends EventObject {
    public ChangeEvent(Object source) {
        super(source);
    }
}
