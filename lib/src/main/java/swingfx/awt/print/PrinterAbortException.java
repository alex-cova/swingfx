package swingfx.awt.print;

import java.io.IOException;

public class PrinterAbortException extends PrinterException {
    public PrinterAbortException() {
        super();
    }
    public PrinterAbortException(String msg) {
        super(msg);
    }
}
