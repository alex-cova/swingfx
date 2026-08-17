package swingfx.awt.print;

/**
 * The PageFormat class describes the size and orientation of a page to be printed.
 */
public class PageFormat implements Cloneable {
    public static final int LANDSCAPE = 0;
    public static final int PORTRAIT = 1;
    public static final int REVERSE_LANDSCAPE = 2;

    private Paper paper = new Paper();
    private int orientation = PORTRAIT;

    public PageFormat() {}

    public Object clone() {
        try {
            PageFormat newPage = (PageFormat) super.clone();
            newPage.paper = (Paper) paper.clone();
            return newPage;
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    public double getWidth() {
        return (orientation == PORTRAIT) ? paper.getWidth() : paper.getHeight();
    }

    public double getHeight() {
        return (orientation == PORTRAIT) ? paper.getHeight() : paper.getWidth();
    }

    public double getImageableX() {
        return (orientation == PORTRAIT) ? paper.getImageableX() : paper.getImageableY();
    }

    public double getImageableY() {
        return (orientation == PORTRAIT) ? paper.getImageableY() : paper.getImageableX();
    }

    public double getImageableWidth() {
        return (orientation == PORTRAIT) ? paper.getImageableWidth() : paper.getImageableHeight();
    }

    public double getImageableHeight() {
        return (orientation == PORTRAIT) ? paper.getImageableHeight() : paper.getImageableWidth();
    }

    public Paper getPaper() {
        return (Paper) paper.clone();
    }

    public void setPaper(Paper paper) {
        this.paper = (Paper) paper.clone();
    }

    public void setOrientation(int orientation) throws IllegalArgumentException {
        if (orientation < 0 || orientation > 2) {
            throw new IllegalArgumentException("Invalid orientation: " + orientation);
        }
        this.orientation = orientation;
    }

    public int getOrientation() {
        return orientation;
    }

    public double[] getMatrix() {
        double[] matrix = new double[6];
        switch (orientation) {
            case LANDSCAPE:
                matrix[0] = 0; matrix[1] = -1; matrix[2] = 1; matrix[3] = 0; matrix[4] = 0; matrix[5] = paper.getHeight();
                break;
            case PORTRAIT:
                matrix[0] = 1; matrix[1] = 0; matrix[2] = 0; matrix[3] = 1; matrix[4] = 0; matrix[5] = 0;
                break;
            case REVERSE_LANDSCAPE:
                matrix[0] = 0; matrix[1] = 1; matrix[2] = -1; matrix[3] = 0; matrix[4] = paper.getWidth(); matrix[5] = 0;
                break;
        }
        return matrix;
    }
}
