package swingfx.swing;

import swingfx.awt.Component;
import swingfx.swing.Icon;
import swingfx.awt.Point;
import swingfx.awt.datatransfer.Clipboard;
import swingfx.awt.datatransfer.DataFlavor;
import swingfx.awt.datatransfer.StringSelection;
import swingfx.awt.datatransfer.Transferable;
import swingfx.awt.datatransfer.UnsupportedFlavorException;
import swingfx.awt.dnd.DnDConstants;
import swingfx.awt.event.ActionEvent;
import swingfx.awt.event.InputEvent;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;

/**
 * TransferHandler is used to handle the transfer of a Transferable to and from Swing components.
 */
public class TransferHandler implements Serializable {

    public static final int NONE = DnDConstants.ACTION_NONE;
    public static final int COPY = DnDConstants.ACTION_COPY;
    public static final int MOVE = DnDConstants.ACTION_MOVE;
    public static final int COPY_OR_MOVE = DnDConstants.ACTION_COPY_OR_MOVE;
    public static final int LINK = DnDConstants.ACTION_LINK;

    private String propertyName;

    public TransferHandler() {
        this(null);
    }

    public TransferHandler(String property) {
        this.propertyName = property;
    }

    public static Action getCopyAction() {
        return new TransferAction("copy", (comp, th) -> th.exportToClipboard(comp, Clipboard.getSystemClipboard(), COPY));
    }

    public static Action getCutAction() {
        return new TransferAction("cut", (comp, th) -> th.exportToClipboard(comp, Clipboard.getSystemClipboard(), MOVE));
    }

    public static Action getPasteAction() {
        return new TransferAction("paste", (comp, th) -> {
            Clipboard clip = Clipboard.getSystemClipboard();
            Transferable t = clip.getContents(null);
            if (t != null) {
                th.importData(new TransferSupport(comp, t));
            }
        });
    }

    public int getSourceActions(JComponent c) {
        return (propertyName != null) ? COPY : NONE;
    }

    public Icon getVisualRepresentation(Transferable t) {
        return null;
    }

    public void exportAsDrag(JComponent comp, InputEvent e, int action) {
        Transferable t = createTransferable(comp);
        if (t != null) {
            exportDone(comp, t, action);
        }
    }

    public void exportToClipboard(JComponent comp, Clipboard clip, int action) throws IllegalStateException {
        if ((action == COPY || action == MOVE) && (getSourceActions(comp) & action) != 0) {
            Transferable t = createTransferable(comp);
            if (t != null) {
                clip.setContents(t, null);
                exportDone(comp, t, action);
            }
        }
    }

    public boolean importData(JComponent comp, Transferable t) {
        return importData(new TransferSupport(comp, t));
    }

    public boolean importData(TransferSupport support) {
        if (propertyName != null && support.getComponent() != null) {
            try {
                if (support.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                    String str = (String) support.getTransferable().getTransferData(DataFlavor.stringFlavor);
                    Method setter = findSetter(support.getComponent().getClass(), propertyName, String.class);
                    if (setter != null) {
                        setter.invoke(support.getComponent(), str);
                        return true;
                    }
                }
            } catch (Exception ignored) {}
        }
        return false;
    }

    public boolean canImport(JComponent comp, DataFlavor[] transferFlavors) {
        return canImport(new TransferSupport(comp, transferFlavors));
    }

    public boolean canImport(TransferSupport support) {
        if (propertyName != null) {
            return support.isDataFlavorSupported(DataFlavor.stringFlavor);
        }
        return false;
    }

    protected Transferable createTransferable(JComponent c) {
        if (propertyName != null && c != null) {
            try {
                Method getter = findGetter(c.getClass(), propertyName);
                if (getter != null) {
                    Object val = getter.invoke(c);
                    if (val != null) {
                        return new StringSelection(val.toString());
                    }
                }
            } catch (Exception ignored) {}
        }
        return null;
    }

    protected void exportDone(JComponent source, Transferable data, int action) {
        if (action == MOVE && propertyName != null && source != null) {
            try {
                Method setter = findSetter(source.getClass(), propertyName, String.class);
                if (setter != null) {
                    setter.invoke(source, "");
                }
            } catch (Exception ignored) {}
        }
    }

    private Method findGetter(Class<?> clazz, String prop) {
        String cap = Character.toUpperCase(prop.charAt(0)) + prop.substring(1);
        try {
            return clazz.getMethod("get" + cap);
        } catch (NoSuchMethodException e) {
            try {
                return clazz.getMethod("is" + cap);
            } catch (NoSuchMethodException ex) {
                return null;
            }
        }
    }

    private Method findSetter(Class<?> clazz, String prop, Class<?> argType) {
        String cap = Character.toUpperCase(prop.charAt(0)) + prop.substring(1);
        try {
            return clazz.getMethod("set" + cap, argType);
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    public static class DropLocation {
        private final Point dropPoint;

        protected DropLocation(Point p) {
            this.dropPoint = p;
        }

        public Point getDropPoint() {
            return dropPoint;
        }

        @Override
        public String toString() {
            return getClass().getName() + "[dropPoint=" + dropPoint + "]";
        }
    }

    public static final class TransferSupport {
        private final Component component;
        private final Transferable transferable;
        private final DataFlavor[] flavors;
        private DropLocation dropLocation;
        private int dropAction = -1;

        public TransferSupport(Component component, Transferable transferable) {
            this.component = component;
            this.transferable = transferable;
            this.flavors = (transferable != null) ? transferable.getTransferDataFlavors() : new DataFlavor[0];
        }

        public TransferSupport(Component component, DataFlavor[] flavors) {
            this.component = component;
            this.transferable = null;
            this.flavors = (flavors != null) ? flavors : new DataFlavor[0];
        }

        public Component getComponent() {
            return component;
        }

        public Transferable getTransferable() {
            return transferable;
        }

        public DataFlavor[] getDataFlavors() {
            return (flavors != null) ? flavors.clone() : new DataFlavor[0];
        }

        public boolean isDataFlavorSupported(DataFlavor flavor) {
            if (transferable != null) {
                return transferable.isDataFlavorSupported(flavor);
            }
            if (flavors != null) {
                for (DataFlavor f : flavors) {
                    if (f.equals(flavor)) return true;
                }
            }
            return false;
        }

        public DropLocation getDropLocation() {
            return dropLocation;
        }

        void setDropLocation(DropLocation loc) {
            this.dropLocation = loc;
        }

        public int getUserDropAction() {
            return dropAction;
        }

        public int getDropAction() {
            return dropAction;
        }

        public void setDropAction(int dropAction) {
            this.dropAction = dropAction;
        }

        public boolean isDrop() {
            return dropLocation != null;
        }
    }

    private static class TransferAction extends AbstractAction {
        interface TransferConsumer {
            void accept(JComponent comp, TransferHandler th);
        }
        private final TransferConsumer action;

        TransferAction(String name, TransferConsumer action) {
            super(name);
            this.action = action;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            Object src = e.getSource();
            if (src instanceof JComponent jc) {
                TransferHandler th = jc.getTransferHandler();
                if (th != null) {
                    action.accept(jc, th);
                }
            }
        }
    }
}
