package swingfx.awt;

import swingfx.awt.event.ActionListener;
import swingfx.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.List;

/**
 * A TrayIcon object represents a tray icon that can be added to the system tray.
 */
public class TrayIcon {

    public enum MessageType {
        ERROR,
        WARNING,
        INFO,
        NONE
    }

    private Image image;
    private String tooltip;
    private PopupMenu popup;
    private boolean autoSize = false;
    private String actionCommand;

    private final List<ActionListener> actionListeners = new ArrayList<>();
    private final List<MouseListener> mouseListeners = new ArrayList<>();

    public TrayIcon(Image image) {
        this(image, null, null);
    }

    public TrayIcon(Image image, String tooltip) {
        this(image, tooltip, null);
    }

    public TrayIcon(Image image, String tooltip, PopupMenu popup) {
        if (image == null) throw new NullPointerException("image cannot be null");
        this.image = image;
        this.tooltip = tooltip;
        this.popup = popup;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        if (image == null) throw new NullPointerException("image cannot be null");
        this.image = image;
    }

    public PopupMenu getPopupMenu() {
        return popup;
    }

    public void setPopupMenu(PopupMenu popup) {
        this.popup = popup;
    }

    public String getToolTip() {
        return tooltip;
    }

    public void setToolTip(String tooltip) {
        this.tooltip = tooltip;
    }

    public boolean isImageAutoSize() {
        return autoSize;
    }

    public void setImageAutoSize(boolean autosize) {
        this.autoSize = autosize;
    }

    public String getActionCommand() {
        return actionCommand;
    }

    public void setActionCommand(String command) {
        this.actionCommand = command;
    }

    public synchronized void addActionListener(ActionListener listener) {
        if (listener != null) actionListeners.add(listener);
    }

    public synchronized void removeActionListener(ActionListener listener) {
        actionListeners.remove(listener);
    }

    public synchronized ActionListener[] getActionListeners() {
        return actionListeners.toArray(new ActionListener[0]);
    }

    public synchronized void addMouseListener(MouseListener listener) {
        if (listener != null) mouseListeners.add(listener);
    }

    public synchronized void removeMouseListener(MouseListener listener) {
        mouseListeners.remove(listener);
    }

    public synchronized MouseListener[] getMouseListeners() {
        return mouseListeners.toArray(new MouseListener[0]);
    }

    public void displayMessage(String caption, String text, MessageType messageType) {
        // Platform notification dispatch
        System.out.println("[" + messageType + "] " + caption + ": " + text);
    }
}
