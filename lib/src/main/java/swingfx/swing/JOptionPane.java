package swingfx.swing;

import javafx.application.Platform;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import swingfx.awt.Component;
import swingfx.swing.Icon;
import swingfx.core.SwingFxToolkit;
import java.util.Arrays;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/**
 * JOptionPane makes it easy to pop up a standard dialog box that prompts users for a value or informs them of something.
 */
public class JOptionPane extends JComponent {

    public static final Object UNINITIALIZED_VALUE = "uninitialized_value";

    public static final int DEFAULT_OPTION = -1;
    public static final int YES_NO_OPTION = 0;
    public static final int YES_NO_CANCEL_OPTION = 1;
    public static final int OK_CANCEL_OPTION = 2;

    public static final int YES_OPTION = 0;
    public static final int NO_OPTION = 1;
    public static final int CANCEL_OPTION = 2;
    public static final int OK_OPTION = 0;
    public static final int CLOSED_OPTION = -1;

    public static final int ERROR_MESSAGE = 0;
    public static final int INFORMATION_MESSAGE = 1;
    public static final int WARNING_MESSAGE = 2;
    public static final int QUESTION_MESSAGE = 3;
    public static final int PLAIN_MESSAGE = -1;

    public static void showMessageDialog(Component parentComponent, Object message) {
        showMessageDialog(parentComponent, message, "Message", INFORMATION_MESSAGE, null);
    }

    public static void showMessageDialog(Component parentComponent, Object message, String title, int messageType) {
        showMessageDialog(parentComponent, message, title, messageType, null);
    }

    public static void showMessageDialog(Component parentComponent, Object message, String title, int messageType, Icon icon) {
        SwingFxToolkit.init();
        runSync(() -> {
            Alert.AlertType alertType = switch (messageType) {
                case ERROR_MESSAGE -> Alert.AlertType.ERROR;
                case WARNING_MESSAGE -> Alert.AlertType.WARNING;
                case INFORMATION_MESSAGE -> Alert.AlertType.INFORMATION;
                default -> Alert.AlertType.NONE;
            };
            Alert alert = new Alert(alertType);
            alert.setTitle(title != null ? title : "Message");
            alert.setHeaderText(null);
            alert.setContentText(message != null ? message.toString() : "");
            if (alertType == Alert.AlertType.NONE) {
                alert.getButtonTypes().setAll(ButtonType.OK);
            }
            initDialogOwner(alert, parentComponent);
            alert.showAndWait();
        });
    }

    public static int showConfirmDialog(Component parentComponent, Object message) {
        return showConfirmDialog(parentComponent, message, "Select an Option", YES_NO_CANCEL_OPTION);
    }

    public static int showConfirmDialog(Component parentComponent, Object message, String title, int optionType) {
        return showConfirmDialog(parentComponent, message, title, optionType, QUESTION_MESSAGE, null);
    }

    public static int showConfirmDialog(Component parentComponent, Object message, String title, int optionType, int messageType) {
        return showConfirmDialog(parentComponent, message, title, optionType, messageType, null);
    }

    public static int showConfirmDialog(Component parentComponent, Object message, String title, int optionType, int messageType, Icon icon) {
        SwingFxToolkit.init();
        AtomicInteger result = new AtomicInteger(CLOSED_OPTION);
        runSync(() -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle(title != null ? title : "Select an Option");
            alert.setHeaderText(null);
            alert.setContentText(message != null ? message.toString() : "");

            ButtonType btnYes = new ButtonType("Yes");
            ButtonType btnNo = new ButtonType("No");
            ButtonType btnCancel = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
            ButtonType btnOk = new ButtonType("OK");

            switch (optionType) {
                case YES_NO_OPTION -> alert.getButtonTypes().setAll(btnYes, btnNo);
                case YES_NO_CANCEL_OPTION -> alert.getButtonTypes().setAll(btnYes, btnNo, btnCancel);
                case OK_CANCEL_OPTION -> alert.getButtonTypes().setAll(btnOk, btnCancel);
                default -> alert.getButtonTypes().setAll(btnOk);
            }

            initDialogOwner(alert, parentComponent);
            Optional<ButtonType> opt = alert.showAndWait();
            if (opt.isPresent()) {
                ButtonType chosen = opt.get();
                if (chosen == btnYes || chosen == btnOk) result.set(YES_OPTION);
                else if (chosen == btnNo) result.set(NO_OPTION);
                else if (chosen == btnCancel) result.set(CANCEL_OPTION);
            }
        });
        return result.get();
    }

    public static String showInputDialog(Object message) {
        return showInputDialog(null, message);
    }

    public static String showInputDialog(Component parentComponent, Object message) {
        return showInputDialog(parentComponent, message, "Input", QUESTION_MESSAGE);
    }

    public static String showInputDialog(Component parentComponent, Object message, String title, int messageType) {
        return (String) showInputDialog(parentComponent, message, title, messageType, null, null, null);
    }

    public static Object showInputDialog(Component parentComponent, Object message, String title, int messageType,
                                         Icon icon, Object[] selectionValues, Object initialSelectionValue) {
        SwingFxToolkit.init();
        AtomicReference<Object> result = new AtomicReference<>(null);
        runSync(() -> {
            if (selectionValues != null && selectionValues.length > 0) {
                ChoiceDialog<Object> dialog = new ChoiceDialog<>(initialSelectionValue != null ? initialSelectionValue : selectionValues[0], Arrays.asList(selectionValues));
                dialog.setTitle(title != null ? title : "Input");
                dialog.setHeaderText(null);
                dialog.setContentText(message != null ? message.toString() : "");
                initDialogOwner(dialog, parentComponent);
                Optional<Object> res = dialog.showAndWait();
                res.ifPresent(result::set);
            } else {
                TextInputDialog dialog = new TextInputDialog(initialSelectionValue != null ? initialSelectionValue.toString() : "");
                dialog.setTitle(title != null ? title : "Input");
                dialog.setHeaderText(null);
                dialog.setContentText(message != null ? message.toString() : "");
                initDialogOwner(dialog, parentComponent);
                Optional<String> res = dialog.showAndWait();
                res.ifPresent(result::set);
            }
        });
        return result.get();
    }

    public static int showOptionDialog(Component parentComponent, Object message, String title, int optionType,
                                       int messageType, Icon icon, Object[] options, Object initialValue) {
        if (options == null) {
            return showConfirmDialog(parentComponent, message, title, optionType, messageType, icon);
        }
        SwingFxToolkit.init();
        AtomicInteger result = new AtomicInteger(CLOSED_OPTION);
        runSync(() -> {
            Alert alert = new Alert(Alert.AlertType.NONE);
            alert.setTitle(title != null ? title : "Select an Option");
            alert.setHeaderText(null);
            alert.setContentText(message != null ? message.toString() : "");

            ButtonType[] bTypes = new ButtonType[options.length];
            for (int i = 0; i < options.length; i++) {
                bTypes[i] = new ButtonType(options[i].toString());
            }
            alert.getButtonTypes().setAll(bTypes);
            initDialogOwner(alert, parentComponent);
            Optional<ButtonType> opt = alert.showAndWait();
            if (opt.isPresent()) {
                for (int i = 0; i < bTypes.length; i++) {
                    if (opt.get() == bTypes[i]) {
                        result.set(i);
                        break;
                    }
                }
            }
        });
        return result.get();
    }

    private static void initDialogOwner(Dialog<?> dialog, Component parent) {
        if (parent != null) {
            swingfx.awt.Window win = SwingUtilities.getWindowAncestor(parent);
            if (win != null && win.getStage() != null) {
                dialog.initOwner(win.getStage());
                dialog.initModality(Modality.WINDOW_MODAL);
                return;
            }
        }
        dialog.initModality(Modality.APPLICATION_MODAL);
    }

    private static void runSync(Runnable r) {
        if (Platform.isFxApplicationThread()) {
            r.run();
        } else {
            CountDownLatch latch = new CountDownLatch(1);
            Platform.runLater(() -> {
                try {
                    r.run();
                } finally {
                    latch.countDown();
                }
            });
            try {
                latch.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private Object message;
    private Icon icon;
    private int messageType = PLAIN_MESSAGE;
    private int optionType = DEFAULT_OPTION;
    private int maxCharactersPerLineCount = Integer.MAX_VALUE;

    public Object getMessage() { return message; }
    public void setMessage(Object message) { this.message = message; }

    public Icon getIcon() { return icon; }
    public void setIcon(Icon icon) { this.icon = icon; }

    public int getMessageType() { return messageType; }
    public void setMessageType(int messageType) { this.messageType = messageType; }

    public int getOptionType() { return optionType; }
    public void setOptionType(int optionType) { this.optionType = optionType; }

    public int getMaxCharactersPerLineCount() { return maxCharactersPerLineCount; }
    public void setMaxCharactersPerLineCount(int maxCharactersPerLineCount) {
        this.maxCharactersPerLineCount = maxCharactersPerLineCount;
    }

    @Override
    public String getUIClassID() {
        return "OptionPaneUI";
    }
}
