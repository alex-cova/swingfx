package swingfx.swing;

import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.MenuItem;
import swingfx.swing.Icon;
import swingfx.core.SwingFxToolkit;

/**
 * A menu item that can be selected or deselected.
 */
public class JCheckBoxMenuItem extends JMenuItem {

    public JCheckBoxMenuItem() {
        this(null, (Icon) null, false);
    }

    public JCheckBoxMenuItem(Icon icon) {
        this(null, icon, false);
    }

    public JCheckBoxMenuItem(String text) {
        this(text, (Icon) null, false);
    }

    public JCheckBoxMenuItem(Action a) {
        this();
        setAction(a);
    }

    public JCheckBoxMenuItem(String text, Icon icon) {
        this(text, icon, false);
    }

    public JCheckBoxMenuItem(String text, boolean b) {
        this(text, (Icon) null, b);
    }

    public JCheckBoxMenuItem(String text, Icon icon, boolean b) {
        super(text, icon);
        setSelected(b);
    }

    @Override
    protected MenuItem createFxMenuItem() {
        CheckMenuItem cmi = new CheckMenuItem();
        cmi.selectedProperty().addListener((obs, oldV, newV) -> {
            if (model != null && model.isSelected() != newV) {
                model.setSelected(newV);
            }
        });
        cmi.setOnAction(e -> doClick());
        return cmi;
    }

    @Override
    public void setSelected(boolean b) {
        super.setSelected(b);
        if (fxMenuItem instanceof CheckMenuItem cmi) {
            SwingFxToolkit.runOnFxThread(() -> cmi.setSelected(b));
        }
    }
}
