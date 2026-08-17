package swingfx.swing.text;

/**
 * A factory to create a view of some portion of document subject.
 */
public interface ViewFactory {
    View create(Element elem);
}
