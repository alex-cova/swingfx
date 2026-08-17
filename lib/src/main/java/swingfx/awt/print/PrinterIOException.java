package swingfx.awt.print;

import java.io.IOException;

public class PrinterIOException extends PrinterException {
    private final IOException exception;

    public PrinterIOException(IOException exception) {
        super(exception != null ? exception.getMessage() : null);
        this.exception = exception;
    }

    public IOException getIOException() {
        return exception;
    }

    @Override
    public Throwable getCause() {
        return exception;
    }
}
