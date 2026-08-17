package swingfx.awt;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A CardLayout object is a layout manager for a container. It treats each component in the container as a card.
 */
public class CardLayout implements LayoutManager2, Serializable {
    private int hgap;
    private int vgap;
    private final List<Component> vector = new ArrayList<>();
    private final Map<String, Component> tab = new HashMap<>();
    private int currentCard = 0;

    public CardLayout() {
        this(0, 0);
    }

    public CardLayout(int hgap, int vgap) {
        this.hgap = hgap;
        this.vgap = vgap;
    }

    public int getHgap() { return hgap; }
    public void setHgap(int hgap) { this.hgap = hgap; }
    public int getVgap() { return vgap; }
    public void setVgap(int vgap) { this.vgap = vgap; }

    @Override
    public void addLayoutComponent(Component comp, Object constraints) {
        if (constraints instanceof String s) {
            addLayoutComponent(s, comp);
        } else if (constraints == null) {
            addLayoutComponent("", comp);
        }
    }

    @Override
    public void addLayoutComponent(String name, Component comp) {
        if (!vector.contains(comp)) {
            vector.add(comp);
            if (vector.size() == 1) {
                comp.setVisible(true);
            } else {
                comp.setVisible(false);
            }
        }
        if (name != null) {
            tab.put(name, comp);
        }
    }

    @Override
    public void removeLayoutComponent(Component comp) {
        vector.remove(comp);
        tab.values().removeIf(c -> c == comp);
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        Insets insets = parent.getInsets();
        int w = 0, h = 0;
        for (Component comp : vector) {
            Dimension d = comp.getPreferredSize();
            if (d.width > w) w = d.width;
            if (d.height > h) h = d.height;
        }
        return new Dimension(w + insets.left + insets.right + hgap * 2, h + insets.top + insets.bottom + vgap * 2);
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return preferredLayoutSize(parent);
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override
    public float getLayoutAlignmentX(Container target) { return 0.5f; }

    @Override
    public float getLayoutAlignmentY(Container target) { return 0.5f; }

    @Override
    public void invalidateLayout(Container target) {}

    @Override
    public void layoutContainer(Container parent) {
        Insets insets = parent.getInsets();
        int x = insets.left + hgap;
        int y = insets.top + vgap;
        int w = parent.getWidth() - (insets.left + insets.right + hgap * 2);
        int h = parent.getHeight() - (insets.top + insets.bottom + vgap * 2);

        for (Component comp : vector) {
            comp.setBounds(x, y, w, h);
        }
    }

    public void first(Container parent) {
        if (!vector.isEmpty()) {
            showIndex(parent, 0);
        }
    }

    public void next(Container parent) {
        if (!vector.isEmpty()) {
            showIndex(parent, (currentCard + 1) % vector.size());
        }
    }

    public void previous(Container parent) {
        if (!vector.isEmpty()) {
            showIndex(parent, (currentCard - 1 + vector.size()) % vector.size());
        }
    }

    public void last(Container parent) {
        if (!vector.isEmpty()) {
            showIndex(parent, vector.size() - 1);
        }
    }

    public void show(Container parent, String name) {
        Component comp = tab.get(name);
        if (comp != null) {
            int idx = vector.indexOf(comp);
            if (idx >= 0) {
                showIndex(parent, idx);
            }
        }
    }

    private void showIndex(Container parent, int index) {
        currentCard = index;
        for (int i = 0; i < vector.size(); i++) {
            vector.get(i).setVisible(i == index);
        }
        parent.revalidate();
    }
}
