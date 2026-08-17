package swingfx.swing;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import swingfx.awt.Component;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.MenuEvent;
import swingfx.swing.event.MenuListener;
import java.util.ArrayList;
import java.util.List;

/**
 * An implementation of a menu -- a popup window containing JMenuItems that is displayed when the user selects an item on the JMenuBar.
 */
public class JMenu extends JMenuItem {

    private final List<JMenuItem> menuItems = new ArrayList<>();
    private final List<MenuListener> menuListeners = new ArrayList<>();

    public JMenu() {
        this("");
    }

    public JMenu(String s) {
        super(s);
    }

    public JMenu(Action a) {
        this();
        setAction(a);
    }

    @Override
    protected MenuItem createFxMenuItem() {
        Menu menu = new Menu();
        menu.setOnShowing(e -> fireMenuSelected());
        menu.setOnHiding(e -> fireMenuDeselected());
        return menu;
    }

    public Menu getFxMenu() {
        return (Menu) getFxMenuItem();
    }

    public JMenuItem add(JMenuItem menuItem) {
        if (menuItem == null) return null;
        menuItems.add(menuItem);
        Menu fxMenu = getFxMenu();
        if (fxMenu != null) {
            SwingFxToolkit.runOnFxThread(() -> fxMenu.getItems().add(menuItem.getFxMenuItem()));
        }
        return menuItem;
    }

    public JMenuItem add(String s) {
        return add(new JMenuItem(s));
    }

    public JMenuItem add(Action a) {
        JMenuItem mi = new JMenuItem(a);
        add(mi);
        return mi;
    }

    public void addSeparator() {
        Menu fxMenu = getFxMenu();
        if (fxMenu != null) {
            SwingFxToolkit.runOnFxThread(() -> fxMenu.getItems().add(new SeparatorMenuItem()));
        }
    }

    public void remove(JMenuItem item) {
        if (item != null && menuItems.remove(item)) {
            Menu fxMenu = getFxMenu();
            if (fxMenu != null) {
                SwingFxToolkit.runOnFxThread(() -> fxMenu.getItems().remove(item.getFxMenuItem()));
            }
        }
    }

    public void remove(int pos) {
        if (pos >= 0 && pos < menuItems.size()) {
            remove(menuItems.get(pos));
        }
    }

    public void removeAll() {
        menuItems.clear();
        Menu fxMenu = getFxMenu();
        if (fxMenu != null) {
            SwingFxToolkit.runOnFxThread(() -> fxMenu.getItems().clear());
        }
    }

    public int getItemCount() {
        return menuItems.size();
    }

    public JMenuItem getItem(int pos) {
        if (pos < 0 || pos >= menuItems.size()) return null;
        return menuItems.get(pos);
    }

    public Component getMenuComponent(int n) {
        return getItem(n);
    }

    public Component[] getMenuComponents() {
        return menuItems.toArray(new Component[0]);
    }

    public void addMenuListener(MenuListener l) {
        if (l != null && !menuListeners.contains(l)) menuListeners.add(l);
    }

    public void removeMenuListener(MenuListener l) {
        menuListeners.remove(l);
    }

    protected void fireMenuSelected() {
        MenuEvent e = new MenuEvent(this);
        for (MenuListener l : new ArrayList<>(menuListeners)) l.menuSelected(e);
    }

    protected void fireMenuDeselected() {
        MenuEvent e = new MenuEvent(this);
        for (MenuListener l : new ArrayList<>(menuListeners)) l.menuDeselected(e);
    }

    protected void fireMenuCanceled() {
        MenuEvent e = new MenuEvent(this);
        for (MenuListener l : new ArrayList<>(menuListeners)) l.menuCanceled(e);
    }
}
