package swingfx.swing;

import javafx.application.Platform;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Dialog;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.core.SwingFxToolkit;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/**
 * JColorChooser provides a pane of controls designed to allow a user to manipulate and select a color.
 */
public class JColorChooser extends JComponent {

    private Color color = Color.WHITE;

    public JColorChooser() {
        this(Color.WHITE);
    }

    public JColorChooser(Color initialColor) {
        this.color = initialColor != null ? initialColor : Color.WHITE;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public static Color showDialog(Component component, String title, Color initialColor) {
        SwingFxToolkit.init();
        AtomicReference<Color> result = new AtomicReference<>(initialColor);

        runSync(() -> {
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setTitle(title != null ? title : "Choose Color");

            if (component != null) {
                swingfx.awt.Window win = SwingUtilities.getWindowAncestor(component);
                if (win != null && win.getStage() != null) {
                    dialog.initOwner(win.getStage());
                    dialog.initModality(Modality.WINDOW_MODAL);
                }
            }

            ColorPicker picker = new ColorPicker(initialColor != null ? initialColor.toFxColor() : javafx.scene.paint.Color.WHITE);
            VBox box = new VBox(10, picker);
            box.setStyle("-fx-padding: 20px;");
            dialog.getDialogPane().setContent(box);

            ButtonType okButton = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
            dialog.getDialogPane().getButtonTypes().addAll(okButton, cancelButton);

            Optional<ButtonType> opt = dialog.showAndWait();
            if (opt.isPresent() && opt.get() == okButton) {
                result.set(Color.fromFxColor(picker.getValue()));
            }
        });

        return result.get();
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
}
