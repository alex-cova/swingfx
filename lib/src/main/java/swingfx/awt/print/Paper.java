package swingfx.awt.print;

/**
 * The Paper class describes the physical characteristics of a piece of paper.
 */
public class Paper implements Cloneable {
    private static final double INCH = 72.0;
    private static final double LETTER_WIDTH = 8.5 * INCH;
    private static final double LETTER_HEIGHT = 11.0 * INCH;

    private double width = LETTER_WIDTH;
    private double height = LETTER_HEIGHT;
    private double imageableX = INCH;
    private double imageableY = INCH;
    private double imageableWidth = LETTER_WIDTH - 2 * INCH;
    private double imageableHeight = LETTER_HEIGHT - 2 * INCH;

    public Paper() {}

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    public double getHeight() {
        return height;
    }

    public void setSize(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setImageableArea(double x, double y, double width, double height) {
        this.imageableX = x;
        this.imageableY = y;
        this.imageableWidth = width;
        this.imageableHeight = height;
    }

    public double getImageableX() {
        return imageableX;
    }

    public double getImageableY() {
        return imageableY;
    }

    public double getImageableWidth() {
        return imageableWidth;
    }

    public double getImageableHeight() {
        return imageableHeight;
    }
}
