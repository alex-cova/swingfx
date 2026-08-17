package swingfx.swing.text;

import swingfx.awt.Graphics;
import swingfx.awt.Shape;

/**
 * Interface and abstract base for layered highlighters.
 */
public abstract class LayeredHighlighter implements Highlighter {
    public abstract void paintLayeredHighlights(Graphics g, int p0, int p1, Shape viewBounds, JTextComponent editor, View view);

    public interface LayerPainter extends HighlightPainter {
        Shape paintLayer(Graphics g, int p0, int p1, Shape viewBounds, JTextComponent editor, View view);
    }
}
