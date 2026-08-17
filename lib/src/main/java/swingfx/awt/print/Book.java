package swingfx.awt.print;

import java.util.ArrayList;
import java.util.List;

/**
 * The Book class provides a representation of a document in which pages may vary in page format and painter.
 */
public class Book implements Pageable {

    private final List<BookPage> pages = new ArrayList<>();

    private record BookPage(Printable printable, PageFormat format) {}

    public Book() {}

    public int getNumberOfPages() {
        return pages.size();
    }

    public PageFormat getPageFormat(int pageIndex) throws IndexOutOfBoundsException {
        return pages.get(pageIndex).format();
    }

    public Printable getPrintable(int pageIndex) throws IndexOutOfBoundsException {
        return pages.get(pageIndex).printable();
    }

    public void setPage(int pageIndex, Printable painter, PageFormat format) throws IndexOutOfBoundsException {
        if (painter == null || format == null) throw new NullPointerException("painter or format cannot be null");
        pages.set(pageIndex, new BookPage(painter, format));
    }

    public void append(Printable painter, PageFormat format) {
        if (painter == null || format == null) throw new NullPointerException("painter or format cannot be null");
        pages.add(new BookPage(painter, format));
    }

    public void append(Printable painter, PageFormat format, int numPages) {
        if (painter == null || format == null) throw new NullPointerException("painter or format cannot be null");
        for (int i = 0; i < numPages; i++) {
            pages.add(new BookPage(painter, format));
        }
    }
}
