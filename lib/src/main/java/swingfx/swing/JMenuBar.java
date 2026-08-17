package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.MenuBar;
import swingfx.core.SwingFxToolkit;
import java.util.ArrayList;
import java.util.List;

/**
 * An implementation of a menu bar.
 */
public class JMenuBar extends JComponent {

    private final List<JMenu> menus = new ArrayList<>();
    private JMenu helpMenu;

    public JMenuBar() {
        super();
    }

    @Override
    protected Node createFxNode() {
        return new MenuBar();
    }

    public MenuBar getFxMenuBar() {
        return (MenuBar) getFxNode();
    }

    public JMenu add(JMenu c) {
        if (c == null) return null;
        menus.add(c);
        if (fxNode instanceof MenuBar mb) {
            SwingFxToolkit.runOnFxThread(() -> mb.getMenus().add(c.getFxMenu()));
        }
        return c;
    }

    public JMenu getMenu(int index) {
        if (index < 0 || index >= menus.size()) return null;
        return menus.get(index);
    }

    public int getMenuCount() {
        return menus.size();
    }

    public JMenu getHelpMenu() { return helpMenu; }
    public void setHelpMenu(JMenu menu) { this.helpMenu = menu; }
}
