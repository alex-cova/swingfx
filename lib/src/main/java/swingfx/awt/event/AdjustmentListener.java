package swingfx.awt.event;

import java.util.EventListener;

/**
 * The listener interface for receiving adjustment events.
 */
@FunctionalInterface
public interface AdjustmentListener extends EventListener {
    void adjustmentValueChanged(AdjustmentEvent e);
}
