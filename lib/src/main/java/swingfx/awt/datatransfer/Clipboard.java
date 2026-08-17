package swingfx.awt.datatransfer;

import javafx.application.Platform;
import javafx.scene.input.ClipboardContent;
import swingfx.core.SwingFxToolkit;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * A class that implements a mechanism to transfer data using cut, copy or paste operations.
 */
public class Clipboard {

    private static Clipboard systemClipboard;

    private final String name;
    private Transferable contents;
    private ClipboardOwner owner;
    private final List<FlavorListener> flavorListeners = new ArrayList<>();

    public Clipboard(String name) {
        this.name = name;
    }

    public static synchronized Clipboard getSystemClipboard() {
        if (systemClipboard == null) {
            systemClipboard = new Clipboard("System") {
                @Override
                public synchronized void setContents(Transferable contents, ClipboardOwner owner) {
                    super.setContents(contents, owner);
                    // Sync with JavaFX system clipboard if on FX thread or via runLater
                    try {
                        if (contents != null && contents.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                            String text = (String) contents.getTransferData(DataFlavor.stringFlavor);
                            SwingFxToolkit.runOnFxThread(() -> {
                                javafx.scene.input.Clipboard fxClip = javafx.scene.input.Clipboard.getSystemClipboard();
                                ClipboardContent content = new ClipboardContent();
                                content.putString(text);
                                fxClip.setContent(content);
                            });
                        }
                    } catch (Exception ignored) {}
                }

                @Override
                public synchronized Transferable getContents(Object requestor) {
                    // Try to fetch newest string from JavaFX clipboard if available
                    try {
                        javafx.scene.input.Clipboard fxClip = javafx.scene.input.Clipboard.getSystemClipboard();
                        if (fxClip.hasString()) {
                            String str = fxClip.getString();
                            return new StringSelection(str);
                        }
                    } catch (Throwable ignored) {}
                    return super.getContents(requestor);
                }
            };
        }
        return systemClipboard;
    }

    public String getName() {
        return name;
    }

    public synchronized void setContents(Transferable contents, ClipboardOwner owner) {
        ClipboardOwner oldOwner = this.owner;
        Transferable oldContents = this.contents;

        this.owner = owner;
        this.contents = contents;

        if (oldOwner != null && oldOwner != owner) {
            oldOwner.lostOwnership(this, oldContents);
        }
        fireFlavorChanged();
    }

    public synchronized Transferable getContents(Object requestor) {
        return contents;
    }

    public DataFlavor[] getAvailableDataFlavors() {
        Transferable c = getContents(null);
        if (c == null) return new DataFlavor[0];
        return c.getTransferDataFlavors();
    }

    public boolean isDataFlavorAvailable(DataFlavor flavor) {
        Transferable c = getContents(null);
        if (c == null) return false;
        return c.isDataFlavorSupported(flavor);
    }

    public Object getData(DataFlavor flavor) throws UnsupportedFlavorException, IOException {
        Transferable c = getContents(null);
        if (c == null) {
            throw new UnsupportedFlavorException(flavor);
        }
        return c.getTransferData(flavor);
    }

    public synchronized void addFlavorListener(FlavorListener listener) {
        if (listener != null) flavorListeners.add(listener);
    }

    public synchronized void removeFlavorListener(FlavorListener listener) {
        flavorListeners.remove(listener);
    }

    public synchronized FlavorListener[] getFlavorListeners() {
        return flavorListeners.toArray(new FlavorListener[0]);
    }

    private void fireFlavorChanged() {
        if (!flavorListeners.isEmpty()) {
            FlavorEvent e = new FlavorEvent(this);
            for (FlavorListener l : new ArrayList<>(flavorListeners)) {
                l.flavorsChanged(e);
            }
        }
    }
}
