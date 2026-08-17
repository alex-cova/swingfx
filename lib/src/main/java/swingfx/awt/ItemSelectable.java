package swingfx.awt;

import swingfx.awt.event.ItemListener;

/**
 * The interface for objects which have one or more items for which the selected state can change.
 */
public interface ItemSelectable {
    Object[] getSelectedObjects();
    void addItemListener(ItemListener l);
    void removeItemListener(ItemListener l);
}
