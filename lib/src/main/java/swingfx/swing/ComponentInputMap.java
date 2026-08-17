package swingfx.swing;

/**
 * A ComponentInputMap is an InputMap associated with a particular JComponent.
 */
public class ComponentInputMap extends InputMap {
    private final JComponent component;

    public ComponentInputMap(JComponent component) {
        this.component = component;
    }

    public JComponent getComponent() {
        return component;
    }
}
