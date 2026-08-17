package swingfx.swing.text;

import swingfx.awt.Color;
import swingfx.awt.Graphics;
import swingfx.awt.Shape;
import java.util.ArrayList;
import java.util.List;

/**
 * Implements the Highlighter interface.
 */
public class DefaultHighlighter extends LayeredHighlighter {

    public static final LayeredHighlighter.LayerPainter DefaultPainter = new DefaultHighlightPainter(null);

    private JTextComponent component;
    private final List<HighlightInfo> highlights = new ArrayList<>();

    public DefaultHighlighter() {}

    @Override
    public void install(JTextComponent c) {
        this.component = c;
    }

    @Override
    public void deinstall(JTextComponent c) {
        if (this.component == c) this.component = null;
    }

    @Override
    public void paint(Graphics g) {}

    @Override
    public void paintLayeredHighlights(Graphics g, int p0, int p1, Shape viewBounds, JTextComponent editor, View view) {}

    @Override
    public Object addHighlight(int p0, int p1, HighlightPainter p) throws BadLocationException {
        HighlightInfo info = new HighlightInfo(p0, p1, p != null ? p : DefaultPainter);
        highlights.add(info);
        return info;
    }

    @Override
    public void removeHighlight(Object tag) {
        highlights.remove(tag);
    }

    @Override
    public void removeAllHighlights() {
        highlights.clear();
    }

    @Override
    public void changeHighlight(Object tag, int p0, int p1) throws BadLocationException {
        if (tag instanceof HighlightInfo hi) {
            hi.p0 = p0;
            hi.p1 = p1;
        }
    }

    @Override
    public Highlight[] getHighlights() {
        return highlights.toArray(new Highlight[0]);
    }

    public static class DefaultHighlightPainter implements LayeredHighlighter.LayerPainter {
        private final Color color;

        public DefaultHighlightPainter(Color color) {
            this.color = color;
        }

        public Color getColor() {
            return color;
        }

        @Override
        public void paint(Graphics g, int p0, int p1, Shape bounds, JTextComponent c) {}

        @Override
        public Shape paintLayer(Graphics g, int p0, int p1, Shape viewBounds, JTextComponent editor, View view) {
            return null;
        }
    }

    private static class HighlightInfo implements Highlight {
        int p0;
        int p1;
        HighlightPainter painter;

        HighlightInfo(int p0, int p1, HighlightPainter painter) {
            this.p0 = p0;
            this.p1 = p1;
            this.painter = painter;
        }

        @Override
        public int getStartOffset() { return p0; }
        @Override
        public int getEndOffset() { return p1; }
        @Override
        public HighlightPainter getPainter() { return painter; }
    }
}
