package swingfx.awt.datatransfer;

/**
 * Signals that the requested data is not supported in this flavor.
 */
public class UnsupportedFlavorException extends Exception {
    public UnsupportedFlavorException(DataFlavor flavor) {
        super((flavor != null) ? flavor.getHumanPresentableName() : "null");
    }
}
