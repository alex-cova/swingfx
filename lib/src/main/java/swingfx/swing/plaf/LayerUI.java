package swingfx.swing.plaf;

import swingfx.awt.AWTEvent;
import swingfx.awt.Component;
import swingfx.awt.Graphics;
import swingfx.swing.JComponent;
import java.beans.PropertyChangeEvent;
import java.io.Serializable;

/**
 * The base class for all JLayer's UI delegate implementations.
 */
public class LayerUI<V extends Component> extends ComponentUI implements Serializable {

    public LayerUI() {}

    public void eventDispatched(AWTEvent e, JComponent l) {}

    public void applyPropertyChange(PropertyChangeEvent e, JComponent l) {}
}
