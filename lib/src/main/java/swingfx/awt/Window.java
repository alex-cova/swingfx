package swingfx.awt;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import swingfx.awt.event.WindowAdapter;
import swingfx.awt.event.WindowListener;
import swingfx.awt.event.WindowStateListener;
import swingfx.core.SwingFxToolkit;
import java.util.ArrayList;
import java.util.List;

/**
 * A Window is a top-level window with no borders and no menubar.
 */
public class Window extends Container {

    public enum Type {
        NORMAL,
        UTILITY,
        POPUP
    }

    public enum ModalExclusionType {
        NO_EXCLUDE,
        APPLICATION_EXCLUDE,
        TOOLKIT_EXCLUDE
    }

    protected Type type = Type.NORMAL;
    protected Stage stage;
    protected Scene scene;
    protected StackPane rootLayout;
    protected Window owner;
    protected boolean alwaysOnTop = false;
    protected boolean focusableWindowState = true;
    protected ModalExclusionType modalExclusionType = ModalExclusionType.NO_EXCLUDE;

    protected final List<WindowListener> windowListeners = new ArrayList<>();
    protected final List<WindowStateListener> windowStateListeners = new ArrayList<>();

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type != null ? type : Type.NORMAL;
    }

    public Window() {
        this(null);
    }

    public Window(Window owner) {
        this.owner = owner;
        initWindow();
    }

    protected void initWindow() {
        SwingFxToolkit.init();
        SwingFxToolkit.runOnFxThread(() -> {
            stage = new Stage();
            if (owner != null && owner.getStage() != null) {
                stage.initOwner(owner.getStage());
            }
            rootLayout = new StackPane();
            if (getFxNode() != null) {
                rootLayout.getChildren().add(getFxNode());
            }
            scene = new Scene(rootLayout, 400, 300);
            stage.setScene(scene);
            setupWindowEvents();
        });
    }

    public Stage getStage() {
        return stage;
    }

    public Scene getScene() {
        return scene;
    }

    protected void setupWindowEvents() {
        if (stage == null) return;

        stage.setOnShown(e -> {
            swingfx.awt.event.WindowEvent we = new swingfx.awt.event.WindowEvent(this, swingfx.awt.event.WindowEvent.WINDOW_OPENED);
            for (WindowListener l : new ArrayList<>(windowListeners)) l.windowOpened(we);
        });

        stage.setOnCloseRequest(e -> {
            swingfx.awt.event.WindowEvent we = new swingfx.awt.event.WindowEvent(this, swingfx.awt.event.WindowEvent.WINDOW_CLOSING);
            for (WindowListener l : new ArrayList<>(windowListeners)) l.windowClosing(we);
        });

        stage.setOnHidden(e -> {
            swingfx.awt.event.WindowEvent we = new swingfx.awt.event.WindowEvent(this, swingfx.awt.event.WindowEvent.WINDOW_CLOSED);
            for (WindowListener l : new ArrayList<>(windowListeners)) l.windowClosed(we);
        });

        stage.iconifiedProperty().addListener((obs, oldV, newV) -> {
            int id = newV ? swingfx.awt.event.WindowEvent.WINDOW_ICONIFIED : swingfx.awt.event.WindowEvent.WINDOW_DEICONIFIED;
            swingfx.awt.event.WindowEvent we = new swingfx.awt.event.WindowEvent(this, id);
            for (WindowListener l : new ArrayList<>(windowListeners)) {
                if (newV) l.windowIconified(we);
                else l.windowDeiconified(we);
            }
        });

        stage.focusedProperty().addListener((obs, oldV, newV) -> {
            int id = newV ? swingfx.awt.event.WindowEvent.WINDOW_ACTIVATED : swingfx.awt.event.WindowEvent.WINDOW_DEACTIVATED;
            swingfx.awt.event.WindowEvent we = new swingfx.awt.event.WindowEvent(this, id);
            for (WindowListener l : new ArrayList<>(windowListeners)) {
                if (newV) l.windowActivated(we);
                else l.windowDeactivated(we);
            }
        });
    }

    public void pack() {
        validate();
        Dimension d = getPreferredSize();
        if (d != null && d.width > 0 && d.height > 0) {
            setSize(d.width, d.height);
        }
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> stage.sizeToScene());
        }
    }

    @Override
    public void setVisible(boolean b) {
        this.visible = b;
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (b) {
                    validate();
                    stage.show();
                } else {
                    stage.hide();
                }
            });
        }
    }

    public void dispose() {
        setVisible(false);
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(stage::close);
        }
    }

    public void toFront() {
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(stage::toFront);
        }
    }

    public void toBack() {
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(stage::toBack);
        }
    }

    public Window getOwner() {
        return owner;
    }

    public boolean isAlwaysOnTop() {
        return alwaysOnTop;
    }

    public void setAlwaysOnTop(boolean alwaysOnTop) {
        this.alwaysOnTop = alwaysOnTop;
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> stage.setAlwaysOnTop(alwaysOnTop));
        }
    }

    public void setLocationRelativeTo(Component c) {
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (c == null) {
                    stage.centerOnScreen();
                } else {
                    Point p = c.getLocationOnScreen();
                    int targetX = p.x + (c.getWidth() - getWidth()) / 2;
                    int targetY = p.y + (c.getHeight() - getHeight()) / 2;
                    setLocation(targetX, targetY);
                }
            });
        }
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        super.setBounds(x, y, width, height);
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (x > 0) stage.setX(x);
                if (y > 0) stage.setY(y);
                if (width > 0) stage.setWidth(width);
                if (height > 0) stage.setHeight(height);
            });
        }
    }

    public void setIconImage(Image image) {
        if (stage != null && image != null && image.getFxImage() != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                stage.getIcons().clear();
                stage.getIcons().add(image.getFxImage());
            });
        }
    }

    public void setFocusableWindowState(boolean focusableWindowState) {
        this.focusableWindowState = focusableWindowState;
    }

    public boolean getFocusableWindowState() {
        return focusableWindowState;
    }

    public void setModalExclusionType(ModalExclusionType exclusionType) {
        this.modalExclusionType = exclusionType != null ? exclusionType : ModalExclusionType.NO_EXCLUDE;
    }

    public ModalExclusionType getModalExclusionType() {
        return modalExclusionType;
    }

    public synchronized void addWindowListener(WindowListener l) { if (l != null) windowListeners.add(l); }
    public synchronized void removeWindowListener(WindowListener l) { windowListeners.remove(l); }
    public synchronized void addWindowStateListener(WindowStateListener l) { if (l != null) windowStateListeners.add(l); }
    public synchronized void removeWindowStateListener(WindowStateListener l) { windowStateListeners.remove(l); }

    private final List<swingfx.awt.event.WindowFocusListener> windowFocusListeners = new ArrayList<>();
    public synchronized void addWindowFocusListener(swingfx.awt.event.WindowFocusListener l) { if (l != null) windowFocusListeners.add(l); }
    public synchronized void removeWindowFocusListener(swingfx.awt.event.WindowFocusListener l) { windowFocusListeners.remove(l); }
}
