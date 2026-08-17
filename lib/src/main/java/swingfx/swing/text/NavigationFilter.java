package swingfx.swing.text;

import swingfx.swing.SwingConstants;

/**
 * NavigationFilter can be used to control the navigation of the caret.
 */
public class NavigationFilter {

    public void setDot(FilterBypass fb, int dot, Position.Bias bias) {
        fb.setDot(dot, bias);
    }

    public void moveDot(FilterBypass fb, int dot, Position.Bias bias) {
        fb.moveDot(dot, bias);
    }

    public int getNextVisualPositionFrom(JTextComponent text, int pos, Position.Bias bias,
                                         int direction, Position.Bias[] biasRet) throws BadLocationException {
        return switch (direction) {
            case SwingConstants.WEST, SwingConstants.NORTH -> Math.max(0, pos - 1);
            default -> Math.min(text.getText().length(), pos + 1);
        };
    }

    public static abstract class FilterBypass {
        public abstract Caret getCaret();
        public abstract void setDot(int dot, Position.Bias bias);
        public abstract void moveDot(int dot, Position.Bias bias);
    }
}
