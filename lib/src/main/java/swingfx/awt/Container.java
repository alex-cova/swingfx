package swingfx.awt;

import javafx.scene.Node;
import javafx.scene.layout.Pane;
import swingfx.awt.event.ContainerEvent;
import swingfx.awt.event.ContainerListener;
import swingfx.core.SwingContainerPane;
import swingfx.core.SwingFxToolkit;
import java.util.ArrayList;
import java.util.List;

/**
 * A generic Abstract Window Toolkit (AWT) container object is a component that can contain other AWT components.
 */
public class Container extends Component {

    protected final List<Component> componentList = new ArrayList<>();
    protected LayoutManager layoutMgr;
    protected final List<ContainerListener> containerListeners = new ArrayList<>();

    public Container() {
        this.layoutMgr = new FlowLayout();
    }

    @Override
    protected Node createFxNode() {
        return new SwingContainerPane(this);
    }

    public Component add(Component comp) {
        addImpl(comp, null, -1);
        return comp;
    }

    public Component add(String name, Component comp) {
        addImpl(comp, name, -1);
        return comp;
    }

    public Component add(Component comp, int index) {
        addImpl(comp, null, index);
        return comp;
    }

    public void add(Component comp, Object constraints) {
        addImpl(comp, constraints, -1);
    }

    public void add(Component comp, Object constraints, int index) {
        addImpl(comp, constraints, index);
    }

    protected void addImpl(Component comp, Object constraints, int index) {
        if (comp == null) return;
        if (comp.parent != null) {
            comp.parent.remove(comp);
        }
        comp.setParent(this);

        if (index < 0 || index > componentList.size()) {
            componentList.add(comp);
        } else {
            componentList.add(index, comp);
        }

        if (layoutMgr instanceof LayoutManager2 lm2) {
            lm2.addLayoutComponent(comp, constraints);
        } else if (layoutMgr != null) {
            String name = (constraints instanceof String s) ? s : null;
            layoutMgr.addLayoutComponent(name, comp);
        }

        Node childNode = comp.getFxNode();
        if (childNode != null && fxNode instanceof Pane pane) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (!pane.getChildren().contains(childNode)) {
                    if (index < 0 || index >= pane.getChildren().size()) {
                        pane.getChildren().add(childNode);
                    } else {
                        pane.getChildren().add(index, childNode);
                    }
                }
            });
        }

        if (!containerListeners.isEmpty()) {
            ContainerEvent ce = new ContainerEvent(this, ContainerEvent.COMPONENT_ADDED, comp);
            for (ContainerListener l : new ArrayList<>(containerListeners)) l.componentAdded(ce);
        }

        invalidate();
        if (visible) {
            revalidate();
        }
    }

    public void remove(int index) {
        if (index >= 0 && index < componentList.size()) {
            Component comp = componentList.remove(index);
            removeComponentInternal(comp);
        }
    }

    public void remove(Component comp) {
        if (comp != null && componentList.remove(comp)) {
            removeComponentInternal(comp);
        }
    }

    private void removeComponentInternal(Component comp) {
        if (layoutMgr != null) {
            layoutMgr.removeLayoutComponent(comp);
        }
        comp.setParent(null);
        Node childNode = comp.getFxNode();
        if (childNode != null && fxNode instanceof Pane pane) {
            SwingFxToolkit.runOnFxThread(() -> pane.getChildren().remove(childNode));
        }
        if (!containerListeners.isEmpty()) {
            ContainerEvent ce = new ContainerEvent(this, ContainerEvent.COMPONENT_REMOVED, comp);
            for (ContainerListener l : new ArrayList<>(containerListeners)) l.componentRemoved(ce);
        }
        invalidate();
        if (visible) {
            revalidate();
        }
    }

    public void removeAll() {
        while (!componentList.isEmpty()) {
            remove(componentList.size() - 1);
        }
    }

    public LayoutManager getLayout() {
        return layoutMgr;
    }

    public void setLayout(LayoutManager mgr) {
        applyLayout(mgr);
    }

    private void applyLayout(LayoutManager mgr) {
        this.layoutMgr = mgr;
        invalidate();
        if (visible) {
            revalidate();
        }
    }

    public void setComponentZOrder(Component comp, int index) {
        if (comp == null || !componentList.contains(comp)) {
            return;
        }
        componentList.remove(comp);
        if (index < 0 || index > componentList.size()) {
            componentList.add(comp);
        } else {
            componentList.add(index, comp);
        }
    }

    public void add(PopupMenu popup) {
        // Popup menus are attached to components without becoming child components.
    }

    public Component getComponentAt(int x, int y) {
        return findComponentAt(x, y);
    }

    public Component getComponentAt(Point p) {
        return p == null ? null : getComponentAt(p.x, p.y);
    }

    private boolean focusCycleRoot;

    public boolean isFocusCycleRoot() {
        return focusCycleRoot;
    }

    public void setFocusCycleRoot(boolean focusCycleRoot) {
        this.focusCycleRoot = focusCycleRoot;
    }

    private static class JavaAwtLayoutManagerAdapter implements LayoutManager {
        private final java.awt.LayoutManager delegate;

        public JavaAwtLayoutManagerAdapter(java.awt.LayoutManager delegate) {
            this.delegate = delegate;
        }

        @Override
        public void addLayoutComponent(String name, Component comp) {}

        @Override
        public void removeLayoutComponent(Component comp) {}

        @Override
        public Dimension preferredLayoutSize(Container parent) {
            return parent != null ? parent.getSize() : new Dimension(100, 100);
        }

        @Override
        public Dimension minimumLayoutSize(Container parent) {
            return parent != null ? parent.getSize() : new Dimension(10, 10);
        }

        @Override
        public void layoutContainer(Container parent) {}
    }

    public void doLayout() {
        layout();
    }

    public void layout() {
        if (layoutMgr != null) {
            layoutMgr.layoutContainer(this);
        }
    }

    @Override
    public void validate() {
        super.validate();
        doLayout();
        for (Component c : componentList) {
            c.validate();
        }
    }

    @Override
    public void revalidate() {
        invalidate();
        if (fxNode instanceof Pane pane) {
            SwingFxToolkit.runOnFxThread(() -> pane.requestLayout());
        }
        if (parent != null) {
            parent.revalidate();
        }
    }

    public int getComponentCount() {
        return componentList.size();
    }

    public Component getComponent(int n) {
        return componentList.get(n);
    }

    public Component[] getComponents() {
        return componentList.toArray(new Component[0]);
    }

    public Insets getInsets() {
        return insets();
    }

    public Insets insets() {
        return new Insets(0, 0, 0, 0);
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        if (layoutMgr != null) {
            return layoutMgr.preferredLayoutSize(this);
        }
        return super.getPreferredSize();
    }

    @Override
    public Dimension getMinimumSize() {
        if (minSize != null) return new Dimension(minSize);
        if (layoutMgr != null) {
            return layoutMgr.minimumLayoutSize(this);
        }
        return super.getMinimumSize();
    }

    public Component findComponentAt(int x, int y) {
        for (int i = componentList.size() - 1; i >= 0; i--) {
            Component comp = componentList.get(i);
            if (comp.isVisible() && comp.getBounds().contains(x, y)) {
                if (comp instanceof Container cont) {
                    Component child = cont.findComponentAt(x - comp.getX(), y - comp.getY());
                    if (child != null) return child;
                }
                return comp;
            }
        }
        return this;
    }

    @Override
    public void paint(Graphics g) {
        paintComponents(g);
    }

    public void paintComponents(Graphics g) {
        for (Component c : componentList) {
            if (c.isVisible()) {
                Graphics cg = g.create(c.getX(), c.getY(), c.getWidth(), c.getHeight());
                if (cg != null) {
                    c.paint(cg);
                    cg.dispose();
                }
            }
        }
    }

    public int getComponentZOrder(Component comp) {
        if (comp == null) return -1;
        return componentList.indexOf(comp);
    }

    protected FocusTraversalPolicy focusTraversalPolicy;

    public void setFocusTraversalPolicy(FocusTraversalPolicy policy) {
        this.focusTraversalPolicy = policy;
    }

    public FocusTraversalPolicy getFocusTraversalPolicy() {
        return focusTraversalPolicy;
    }

    public synchronized void addContainerListener(ContainerListener l) { if (l != null) containerListeners.add(l); }
    public synchronized void removeContainerListener(ContainerListener l) { containerListeners.remove(l); }
}
