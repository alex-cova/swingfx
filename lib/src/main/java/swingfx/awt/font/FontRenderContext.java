package swingfx.awt.font;

import swingfx.awt.geom.AffineTransform;

/**
 * The FontRenderContext class is a container for the information needed to correctly measure text.
 */
public class FontRenderContext {
    private AffineTransform tx;
    private Object aaHintValue;
    private Object fmHintValue;
    private boolean isAntiAliased;
    private boolean usesFractionalMetrics;

    protected FontRenderContext() {}

    public FontRenderContext(AffineTransform tx, boolean isAntiAliased, boolean usesFractionalMetrics) {
        if (tx != null) {
            this.tx = new AffineTransform(tx);
        }
        this.isAntiAliased = isAntiAliased;
        this.usesFractionalMetrics = usesFractionalMetrics;
    }

    public FontRenderContext(AffineTransform tx, Object aaHintValue, Object fmHintValue) {
        if (tx != null) {
            this.tx = new AffineTransform(tx);
        }
        this.aaHintValue = aaHintValue;
        this.fmHintValue = fmHintValue;
        this.isAntiAliased = aaHintValue != null;
        this.usesFractionalMetrics = fmHintValue != null;
    }

    public AffineTransform getTransform() {
        return (tx != null) ? new AffineTransform(tx) : new AffineTransform();
    }

    public boolean isAntiAliased() {
        return isAntiAliased;
    }

    public boolean usesFractionalMetrics() {
        return usesFractionalMetrics;
    }

    public Object getAntiAliasingHint() {
        return aaHintValue;
    }

    public Object getFractionalMetricsHint() {
        return fmHintValue;
    }
}
