package swingfx.awt;

import java.util.ArrayList;
import java.util.List;

/**
 * The SystemTray class represents the system tray for a desktop.
 */
public class SystemTray {

    private static final SystemTray INSTANCE = new SystemTray();
    private final List<TrayIcon> icons = new ArrayList<>();

    private SystemTray() {}

    public static SystemTray getSystemTray() {
        if (!isSupported()) {
            throw new UnsupportedOperationException("The system tray is not supported on the current platform");
        }
        return INSTANCE;
    }

    public static boolean isSupported() {
        try {
            return java.awt.SystemTray.isSupported();
        } catch (Throwable t) {
            return false;
        }
    }

    public synchronized void add(TrayIcon trayIcon) throws IllegalArgumentException, NullPointerException {
        if (trayIcon == null) throw new NullPointerException("trayIcon cannot be null");
        if (icons.contains(trayIcon)) throw new IllegalArgumentException("adding TrayIcon that is already in the tray");
        icons.add(trayIcon);
    }

    public synchronized void remove(TrayIcon trayIcon) {
        if (trayIcon != null) {
            icons.remove(trayIcon);
        }
    }

    public synchronized TrayIcon[] getTrayIcons() {
        return icons.toArray(new TrayIcon[0]);
    }

    public Dimension getTrayIconSize() {
        return new Dimension(16, 16);
    }
}
