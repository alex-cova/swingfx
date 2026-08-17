package org.example;

import org.junit.jupiter.api.Test;
import swingfx.awt.Point;
import swingfx.awt.datatransfer.*;
import swingfx.awt.dnd.*;
import swingfx.swing.JTextField;
import swingfx.swing.TransferHandler;

import static org.junit.jupiter.api.Assertions.*;

public class DataTransferAndDnDTest {

    @Test
    public void testDataFlavorAndStringSelection() throws Exception {
        String testString = "Hello SwingFx DnD!";
        StringSelection selection = new StringSelection(testString);

        assertTrue(selection.isDataFlavorSupported(DataFlavor.stringFlavor));
        assertTrue(selection.isDataFlavorSupported(DataFlavor.plainTextFlavor));
        assertFalse(selection.isDataFlavorSupported(DataFlavor.imageFlavor));

        Object data = selection.getTransferData(DataFlavor.stringFlavor);
        assertEquals(testString, data);

        DataFlavor[] flavors = selection.getTransferDataFlavors();
        assertEquals(2, flavors.length);
    }

    @Test
    public void testClipboardOperations() throws Exception {
        Clipboard clipboard = new Clipboard("TestClipboard");
        assertNull(clipboard.getContents(null));

        StringSelection sel = new StringSelection("Clipboard Payload");
        clipboard.setContents(sel, (cb, contents) -> {});

        Transferable retrieved = clipboard.getContents(null);
        assertNotNull(retrieved);
        assertTrue(clipboard.isDataFlavorAvailable(DataFlavor.stringFlavor));
        assertEquals("Clipboard Payload", retrieved.getTransferData(DataFlavor.stringFlavor));
    }

    @Test
    public void testDnDConstantsAndDropTarget() {
        assertEquals(0x1, DnDConstants.ACTION_COPY);
        assertEquals(0x2, DnDConstants.ACTION_MOVE);
        assertEquals(0x3, DnDConstants.ACTION_COPY_OR_MOVE);

        JTextField field = new JTextField("Initial Text");
        DropTarget dt = new DropTarget(field, new DropTargetListener() {
            @Override public void dragEnter(DropTargetDragEvent dtde) {}
            @Override public void dragOver(DropTargetDragEvent dtde) {}
            @Override public void dropActionChanged(DropTargetDragEvent dtde) {}
            @Override public void dragExit(DropTargetEvent dte) {}
            @Override public void drop(DropTargetDropEvent dtde) {}
        });

        assertEquals(field, dt.getComponent());
        assertEquals(dt, field.getDropTarget());
        assertTrue(dt.isActive());
    }

    @Test
    public void testTransferHandlerPropertyBinding() {
        JTextField field = new JTextField("Transfer Source");
        TransferHandler th = new TransferHandler("text");
        field.setTransferHandler(th);

        assertEquals(th, field.getTransferHandler());
        assertEquals(TransferHandler.COPY, th.getSourceActions(field));

        TransferHandler.TransferSupport support = new TransferHandler.TransferSupport(
                field, new StringSelection("Transferred Content")
        );
        assertTrue(th.canImport(support));
        assertTrue(th.importData(support));
        assertEquals("Transferred Content", field.getText());
    }
}
