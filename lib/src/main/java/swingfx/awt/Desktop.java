package swingfx.awt;

import java.io.File;
import java.io.IOException;
import java.net.URI;

/**
 * The Desktop class allows Java applications to launch associated applications registered on the native desktop.
 */
public class Desktop {

    public enum Action {
        OPEN,
        EDIT,
        PRINT,
        MAIL,
        BROWSE,
        APP_EVENT_FOREGROUND,
        APP_EVENT_HIDDEN,
        APP_EVENT_REOPENED,
        APP_EVENT_SCREEN_SLEEP,
        APP_EVENT_SYSTEM_SLEEP,
        APP_EVENT_USER_SESSION,
        APP_ABOUT,
        APP_PREFERENCES,
        APP_OPEN_FILE,
        APP_PRINT_FILE,
        APP_OPEN_URI,
        APP_QUIT_HANDLER,
        APP_SUDDEN_TERMINATION
    }

    private static final Desktop INSTANCE = new Desktop();

    private Desktop() {}

    public static synchronized Desktop getDesktop() {
        if (!isDesktopSupported()) {
            throw new UnsupportedOperationException("Desktop API is not supported on the current platform");
        }
        return INSTANCE;
    }

    public static boolean isDesktopSupported() {
        try {
            return java.awt.Desktop.isDesktopSupported();
        } catch (Throwable t) {
            return true; // Fallback via process launching
        }
    }

    public boolean isSupported(Action action) {
        if (action == null) return false;
        try {
            java.awt.Desktop.Action awtAction = java.awt.Desktop.Action.valueOf(action.name());
            return java.awt.Desktop.getDesktop().isSupported(awtAction);
        } catch (Throwable t) {
            return action == Action.BROWSE || action == Action.OPEN || action == Action.EDIT || action == Action.MAIL;
        }
    }

    public void open(File file) throws IOException {
        if (file == null) throw new NullPointerException("file is null");
        try {
            java.awt.Desktop.getDesktop().open(file);
        } catch (Throwable t) {
            openWithSystem(file.getAbsolutePath());
        }
    }

    public void edit(File file) throws IOException {
        if (file == null) throw new NullPointerException("file is null");
        try {
            java.awt.Desktop.getDesktop().edit(file);
        } catch (Throwable t) {
            openWithSystem(file.getAbsolutePath());
        }
    }

    public void print(File file) throws IOException {
        if (file == null) throw new NullPointerException("file is null");
        try {
            java.awt.Desktop.getDesktop().print(file);
        } catch (Throwable t) {
            throw new IOException("Printing file via Desktop is not supported on this platform", t);
        }
    }

    public void mail(URI mailtoURI) throws IOException {
        if (mailtoURI == null) throw new NullPointerException("mailtoURI is null");
        try {
            java.awt.Desktop.getDesktop().mail(mailtoURI);
        } catch (Throwable t) {
            openWithSystem(mailtoURI.toString());
        }
    }

    public void mail() throws IOException {
        try {
            java.awt.Desktop.getDesktop().mail();
        } catch (Throwable t) {
            openWithSystem("mailto:");
        }
    }

    public void browse(URI uri) throws IOException {
        if (uri == null) throw new NullPointerException("uri is null");
        try {
            java.awt.Desktop.getDesktop().browse(uri);
        } catch (Throwable t) {
            openWithSystem(uri.toString());
        }
    }

    public boolean moveToTrash(File file) {
        if (file == null) throw new NullPointerException("file is null");
        try {
            return java.awt.Desktop.getDesktop().moveToTrash(file);
        } catch (Throwable t) {
            return false;
        }
    }

    private void openWithSystem(String target) throws IOException {
        String os = System.getProperty("os.name", "").toLowerCase();
        ProcessBuilder pb;
        if (os.contains("mac")) {
            pb = new ProcessBuilder("open", target);
        } else if (os.contains("win")) {
            pb = new ProcessBuilder("cmd.exe", "/c", "start", '\"' + target + '\"');
        } else {
            pb = new ProcessBuilder("xdg-open", target);
        }
        pb.start();
    }
}
