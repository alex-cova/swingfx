package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.Dimension;
import swingfx.awt.Point;

/**
 * The "viewport" or "porthole" through which you see the underlying information.
 */
public class JViewport extends JComponent {
    private Component view;

    public JViewport() {
        super();
        setLayout((swingfx.awt.LayoutManager) null);
    }

    public Component getView() {
        return view;
    }

    public void setView(Component view) {
        if (this.view != null) {
            remove(this.view);
        }
        this.view = view;
        if (view != null) {
            add(view);
        }
    }

    public Point getViewPosition() {
        return new Point(0, 0);
    }

    public void setViewPosition(Point p) {}

    public Dimension getViewSize() {
        return view != null ? view.getSize() : new Dimension(0, 0);
    }

    public Dimension getExtentSize() {
        return getSize();
    }
}
