package swingfx.awt;

import swingfx.core.SwingFxToolkit;

/**
 * A Frame is a top-level window with a title and a border.
 */
public class Frame extends Window {
    public static final int NORMAL = 0;
    public static final int ICONIFIED = 1;
    public static final int MAXIMIZED_HORIZ = 2;
    public static final int MAXIMIZED_VERT = 4;
    public static final int MAXIMIZED_BOTH = 6;

    private String title = "";
    private boolean resizable = true;
    private boolean undecorated = false;

    public boolean isUndecorated() {
        return undecorated;
    }

    public void setUndecorated(boolean undecorated) {
        this.undecorated = undecorated;
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                try {
                    stage.initStyle(undecorated ? javafx.stage.StageStyle.UNDECORATED : javafx.stage.StageStyle.DECORATED);
                } catch (Exception ignored) {}
            });
        }
    }

    public Frame() {
        this("");
    }

    public Frame(String title) {
        super();
        setTitle(title);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title != null ? title : "";
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> stage.setTitle(this.title));
        }
    }

    public boolean isResizable() {
        return resizable;
    }

    public void setResizable(boolean resizable) {
        this.resizable = resizable;
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> stage.setResizable(resizable));
        }
    }

    public int getState() {
        if (stage != null && stage.isIconified()) return ICONIFIED;
        return NORMAL;
    }

    public void setState(int state) {
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> stage.setIconified(state == ICONIFIED));
        }
    }

    public int getExtendedState() {
        if (stage != null && stage.isMaximized()) return MAXIMIZED_BOTH;
        return getState();
    }

    public void setExtendedState(int state) {
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                stage.setMaximized((state & MAXIMIZED_BOTH) == MAXIMIZED_BOTH);
                stage.setIconified((state & ICONIFIED) == ICONIFIED);
            });
        }
    }
}
