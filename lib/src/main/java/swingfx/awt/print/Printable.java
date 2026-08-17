package swingfx.awt.print;

import swingfx.awt.Graphics;

/**
 * The Printable interface is implemented by the print methods of the current page painter,
 * which is called by the printing system to render a page.
 */
public interface Printable {
    int PAGE_EXISTS = 0;
    int NO_SUCH_PAGE = 1;

    int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException;
}
