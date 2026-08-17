package swingfx.awt.print;

import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import swingfx.awt.Graphics2D;
import swingfx.core.FxGraphics2D;
import swingfx.core.SwingFxToolkit;

import javax.print.PrintService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * The PrinterJob class is the principal class that controls printing in SwingFx.
 */
public class PrinterJob {

    private String jobName = "Java Printing";
    private int copies = 1;
    private Pageable pageable;
    private boolean cancelled = false;
    private PrintService printService;

    protected PrinterJob() {}

    public static PrinterJob getPrinterJob() {
        return new PrinterJob();
    }

    public static PrintService[] lookupPrintServices() {
        try {
            return java.awt.print.PrinterJob.lookupPrintServices();
        } catch (Throwable t) {
            return new PrintService[0];
        }
    }

    public void setPrintService(PrintService service) throws PrinterException {
        this.printService = service;
    }

    public PrintService getPrintService() {
        return printService;
    }

    public void setPrintable(Printable painter) {
        setPrintable(painter, defaultPage());
    }

    public void setPrintable(Printable painter, PageFormat format) {
        this.pageable = new Pageable() {
            @Override
            public int getNumberOfPages() {
                return UNKNOWN_NUMBER_OF_PAGES;
            }

            @Override
            public PageFormat getPageFormat(int pageIndex) {
                return format;
            }

            @Override
            public Printable getPrintable(int pageIndex) {
                return painter;
            }
        };
    }

    public void setPageable(Pageable pageable) throws NullPointerException {
        if (pageable == null) throw new NullPointerException("pageable cannot be null");
        this.pageable = pageable;
    }

    public boolean printDialog() {
        if (isCancelled()) return false;
        AtomicBoolean result = new AtomicBoolean(true);
        try {
            CountDownLatch latch = new CountDownLatch(1);
            SwingFxToolkit.runOnFxThread(() -> {
                try {
                    javafx.print.PrinterJob fxJob = javafx.print.PrinterJob.createPrinterJob();
                    if (fxJob != null) {
                        result.set(fxJob.showPrintDialog(null));
                    }
                } catch (Throwable ignored) {
                } finally {
                    latch.countDown();
                }
            });
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return result.get();
    }

    public PageFormat pageDialog(PageFormat page) {
        if (isCancelled()) return page;
        return (page != null) ? (PageFormat) page.clone() : defaultPage();
    }

    public PageFormat defaultPage(PageFormat page) {
        return (page != null) ? (PageFormat) page.clone() : new PageFormat();
    }

    public PageFormat defaultPage() {
        return new PageFormat();
    }

    public PageFormat validatePage(PageFormat page) {
        return (page != null) ? (PageFormat) page.clone() : defaultPage();
    }

    public void print() throws PrinterException {
        if (isCancelled()) return;
        if (pageable == null) throw new PrinterException("No printable or pageable set");

        CountDownLatch latch = new CountDownLatch(1);
        final Throwable[] printError = new Throwable[1];

        SwingFxToolkit.runOnFxThread(() -> {
            try {
                javafx.print.PrinterJob fxJob = javafx.print.PrinterJob.createPrinterJob();
                if (fxJob != null) {
                    int numPages = pageable.getNumberOfPages();
                    int pageIndex = 0;

                    while (!cancelled && (numPages == Pageable.UNKNOWN_NUMBER_OF_PAGES || pageIndex < numPages)) {
                        PageFormat pf = pageable.getPageFormat(pageIndex);
                        Printable painter = pageable.getPrintable(pageIndex);

                        Canvas canvas = new Canvas(pf.getWidth(), pf.getHeight());
                        GraphicsContext gc = canvas.getGraphicsContext2D();
                        Graphics2D g2 = new FxGraphics2D(gc);

                        int result = painter.print(g2, pf, pageIndex);
                        g2.dispose();

                        if (result == Printable.NO_SUCH_PAGE) {
                            break;
                        }

                        boolean printed = fxJob.printPage(canvas);
                        if (!printed) {
                            break;
                        }
                        pageIndex++;
                    }
                    fxJob.endJob();
                } else {
                    // Headless or fallback: execute page painting directly to ensure no errors in printable
                    int numPages = pageable.getNumberOfPages();
                    int pageIndex = 0;
                    while (!cancelled && (numPages == Pageable.UNKNOWN_NUMBER_OF_PAGES || pageIndex < numPages)) {
                        PageFormat pf = pageable.getPageFormat(pageIndex);
                        Printable painter = pageable.getPrintable(pageIndex);
                        Canvas canvas = new Canvas(Math.max(1, pf.getWidth()), Math.max(1, pf.getHeight()));
                        Graphics2D g2 = new FxGraphics2D(canvas.getGraphicsContext2D());
                        int result = painter.print(g2, pf, pageIndex);
                        g2.dispose();
                        if (result == Printable.NO_SUCH_PAGE) break;
                        pageIndex++;
                    }
                }
            } catch (Throwable t) {
                printError[0] = t;
            } finally {
                latch.countDown();
            }
        });

        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new PrinterAbortException("Print job interrupted");
        }

        if (printError[0] != null) {
            if (printError[0] instanceof PrinterException pe) throw pe;
            throw new PrinterException("Printing failed: " + printError[0].getMessage());
        }
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }

    public int getCopies() {
        return copies;
    }

    public String getUserName() {
        return System.getProperty("user.name", "user");
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public String getJobName() {
        return jobName;
    }

    public void cancel() {
        this.cancelled = true;
    }

    public boolean isCancelled() {
        return cancelled;
    }
}
