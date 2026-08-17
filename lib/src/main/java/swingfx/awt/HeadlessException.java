package swingfx.awt;

/**
 * Thrown when code that is dependent on a keyboard, display, or mouse is called in an environment that does not support a keyboard, display, or mouse.
 */
public class HeadlessException extends UnsupportedOperationException {

    public HeadlessException() {
        super();
    }

    public HeadlessException(String msg) {
        super(msg);
    }
}
