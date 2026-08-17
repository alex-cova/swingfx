package swingfx.awt.datatransfer;

/**
 * Defines the interface for classes that will provide data to a clipboard.
 */
public interface ClipboardOwner {
    void lostOwnership(Clipboard clipboard, Transferable contents);
}
