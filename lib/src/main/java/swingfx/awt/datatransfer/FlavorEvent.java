package swingfx.awt.datatransfer;

import java.util.EventObject;

/**
 * An event that is fired when the available DataFlavors have changed in a Clipboard.
 */
public class FlavorEvent extends EventObject {
    public FlavorEvent(Clipboard source) {
        super(source);
    }
}
