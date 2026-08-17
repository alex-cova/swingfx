package swingfx.swing.text;

/**
 * Simple interface to allow for different types of implementations of tab expansion.
 */
public interface TabExpander {
    float nextTabStop(float x, int tabOffset);
}
