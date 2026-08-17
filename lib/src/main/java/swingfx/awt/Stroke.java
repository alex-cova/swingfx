package swingfx.awt;

/**
 * The Stroke interface allows a Graphics2D object to obtain a Shape that is the decorated outline of a specified Shape.
 */
public interface Stroke {
    Shape createStrokedShape(Shape p);
}
