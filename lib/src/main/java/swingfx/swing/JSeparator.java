package swingfx.swing;

import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.Separator;
import swingfx.awt.Dimension;
import swingfx.core.SwingFxToolkit;

/**
 * JSeparator provides a general purpose component for implementing divider lines.
 */
public class JSeparator extends JComponent implements SwingConstants {
    private int orientation = HORIZONTAL;

    public JSeparator() {
        this(HORIZONTAL);
    }

    public JSeparator(int orientation) {
        setOrientation(orientation);
    }

    @Override
    protected Node createFxNode() {
        Separator sep = new Separator();
        sep.setOrientation(orientation == VERTICAL ? Orientation.VERTICAL : Orientation.HORIZONTAL);
        return sep;
    }

    public int getOrientation() {
        return orientation;
    }

    public void setOrientation(int orientation) {
        if (orientation != HORIZONTAL && orientation != VERTICAL) {
            throw new IllegalArgumentException("invalid orientation");
        }
        this.orientation = orientation;
        if (fxNode instanceof Separator sep) {
            SwingFxToolkit.runOnFxThread(() ->
                    sep.setOrientation(orientation == VERTICAL ? Orientation.VERTICAL : Orientation.HORIZONTAL));
        }
        revalidate();
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        return orientation == HORIZONTAL ? new Dimension(0, 2) : new Dimension(2, 0);
    }
}
