package swingfx.swing;

import javafx.geometry.Side;
import javafx.scene.Node;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.Tooltip;
import javafx.scene.image.ImageView;
import swingfx.awt.Component;
import swingfx.swing.Icon;
import swingfx.swing.ImageIcon;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.event.ChangeEvent;
import swingfx.swing.event.ChangeListener;
import java.util.ArrayList;
import java.util.List;

/**
 * A component that lets the user switch between a group of components by clicking on a tab with a given title and/or icon.
 */
public class JTabbedPane extends JComponent implements SwingConstants {
    public static final int WRAP_TAB_LAYOUT = 0;
    public static final int SCROLL_TAB_LAYOUT = 1;

    protected int tabPlacement = TOP;
    protected int tabLayoutPolicy = WRAP_TAB_LAYOUT;
    protected final List<TabInfo> pages = new ArrayList<>();
    private final List<ChangeListener> changeListeners = new ArrayList<>();

    private static class TabInfo {
        String title;
        Icon icon;
        Component component;
        String tip;
        Tab fxTab;
    }

    public JTabbedPane() {
        this(TOP, WRAP_TAB_LAYOUT);
    }

    public JTabbedPane(int tabPlacement) {
        this(tabPlacement, WRAP_TAB_LAYOUT);
    }

    public JTabbedPane(int tabPlacement, int tabLayoutPolicy) {
        this.tabPlacement = tabPlacement;
        this.tabLayoutPolicy = tabLayoutPolicy;
    }

    @Override
    protected Node createFxNode() {
        TabPane tp = new TabPane();
        tp.setSide(getFxSide(tabPlacement));
        tp.getSelectionModel().selectedIndexProperty().addListener((obs, oldV, newV) -> {
            fireStateChanged();
        });
        return tp;
    }

    private static Side getFxSide(int tabPlacement) {
        return switch (tabPlacement) {
            case BOTTOM -> Side.BOTTOM;
            case LEFT -> Side.LEFT;
            case RIGHT -> Side.RIGHT;
            default -> Side.TOP;
        };
    }

    public int getTabPlacement() { return tabPlacement; }
    public void setTabPlacement(int tabPlacement) {
        this.tabPlacement = tabPlacement;
        if (fxNode instanceof TabPane tp) {
            SwingFxToolkit.runOnFxThread(() -> tp.setSide(getFxSide(tabPlacement)));
        }
    }

    public int getTabLayoutPolicy() { return tabLayoutPolicy; }
    public void setTabLayoutPolicy(int tabLayoutPolicy) { this.tabLayoutPolicy = tabLayoutPolicy; }

    public void addTab(String title, Component component) {
        addTab(title, null, component, null);
    }

    public void addTab(String title, Icon icon, Component component) {
        addTab(title, icon, component, null);
    }

    public void addTab(String title, Icon icon, Component component, String tip) {
        insertTab(title, icon, component, tip, pages.size());
    }

    public void insertTab(String title, Icon icon, Component component, String tip, int index) {
        TabInfo info = new TabInfo();
        info.title = title != null ? title : "";
        info.icon = icon;
        info.component = component;
        info.tip = tip;

        Tab fxTab = new Tab(info.title);
        fxTab.setClosable(false);
        if (tip != null && !tip.isEmpty()) {
            fxTab.setTooltip(new Tooltip(tip));
        }
        if (icon instanceof ImageIcon ii && ii.getImage() != null && ii.getImage().getFxImage() != null) {
            fxTab.setGraphic(new ImageView(ii.getImage().getFxImage()));
        }
        if (component != null) {
            add(component);
            fxTab.setContent(component.getFxNode());
        }
        info.fxTab = fxTab;

        if (index < 0 || index > pages.size()) {
            pages.add(info);
        } else {
            pages.add(index, info);
        }

        if (fxNode instanceof TabPane tp) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (index < 0 || index >= tp.getTabs().size()) {
                    tp.getTabs().add(fxTab);
                } else {
                    tp.getTabs().add(index, fxTab);
                }
            });
        }
    }

    public void removeTabAt(int index) {
        if (index >= 0 && index < pages.size()) {
            TabInfo info = pages.remove(index);
            if (info.component != null) remove(info.component);
            if (fxNode instanceof TabPane tp) {
                SwingFxToolkit.runOnFxThread(() -> tp.getTabs().remove(info.fxTab));
            }
        }
    }

    public int getTabCount() {
        return pages.size();
    }

    public int getSelectedIndex() {
        if (fxNode instanceof TabPane tp) {
            return tp.getSelectionModel().getSelectedIndex();
        }
        return -1;
    }

    public void setSelectedIndex(int index) {
        if (index >= 0 && index < pages.size() && fxNode instanceof TabPane tp) {
            SwingFxToolkit.runOnFxThread(() -> tp.getSelectionModel().select(index));
        }
    }

    public Component getSelectedComponent() {
        int idx = getSelectedIndex();
        return (idx >= 0 && idx < pages.size()) ? pages.get(idx).component : null;
    }

    public void setSelectedComponent(Component c) {
        for (int i = 0; i < pages.size(); i++) {
            if (pages.get(i).component == c) {
                setSelectedIndex(i);
                return;
            }
        }
    }

    public String getTitleAt(int index) {
        return (index >= 0 && index < pages.size()) ? pages.get(index).title : null;
    }

    public void setTitleAt(int index, String title) {
        if (index >= 0 && index < pages.size()) {
            TabInfo info = pages.get(index);
            info.title = title;
            if (info.fxTab != null) {
                SwingFxToolkit.runOnFxThread(() -> info.fxTab.setText(title));
            }
        }
    }

    public Icon getIconAt(int index) {
        return (index >= 0 && index < pages.size()) ? pages.get(index).icon : null;
    }

    public void setIconAt(int index, Icon icon) {
        if (index >= 0 && index < pages.size()) {
            TabInfo info = pages.get(index);
            info.icon = icon;
            if (info.fxTab != null) {
                SwingFxToolkit.runOnFxThread(() -> {
                    if (icon instanceof ImageIcon ii && ii.getImage() != null && ii.getImage().getFxImage() != null) {
                        info.fxTab.setGraphic(new ImageView(ii.getImage().getFxImage()));
                    } else {
                        info.fxTab.setGraphic(null);
                    }
                });
            }
        }
    }

    public String getToolTipTextAt(int index) {
        return (index >= 0 && index < pages.size()) ? pages.get(index).tip : null;
    }

    public void setToolTipTextAt(int index, String toolTipText) {
        if (index >= 0 && index < pages.size()) {
            TabInfo info = pages.get(index);
            info.tip = toolTipText;
            if (info.fxTab != null) {
                SwingFxToolkit.runOnFxThread(() ->
                        info.fxTab.setTooltip(toolTipText != null ? new Tooltip(toolTipText) : null));
            }
        }
    }

    public void addChangeListener(ChangeListener l) {
        if (l != null && !changeListeners.contains(l)) changeListeners.add(l);
    }

    public void removeChangeListener(ChangeListener l) {
        changeListeners.remove(l);
    }

    protected void fireStateChanged() {
        ChangeEvent e = new ChangeEvent(this);
        for (ChangeListener l : new ArrayList<>(changeListeners)) {
            l.stateChanged(e);
        }
    }
}
