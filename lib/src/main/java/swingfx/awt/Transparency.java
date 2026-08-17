package swingfx.awt;

/**
 * The Transparency interface defines the common transparency modes for implementing classes.
 */
public interface Transparency {
    int OPAQUE = 1;
    int BITMASK = 2;
    int TRANSLUCENT = 3;

    int getTransparency();
}
