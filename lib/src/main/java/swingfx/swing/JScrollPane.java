package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import swingfx.awt.BorderLayout;
import swingfx.awt.Component;
import swingfx.core.SwingFxToolkit;

/**
 * Provides a scrollable view of a lightweight component.
 */
public class JScrollPane extends JComponent implements ScrollPaneConstants {

    protected int verticalScrollBarPolicy = VERTICAL_SCROLLBAR_AS_NEEDED;
    protected int horizontalScrollBarPolicy = HORIZONTAL_SCROLLBAR_AS_NEEDED;
    protected JViewport viewport;

    public JScrollPane() {
        this(null, VERTICAL_SCROLLBAR_AS_NEEDED, HORIZONTAL_SCROLLBAR_AS_NEEDED);
    }

    public JScrollPane(Component view) {
        this(view, VERTICAL_SCROLLBAR_AS_NEEDED, HORIZONTAL_SCROLLBAR_AS_NEEDED);
    }

    public JScrollPane(int vsbPolicy, int hsbPolicy) {
        this(null, vsbPolicy, hsbPolicy);
    }

    public JScrollPane(Component view, int vsbPolicy, int hsbPolicy) {
        setLayout(new BorderLayout());
        this.viewport = new JViewport();
        setVerticalScrollBarPolicy(vsbPolicy);
        setHorizontalScrollBarPolicy(hsbPolicy);
        if (view != null) {
            setViewportView(view);
        }
    }

    @Override
    protected Node createFxNode() {
        ScrollPane sp = new ScrollPane();
        sp.setFitToWidth(true);
        sp.setFitToHeight(true);
        return sp;
    }

    public JViewport getViewport() {
        return viewport;
    }

    public void setViewport(JViewport viewport) {
        this.viewport = viewport;
    }

    public void setViewportView(Component view) {
        if (viewport != null) {
            viewport.setView(view);
        }
        if (fxNode instanceof ScrollPane sp && view != null) {
            SwingFxToolkit.runOnFxThread(() -> sp.setContent(view.getFxNode()));
        }
    }

    /**
     * Overload that accepts any object for interop with legacy Swing components.
     */
    public void setViewportView(java.awt.Component view) {
        // Legacy AWT component - store reference but can't display natively in JavaFX
    }

    public int getVerticalScrollBarPolicy() {
        return verticalScrollBarPolicy;
    }

    public void setVerticalScrollBarPolicy(int policy) {
        this.verticalScrollBarPolicy = policy;
        if (fxNode instanceof ScrollPane sp) {
            SwingFxToolkit.runOnFxThread(() -> {
                sp.setVbarPolicy(switch (policy) {
                    case VERTICAL_SCROLLBAR_ALWAYS -> ScrollPane.ScrollBarPolicy.ALWAYS;
                    case VERTICAL_SCROLLBAR_NEVER -> ScrollPane.ScrollBarPolicy.NEVER;
                    default -> ScrollPane.ScrollBarPolicy.AS_NEEDED;
                });
            });
        }
    }

    public int getHorizontalScrollBarPolicy() {
        return horizontalScrollBarPolicy;
    }

    public void setHorizontalScrollBarPolicy(int policy) {
        this.horizontalScrollBarPolicy = policy;
        if (fxNode instanceof ScrollPane sp) {
            SwingFxToolkit.runOnFxThread(() -> {
                sp.setHbarPolicy(switch (policy) {
                    case HORIZONTAL_SCROLLBAR_ALWAYS -> ScrollPane.ScrollBarPolicy.ALWAYS;
                    case HORIZONTAL_SCROLLBAR_NEVER -> ScrollPane.ScrollBarPolicy.NEVER;
                    default -> ScrollPane.ScrollBarPolicy.AS_NEEDED;
                });
            });
        }
    }

    @Override
    public boolean isValidateRoot() {
        return true;
    }

    protected JScrollBar verticalScrollBar = new JScrollBar(JScrollBar.VERTICAL);
    protected JScrollBar horizontalScrollBar = new JScrollBar(JScrollBar.HORIZONTAL);

    public JScrollBar getVerticalScrollBar() {
        return verticalScrollBar;
    }

    public void setVerticalScrollBar(JScrollBar bar) {
        this.verticalScrollBar = (bar != null) ? bar : new JScrollBar(JScrollBar.VERTICAL);
    }

    public JScrollBar getHorizontalScrollBar() {
        return horizontalScrollBar;
    }

    public void setHorizontalScrollBar(JScrollBar bar) {
        this.horizontalScrollBar = (bar != null) ? bar : new JScrollBar(JScrollBar.HORIZONTAL);
    }

    public JScrollBar createVerticalScrollBar() {
        return new JScrollBar(JScrollBar.VERTICAL);
    }

    public JScrollBar createHorizontalScrollBar() {
        return new JScrollBar(JScrollBar.HORIZONTAL);
    }

    @Override
    public String getUIClassID() {
        return "ScrollPaneUI";
    }

    public void setViewportBorder(swingfx.swing.border.Border border) {
        if (viewport != null) {
            viewport.setBorder(border);
        }
    }
}
