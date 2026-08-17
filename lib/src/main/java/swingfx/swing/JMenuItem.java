package swingfx.swing;

import javafx.scene.control.MenuItem;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import swingfx.awt.Component;
import swingfx.swing.Icon;
import swingfx.swing.ImageIcon;
import swingfx.awt.event.KeyEvent;
import swingfx.awt.event.MouseEvent;
import swingfx.core.SwingFxToolkit;

/**
 * An implementation of an item in a menu.
 */
public class JMenuItem extends AbstractButton implements MenuElement {

    protected MenuItem fxMenuItem;
    protected KeyStroke accelerator;

    public JMenuItem() {
        this(null, (Icon) null);
    }

    public JMenuItem(Icon icon) {
        this(null, icon);
    }

    public JMenuItem(String text) {
        this(text, (Icon) null);
    }

    public JMenuItem(Action a) {
        this();
        setAction(a);
    }

    public JMenuItem(String text, Icon icon) {
        initMenuItem();
        if (text != null) setText(text);
        if (icon != null) setIcon(icon);
    }

    public JMenuItem(String text, int mnemonic) {
        this(text, (Icon) null);
        setMnemonic(mnemonic);
    }

    protected void initMenuItem() {
        if (fxMenuItem == null) {
            fxMenuItem = createFxMenuItem();
        }
    }

    protected MenuItem createFxMenuItem() {
        MenuItem mi = new MenuItem();
        mi.setOnAction(e -> doClick());
        return mi;
    }

    public MenuItem getFxMenuItem() {
        if (fxMenuItem == null) {
            initMenuItem();
        }
        return fxMenuItem;
    }

    @Override
    public void setText(String text) {
        super.setText(text);
        if (fxMenuItem != null) {
            SwingFxToolkit.runOnFxThread(() -> fxMenuItem.setText(this.text));
        }
    }

    @Override
    public void setIcon(Icon defaultIcon) {
        super.setIcon(defaultIcon);
        if (fxMenuItem != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (defaultIcon instanceof ImageIcon ii && ii.getImage() != null && ii.getImage().getFxImage() != null) {
                    fxMenuItem.setGraphic(new ImageView(ii.getImage().getFxImage()));
                } else {
                    fxMenuItem.setGraphic(null);
                }
            });
        }
    }

    @Override
    public void setEnabled(boolean b) {
        super.setEnabled(b);
        if (fxMenuItem != null) {
            SwingFxToolkit.runOnFxThread(() -> fxMenuItem.setDisable(!b));
        }
    }

    public KeyStroke getAccelerator() {
        return accelerator;
    }

    public void setAccelerator(KeyStroke keyStroke) {
        this.accelerator = keyStroke;
        if (fxMenuItem != null && keyStroke != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                try {
                    KeyCombination kc = KeyCombination.keyCombination(keyStroke.toString());
                    fxMenuItem.setAccelerator(kc);
                } catch (Exception ignored) {}
            });
        }
    }

    @Override
    public void processMouseEvent(MouseEvent event, MenuElement[] path, Object manager) {}

    @Override
    public void processKeyEvent(KeyEvent event, MenuElement[] path, Object manager) {}

    @Override
    public void menuSelectionChanged(boolean isIncluded) {}

    @Override
    public MenuElement[] getSubElements() { return new MenuElement[0]; }

    @Override
    public Component getComponent() { return this; }
}
