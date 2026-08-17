package swingfx.swing;

import swingfx.awt.Container;

/**
 * LayoutStyle provides information about how to position components.
 */
public abstract class LayoutStyle {

    public enum ComponentPlacement {
        RELATED,
        UNRELATED,
        INDENT
    }

    private static LayoutStyle instance = new DefaultLayoutStyle();

    public static LayoutStyle getInstance() {
        return instance;
    }

    public static void setInstance(LayoutStyle layoutStyle) {
        instance = layoutStyle;
    }

    public abstract int getPreferredGap(JComponent component1, JComponent component2,
                                        ComponentPlacement type, int position, Container parent);

    public abstract int getContainerGap(JComponent component, int position, Container parent);

    private static class DefaultLayoutStyle extends LayoutStyle {
        @Override
        public int getPreferredGap(JComponent component1, JComponent component2,
                                   ComponentPlacement type, int position, Container parent) {
            return type == ComponentPlacement.UNRELATED ? 12 : 6;
        }

        @Override
        public int getContainerGap(JComponent component, int position, Container parent) {
            return 12;
        }
    }
}
