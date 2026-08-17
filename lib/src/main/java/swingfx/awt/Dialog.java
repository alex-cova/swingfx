package swingfx.awt;

import javafx.stage.Modality;
import swingfx.core.SwingFxToolkit;

/**
 * A Dialog is a top-level window with a title and a border that is typically used to take some form of input from the user.
 */
public class Dialog extends Window {
    public enum ModalityType {
        MODELESS,
        DOCUMENT_MODAL,
        APPLICATION_MODAL,
        TOOLKIT_MODAL
    }

    public static final ModalityType DEFAULT_MODALITY_TYPE = ModalityType.APPLICATION_MODAL;

    private String title = "";
    private boolean modal;
    private ModalityType modalityType = ModalityType.MODELESS;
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

    public Dialog(Window owner) {
        this(owner, "", ModalityType.MODELESS);
    }

    public Dialog(Window owner, String title) {
        this(owner, title, ModalityType.MODELESS);
    }

    public Dialog(Window owner, ModalityType modalityType) {
        this(owner, "", modalityType);
    }

    public Dialog(Window owner, String title, ModalityType modalityType) {
        super(owner);
        this.title = title;
        setModalityType(modalityType);
    }

    public Dialog(Frame owner) {
        this(owner, "", false);
    }

    public Dialog(Frame owner, boolean modal) {
        this(owner, "", modal);
    }

    public Dialog(Frame owner, String title) {
        this(owner, title, false);
    }

    public Dialog(Frame owner, String title, boolean modal) {
        super(owner);
        this.title = title;
        setModal(modal);
    }

    public Dialog(Dialog owner, String title, boolean modal) {
        super(owner);
        this.title = title;
        setModal(modal);
    }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        this.title = title != null ? title : "";
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> stage.setTitle(this.title));
        }
    }

    public boolean isModal() { return modal; }
    public void setModal(boolean modal) {
        this.modal = modal;
        setModalityType(modal ? DEFAULT_MODALITY_TYPE : ModalityType.MODELESS);
    }

    public ModalityType getModalityType() { return modalityType; }
    public void setModalityType(ModalityType type) {
        this.modalityType = type;
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                stage.initModality(switch (type) {
                    case APPLICATION_MODAL, TOOLKIT_MODAL -> Modality.APPLICATION_MODAL;
                    case DOCUMENT_MODAL -> Modality.WINDOW_MODAL;
                    default -> Modality.NONE;
                });
            });
        }
    }

    public boolean isResizable() { return resizable; }
    public void setResizable(boolean resizable) {
        this.resizable = resizable;
        if (stage != null) {
            SwingFxToolkit.runOnFxThread(() -> stage.setResizable(resizable));
        }
    }
}
