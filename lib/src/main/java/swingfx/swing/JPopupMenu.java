package swingfx.swing;

import javafx.scene.control.ContextMenu;
import javafx.scene.control.SeparatorMenuItem;
import swingfx.awt.Component;
import swingfx.awt.Point;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.PopupMenuEvent;
import swingfx.swing.event.PopupMenuListener;
import java.util.ArrayList;
import java.util.List;

/**
 * An implementation of a popup menu -- a small window that pops up and displays a series of choices.
 */
public class JPopupMenu extends JComponent {

    private final ContextMenu contextMenu = new ContextMenu();
    private final List<JMenuItem> menuItems = new ArrayList<>();
    private final List<PopupMenuListener> popupMenuListeners = new ArrayList<>();
    private Component invoker;

    public JPopupMenu() {
        contextMenu.setOnShowing(e -> firePopupMenuWillBecomeVisible());
        contextMenu.setOnHidden(e -> firePopupMenuWillBecomeInvisible());
    }

    public JPopupMenu(String label) {
        this();
    }

    public ContextMenu getFxContextMenu() {
        return contextMenu;
    }

    public JMenuItem add(JMenuItem menuItem) {
        if (menuItem == null) return null;
        menuItems.add(menuItem);
        SwingFxToolkit.runOnFxThread(() -> contextMenu.getItems().add(menuItem.getFxMenuItem()));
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
        SwingFxToolkit.runOnFxThread(() -> contextMenu.getItems().add(new SeparatorMenuItem()));
    }

    public void setPopupSize(int width, int height) {
        prefSize = new swingfx.awt.Dimension(width, height);
    }

    public void show(Component invoker, int x, int y) {
        this.invoker = invoker;
        if (invoker != null && invoker.getFxNode() != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                Point screenPt = invoker.getLocationOnScreen();
                contextMenu.show(invoker.getFxNode(), screenPt.x + x, screenPt.y + y);
            });
        }
    }

    @Override
    public void setVisible(boolean b) {
        if (!b) {
            SwingFxToolkit.runOnFxThread(contextMenu::hide);
        }
    }

    @Override
    public boolean isVisible() {
        return contextMenu.isShowing();
    }

    public Component getInvoker() { return invoker; }
    public void setInvoker(Component invoker) { this.invoker = invoker; }

    public void setLightWeightPopupEnabled(boolean enabled) {}

    public void addPopupMenuListener(PopupMenuListener l) {
        if (l != null && !popupMenuListeners.contains(l)) popupMenuListeners.add(l);
    }

    public void removePopupMenuListener(PopupMenuListener l) {
        popupMenuListeners.remove(l);
    }

    protected void firePopupMenuWillBecomeVisible() {
        PopupMenuEvent e = new PopupMenuEvent(this);
        for (PopupMenuListener l : new ArrayList<>(popupMenuListeners)) l.popupMenuWillBecomeVisible(e);
    }

    protected void firePopupMenuWillBecomeInvisible() {
        PopupMenuEvent e = new PopupMenuEvent(this);
        for (PopupMenuListener l : new ArrayList<>(popupMenuListeners)) l.popupMenuWillBecomeInvisible(e);
    }

    protected void firePopupMenuCanceled() {
        PopupMenuEvent e = new PopupMenuEvent(this);
        for (PopupMenuListener l : new ArrayList<>(popupMenuListeners)) l.popupMenuCanceled(e);
    }

    /**
     * A separator for popup menus.
     */
    public static class Separator extends JComponent {
        public Separator() {}
    }
}
