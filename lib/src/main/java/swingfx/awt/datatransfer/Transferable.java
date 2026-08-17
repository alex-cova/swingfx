package swingfx.awt.datatransfer;

import java.io.IOException;

/**
 * Defines the interface for classes that can be used to provide data for a transfer operation.
 */
public interface Transferable {

    DataFlavor[] getTransferDataFlavors();

    boolean isDataFlavorSupported(DataFlavor flavor);

    Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException, IOException;
}
