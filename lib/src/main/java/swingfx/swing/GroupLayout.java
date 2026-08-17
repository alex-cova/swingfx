package swingfx.swing;

import swingfx.awt.Component;
import swingfx.awt.Container;
import swingfx.awt.Dimension;
import swingfx.awt.LayoutManager2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * GroupLayout is a LayoutManager that hierarchically groups components in order to position them in a Container.
 */
public class GroupLayout implements LayoutManager2 {

    public static final int DEFAULT_SIZE = -1;
    public static final int PREFERRED_SIZE = -2;

    public enum Alignment {
        LEADING,
        TRAILING,
        CENTER,
        BASELINE
    }

    private final Container host;
    private Group horizontalGroup;
    private Group verticalGroup;
    private boolean autoCreateGaps = false;
    private boolean autoCreateContainerGaps = false;
    private boolean honorsVisibility = true;
    private final Map<Component, Boolean> componentHonorsVisibility = new HashMap<>();

    public GroupLayout(Container host) {
        if (host == null) {
            throw new IllegalArgumentException("Container must be non-null");
        }
        this.host = host;
    }

    public void setHonorsVisibility(boolean honorsVisibility) {
        this.honorsVisibility = honorsVisibility;
    }

    public boolean getHonorsVisibility() {
        return honorsVisibility;
    }

    public void setHonorsVisibility(Component component, Boolean honorsVisibility) {
        if (honorsVisibility == null) {
            componentHonorsVisibility.remove(component);
        } else {
            componentHonorsVisibility.put(component, honorsVisibility);
        }
    }

    public void setAutoCreateGaps(boolean autoCreateGaps) {
        this.autoCreateGaps = autoCreateGaps;
    }

    public boolean getAutoCreateGaps() {
        return autoCreateGaps;
    }

    public void setAutoCreateContainerGaps(boolean autoCreateContainerGaps) {
        this.autoCreateContainerGaps = autoCreateContainerGaps;
    }

    public boolean getAutoCreateContainerGaps() {
        return autoCreateContainerGaps;
    }

    public void setHorizontalGroup(Group group) {
        this.horizontalGroup = group;
    }

    public Group getHorizontalGroup() {
        return horizontalGroup;
    }

    public void setVerticalGroup(Group group) {
        this.verticalGroup = group;
    }

    public Group getVerticalGroup() {
        return verticalGroup;
    }

    public SequentialGroup createSequentialGroup() {
        return new SequentialGroup();
    }

    public ParallelGroup createParallelGroup() {
        return createParallelGroup(Alignment.LEADING, true);
    }

    public ParallelGroup createParallelGroup(Alignment alignment) {
        return createParallelGroup(alignment, true);
    }

    public ParallelGroup createParallelGroup(Alignment alignment, boolean resizable) {
        return (alignment == Alignment.BASELINE)
                ? new BaselineGroup(resizable, false)
                : new ParallelGroup(alignment, resizable);
    }

    public ParallelGroup createBaselineGroup(boolean resizable, boolean anchorBaselineToTop) {
        return new BaselineGroup(resizable, anchorBaselineToTop);
    }

    public void linkSize(Component... components) {}
    public void linkSize(int axis, Component... components) {}
    public void replace(Component existingComponent, Component newComponent) {}

    @Override public void addLayoutComponent(String name, Component comp) {}
    @Override public void removeLayoutComponent(Component comp) {}
    @Override public void addLayoutComponent(Component comp, Object constraints) {}

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        return parent != null ? parent.getSize() : new Dimension(300, 200);
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return parent != null ? parent.getSize() : new Dimension(100, 100);
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override public float getLayoutAlignmentX(Container target) { return 0.5f; }
    @Override public float getLayoutAlignmentY(Container target) { return 0.5f; }
    @Override public void invalidateLayout(Container target) {}
    @Override public void layoutContainer(Container parent) {}

    // Inner group classes
    public abstract class Group {
        protected final List<Spring> springs = new ArrayList<>();

        Group() {}

        public Group addGroup(Group group) {
            springs.add(new GroupSpring(group));
            return this;
        }

        public Group addComponent(Component component) {
            return addComponent(component, DEFAULT_SIZE, DEFAULT_SIZE, DEFAULT_SIZE);
        }

        public Group addComponent(Component component, int min, int pref, int max) {
            springs.add(new ComponentSpring(component, min, pref, max));
            return this;
        }

        public Group addGap(int size) {
            return addGap(size, size, size);
        }

        public Group addGap(int min, int pref, int max) {
            springs.add(new GapSpring(min, pref, max));
            return this;
        }
    }

    public class SequentialGroup extends Group {
        SequentialGroup() {}

        @Override
        public SequentialGroup addGroup(Group group) {
            super.addGroup(group);
            return this;
        }

        public SequentialGroup addGroup(boolean useAsBaseline, Group group) {
            super.addGroup(group);
            return this;
        }

        @Override
        public SequentialGroup addComponent(Component component) {
            super.addComponent(component);
            return this;
        }

        public SequentialGroup addComponent(boolean useAsBaseline, Component component) {
            super.addComponent(component);
            return this;
        }

        @Override
        public SequentialGroup addComponent(Component component, int min, int pref, int max) {
            super.addComponent(component, min, pref, max);
            return this;
        }

        public SequentialGroup addComponent(boolean useAsBaseline, Component component, int min, int pref, int max) {
            super.addComponent(component, min, pref, max);
            return this;
        }

        @Override
        public SequentialGroup addGap(int size) {
            super.addGap(size);
            return this;
        }

        @Override
        public SequentialGroup addGap(int min, int pref, int max) {
            super.addGap(min, pref, max);
            return this;
        }

        public SequentialGroup addPreferredGap(JComponent comp1, JComponent comp2, LayoutStyle.ComponentPlacement type) {
            return addPreferredGap(comp1, comp2, type, DEFAULT_SIZE, DEFAULT_SIZE);
        }

        public SequentialGroup addPreferredGap(JComponent comp1, JComponent comp2, LayoutStyle.ComponentPlacement type, int pref, int max) {
            springs.add(new GapSpring(pref > 0 ? pref : 6, pref > 0 ? pref : 6, max > 0 ? max : 6));
            return this;
        }

        public SequentialGroup addPreferredGap(LayoutStyle.ComponentPlacement type) {
            return addPreferredGap(type, DEFAULT_SIZE, DEFAULT_SIZE);
        }

        public SequentialGroup addPreferredGap(LayoutStyle.ComponentPlacement type, int pref, int max) {
            springs.add(new GapSpring(pref > 0 ? pref : 6, pref > 0 ? pref : 6, max > 0 ? max : 6));
            return this;
        }

        public SequentialGroup addContainerGap() {
            return addContainerGap(DEFAULT_SIZE, DEFAULT_SIZE);
        }

        public SequentialGroup addContainerGap(int pref, int max) {
            springs.add(new GapSpring(pref > 0 ? pref : 12, pref > 0 ? pref : 12, max > 0 ? max : 12));
            return this;
        }
    }

    public class ParallelGroup extends Group {
        protected final Alignment childAlignment;
        protected final boolean resizable;

        ParallelGroup(Alignment childAlignment, boolean resizable) {
            this.childAlignment = childAlignment;
            this.resizable = resizable;
        }

        @Override
        public ParallelGroup addGroup(Group group) {
            super.addGroup(group);
            return this;
        }

        public ParallelGroup addGroup(Alignment alignment, Group group) {
            super.addGroup(group);
            return this;
        }

        @Override
        public ParallelGroup addComponent(Component component) {
            super.addComponent(component);
            return this;
        }

        public ParallelGroup addComponent(Component component, Alignment alignment) {
            super.addComponent(component);
            return this;
        }

        @Override
        public ParallelGroup addComponent(Component component, int min, int pref, int max) {
            super.addComponent(component, min, pref, max);
            return this;
        }

        public ParallelGroup addComponent(Component component, Alignment alignment, int min, int pref, int max) {
            super.addComponent(component, min, pref, max);
            return this;
        }

        @Override
        public ParallelGroup addGap(int size) {
            super.addGap(size);
            return this;
        }

        @Override
        public ParallelGroup addGap(int min, int pref, int max) {
            super.addGap(min, pref, max);
            return this;
        }
    }

    private class BaselineGroup extends ParallelGroup {
        BaselineGroup(boolean resizable, boolean anchorBaselineToTop) {
            super(Alignment.BASELINE, resizable);
        }
    }

    abstract static class Spring {}
    static class GroupSpring extends Spring {
        Group group;
        GroupSpring(Group g) { this.group = g; }
    }
    static class ComponentSpring extends Spring {
        Component component;
        int min, pref, max;
        ComponentSpring(Component c, int min, int pref, int max) {
            this.component = c;
            this.min = min; this.pref = pref; this.max = max;
        }
    }
    static class GapSpring extends Spring {
        int min, pref, max;
        GapSpring(int min, int pref, int max) {
            this.min = min; this.pref = pref; this.max = max;
        }
    }
}
