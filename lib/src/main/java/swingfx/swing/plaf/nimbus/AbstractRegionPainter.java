package swingfx.swing.plaf.nimbus;

import swingfx.awt.Dimension;
import swingfx.awt.Graphics2D;
import swingfx.awt.Insets;
import swingfx.swing.JComponent;
import swingfx.swing.Painter;

/**
 * An abstract base class for painters used by Nimbus.
 */
public abstract class AbstractRegionPainter implements Painter<JComponent> {

    public static class PaintContext {
        public enum CacheMode {
            NO_CACHING,
            FIXED_SIZES,
            NINE_SQUARE_SCALE
        }

        private final Insets insets;
        private final Dimension canvasSize;
        private final boolean inverted;
        private final CacheMode cacheMode;
        private final double maxHorizontalScale;
        private final double maxVerticalScale;

        public PaintContext(Insets insets, Dimension canvasSize, boolean inverted) {
            this(insets, canvasSize, inverted, CacheMode.NO_CACHING, 1.0, 1.0);
        }

        public PaintContext(Insets insets, Dimension canvasSize, boolean inverted,
                            CacheMode cacheMode, double maxH, double maxV) {
            this.insets = insets != null ? insets : new Insets(0, 0, 0, 0);
            this.canvasSize = canvasSize != null ? canvasSize : new Dimension(100, 100);
            this.inverted = inverted;
            this.cacheMode = cacheMode;
            this.maxHorizontalScale = maxH;
            this.maxVerticalScale = maxV;
        }

        public Insets getInsets() { return insets; }
        public Dimension getCanvasSize() { return canvasSize; }
        public boolean isInverted() { return inverted; }
    }

    protected AbstractRegionPainter() {}

    @Override
    public void paint(Graphics2D g, JComponent c, int width, int height) {
        doPaint(g, c, width, height, null);
    }

    protected abstract PaintContext getPaintContext();

    protected abstract void doPaint(Graphics2D g, JComponent c, int width, int height, Object[] extendedCacheKeys);
}
