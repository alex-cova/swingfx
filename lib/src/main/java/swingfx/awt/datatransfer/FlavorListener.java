package swingfx.awt.datatransfer;

import java.util.EventListener;

/**
 * Defines an object that listens for FlavorEvents.
 */
@FunctionalInterface
public interface FlavorListener extends EventListener {
    void flavorsChanged(FlavorEvent e);
}
