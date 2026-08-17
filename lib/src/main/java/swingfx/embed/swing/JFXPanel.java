package swingfx.embed.swing;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.JComponent;

/**
 * JFXPanel is a component to embed JavaFX content into SwingFX applications.
 */
public class JFXPanel extends JComponent {

    private Scene scene;
    private final StackPane container = new StackPane();

    public JFXPanel() {
        super();
    }

    @Override
    protected Node createFxNode() {
        return container;
    }

    public Scene getScene() {
        return scene;
    }

    public void setScene(Scene newScene) {
        this.scene = newScene;
        SwingFxToolkit.runOnFxThread(() -> {
            if (newScene != null && newScene.getRoot() != null) {
                container.getChildren().setAll(newScene.getRoot());
            } else {
                container.getChildren().clear();
            }
        });
    }
}
