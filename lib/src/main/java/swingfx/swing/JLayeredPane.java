package swingfx.swing;

import swingfx.awt.Component;
import java.util.HashMap;
import java.util.Map;

/**
 * JLayeredPane adds depth to a JFC/Swing container, allowing components to overlap each other when needed.
 */
public class JLayeredPane extends JComponent {
    public static final Integer DEFAULT_LAYER = 0;
    public static final Integer PALETTE_LAYER = 100;
    public static final Integer MODAL_LAYER = 200;
    public static final Integer POPUP_LAYER = 300;
    public static final Integer DRAG_LAYER = 400;
    public static final Integer FRAME_CONTENT_LAYER = -30000;

    public static final String LAYER_PROPERTY = "layeredContainerLayer";

    private final Map<Component, Integer> componentToLayer = new HashMap<>();

    public JLayeredPane() {
        setLayout((swingfx.awt.LayoutManager) null);
    }

    public void setLayer(Component c, int layer) {
        setLayer(c, layer, -1);
    }

    public void setLayer(Component c, int layer, int position) {
        componentToLayer.put(c, layer);
        if (c.getFxNode() != null) {
            c.getFxNode().setViewOrder(-layer);
        }
    }

    public int getLayer(Component c) {
        return componentToLayer.getOrDefault(c, DEFAULT_LAYER);
    }

    public static void putLayer(JComponent c, int layer) {
        c.putClientProperty(LAYER_PROPERTY, layer);
    }

    public static int getLayer(JComponent c) {
        Integer i = (Integer) c.getClientProperty(LAYER_PROPERTY);
        return i != null ? i : DEFAULT_LAYER;
    }

    public void moveToFront(Component c) {
        if (c.getFxNode() != null) {
            c.getFxNode().toFront();
        }
    }

    public void moveToBack(Component c) {
        if (c.getFxNode() != null) {
            c.getFxNode().toBack();
        }
    }

    public int highestLayer() {
        int max = 0;
        for (int l : componentToLayer.values()) {
            if (l > max) max = l;
        }
        return max;
    }

    public int lowestLayer() {
        int min = 0;
        for (int l : componentToLayer.values()) {
            if (l < min) min = l;
        }
        return min;
    }
}
