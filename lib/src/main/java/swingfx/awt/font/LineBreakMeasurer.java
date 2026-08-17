package swingfx.awt.font;

import swingfx.awt.Font;
import java.text.AttributedCharacterIterator;
import java.text.BreakIterator;

/**
 * The LineBreakMeasurer class allows styled text to be broken into lines (or segments)
 * that fit within a particular visual advance.
 */
public final class LineBreakMeasurer {

    private AttributedCharacterIterator text;
    private BreakIterator breakIter;
    private FontRenderContext frc;
    private int position;
    private final int endIndex;

    public LineBreakMeasurer(AttributedCharacterIterator text, FontRenderContext frc) {
        this(text, BreakIterator.getLineInstance(), frc);
    }

    public LineBreakMeasurer(AttributedCharacterIterator text, BreakIterator breakIter, FontRenderContext frc) {
        this.text = text;
        this.breakIter = breakIter != null ? breakIter : BreakIterator.getLineInstance();
        this.frc = frc;
        this.position = text != null ? text.getBeginIndex() : 0;
        this.endIndex = text != null ? text.getEndIndex() : 0;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int newPosition) {
        if (newPosition < text.getBeginIndex() || newPosition > endIndex) {
            throw new IllegalArgumentException("Position out of range: " + newPosition);
        }
        this.position = newPosition;
    }

    public int nextOffset(float maxAdvance) {
        return nextOffset(maxAdvance, endIndex, false);
    }

    public int nextOffset(float maxAdvance, int maxOffset, boolean requireNextWord) {
        int limit = Math.min(maxOffset, endIndex);
        if (position >= limit) {
            return limit;
        }
        // Approximate character width around 8px
        int approxChars = Math.max(1, (int) (maxAdvance / 8.0f));
        int next = Math.min(position + approxChars, limit);
        return next;
    }

    public TextLayout nextLayout(float maxAdvance) {
        return nextLayout(maxAdvance, endIndex, false);
    }

    public TextLayout nextLayout(float maxAdvance, int maxOffset, boolean requireNextWord) {
        if (position >= Math.min(maxOffset, endIndex)) {
            return null;
        }
        int next = nextOffset(maxAdvance, maxOffset, requireNextWord);
        int len = next - position;
        if (len <= 0) return null;

        StringBuilder sb = new StringBuilder();
        text.setIndex(position);
        for (int i = 0; i < len; i++) {
            sb.append(text.current());
            text.next();
        }
        this.position = next;

        Font font = new Font(Font.DIALOG, Font.PLAIN, 12);
        return new TextLayout(sb.toString(), font, frc);
    }

    public void deleteChar(AttributedCharacterIterator newParagraph, int deletePos) {
        this.text = newParagraph;
        this.position = Math.min(position, newParagraph.getEndIndex());
    }

    public void insertChar(AttributedCharacterIterator newParagraph, int insertPos) {
        this.text = newParagraph;
        this.position = Math.min(position, newParagraph.getEndIndex());
    }
}
