package swingfx.awt;

/**
 * A Canvas component represents a blank rectangular area of the screen onto which
 * the application can draw or from which the application can trap input events.
 */
public class Canvas extends Component {

    public Canvas() {}

    @Override
    public void paint(Graphics g) {
        // Default implementation does nothing
    }

    @Override
    protected javafx.scene.Node createFxNode() {
        javafx.scene.canvas.Canvas canvas = new javafx.scene.canvas.Canvas(100, 100);
        return canvas;
    }
}
