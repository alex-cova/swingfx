package swingfx.swing.event;

import java.util.EventObject;

/**
 * CaretEvent is used to notify interested parties that the text caret has changed in the event source.
 */
public abstract class CaretEvent extends EventObject {
    public CaretEvent(Object source) {
        super(source);
    }
    public abstract int getDot();
    public abstract int getMark();
}
