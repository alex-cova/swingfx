package swingfx.swing;

/**
 * An exception that indicates the requested look & feel management classes are not present on the system.
 */
public class UnsupportedLookAndFeelException extends Exception {

    public UnsupportedLookAndFeelException(String s) {
        super(s);
    }
}
