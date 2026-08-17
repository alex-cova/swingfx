package swingfx.swing;

import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import swingfx.swing.Icon;
import swingfx.core.SwingFxToolkit;

/**
 * An implementation of a radio button menu item.
 */
public class JRadioButtonMenuItem extends JMenuItem {

    public JRadioButtonMenuItem() {
        this(null, (Icon) null, false);
    }

    public JRadioButtonMenuItem(Icon icon) {
        this(null, icon, false);
    }

    public JRadioButtonMenuItem(String text) {
        this(text, (Icon) null, false);
    }

    public JRadioButtonMenuItem(Action a) {
        this();
        setAction(a);
    }

    public JRadioButtonMenuItem(String text, Icon icon) {
        this(text, icon, false);
    }

    public JRadioButtonMenuItem(String text, boolean b) {
        this(text, (Icon) null, b);
    }

    public JRadioButtonMenuItem(String text, Icon icon, boolean selected) {
        super(text, icon);
        setSelected(selected);
    }

    @Override
    protected MenuItem createFxMenuItem() {
        RadioMenuItem rmi = new RadioMenuItem();
        rmi.selectedProperty().addListener((obs, oldV, newV) -> {
            if (model != null && model.isSelected() != newV) {
                model.setSelected(newV);
            }
        });
        rmi.setOnAction(e -> doClick());
        return rmi;
    }

    @Override
    public void setSelected(boolean b) {
        super.setSelected(b);
        if (fxMenuItem instanceof RadioMenuItem rmi) {
            SwingFxToolkit.runOnFxThread(() -> rmi.setSelected(b));
        }
    }
}
