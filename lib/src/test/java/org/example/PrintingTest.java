package org.example;

import org.junit.jupiter.api.Test;
import swingfx.awt.Color;
import swingfx.awt.Graphics;
import swingfx.awt.print.*;

import static org.junit.jupiter.api.Assertions.*;

public class PrintingTest {

    @Test
    public void testPaperAndPageFormat() {
        Paper paper = new Paper();
        assertEquals(8.5 * 72.0, paper.getWidth(), 0.01);
        assertEquals(11.0 * 72.0, paper.getHeight(), 0.01);

        paper.setImageableArea(36, 36, 540, 720);
        assertEquals(36, paper.getImageableX(), 0.01);
        assertEquals(36, paper.getImageableY(), 0.01);
        assertEquals(540, paper.getImageableWidth(), 0.01);
        assertEquals(720, paper.getImageableHeight(), 0.01);

        PageFormat format = new PageFormat();
        format.setPaper(paper);
        format.setOrientation(PageFormat.PORTRAIT);
        assertEquals(PageFormat.PORTRAIT, format.getOrientation());
        assertEquals(paper.getWidth(), format.getWidth(), 0.01);

        format.setOrientation(PageFormat.LANDSCAPE);
        assertEquals(PageFormat.LANDSCAPE, format.getOrientation());
        assertEquals(paper.getHeight(), format.getWidth(), 0.01);
        assertEquals(paper.getWidth(), format.getHeight(), 0.01);
    }

    @Test
    public void testBookAndPageable() {
        Book book = new Book();
        assertEquals(0, book.getNumberOfPages());

        Printable p1 = (graphics, pageFormat, pageIndex) -> Printable.PAGE_EXISTS;
        Printable p2 = (graphics, pageFormat, pageIndex) -> Printable.PAGE_EXISTS;

        PageFormat pf = new PageFormat();
        book.append(p1, pf);
        book.append(p2, pf, 2);

        assertEquals(3, book.getNumberOfPages());
        assertEquals(p1, book.getPrintable(0));
        assertEquals(p2, book.getPrintable(1));
        assertEquals(p2, book.getPrintable(2));
    }

    @Test
    public void testPrinterJobExecution() throws Exception {
        PrinterJob job = PrinterJob.getPrinterJob();
        assertNotNull(job);
        job.setJobName("SwingFx Test Print Job");
        assertEquals("SwingFx Test Print Job", job.getJobName());

        final boolean[] printed = new boolean[2];
        Printable painter = (g, format, pageIndex) -> {
            if (pageIndex < 2) {
                g.setColor(Color.BLUE);
                g.drawString("Page " + (pageIndex + 1), 50, 50);
                printed[pageIndex] = true;
                return Printable.PAGE_EXISTS;
            }
            return Printable.NO_SUCH_PAGE;
        };

        job.setPrintable(painter);
        job.print();

        assertTrue(printed[0]);
        assertTrue(printed[1]);
    }
}
