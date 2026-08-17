package swingfx.awt.datatransfer;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;

/**
 * A Transferable which implements the capability required to transfer a String.
 */
public class StringSelection implements Transferable, ClipboardOwner {

    private static final int STRING = 0;
    private static final int PLAIN_TEXT = 1;

    private static final DataFlavor[] FLAVORS = {
            DataFlavor.stringFlavor,
            DataFlavor.plainTextFlavor
    };

    private final String data;

    public StringSelection(String data) {
        this.data = data != null ? data : "";
    }

    @Override
    public DataFlavor[] getTransferDataFlavors() {
        return FLAVORS.clone();
    }

    @Override
    public boolean isDataFlavorSupported(DataFlavor flavor) {
        for (DataFlavor f : FLAVORS) {
            if (f.equals(flavor)) return true;
        }
        return false;
    }

    @Override
    public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException, IOException {
        if (DataFlavor.stringFlavor.equals(flavor)) {
            return data;
        } else if (DataFlavor.plainTextFlavor.equals(flavor)) {
            return new StringReader(data);
        }
        throw new UnsupportedFlavorException(flavor);
    }

    @Override
    public void lostOwnership(Clipboard clipboard, Transferable contents) {
        // Default implementation does nothing
    }
}
