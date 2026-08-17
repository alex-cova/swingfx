package swingfx.swing.event;

import java.util.EventObject;

/**
 * An event that characterizes a change in current selection.
 */
public class ListSelectionEvent extends EventObject {
    private final int firstIndex;
    private final int lastIndex;
    private final boolean isAdjusting;

    public ListSelectionEvent(Object source, int firstIndex, int lastIndex, boolean isAdjusting) {
        super(source);
        this.firstIndex = firstIndex;
        this.lastIndex = lastIndex;
        this.isAdjusting = isAdjusting;
    }

    public int getFirstIndex() { return firstIndex; }
    public int getLastIndex() { return lastIndex; }
    public boolean getValueIsAdjusting() { return isAdjusting; }
}
