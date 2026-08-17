package swingfx.core;

import javafx.application.Platform;
import swingfx.awt.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Core runtime toolkit for SwingFx. Handles JavaFX platform lifecycle, thread coordination,
 * and conversions between SwingFx and JavaFX data types.
 */
public final class SwingFxToolkit {

    private static final AtomicBoolean initialized = new AtomicBoolean(false);
    private static volatile boolean fxRunning = false;

    private SwingFxToolkit() {}

    /**
     * Ensures that the JavaFX platform has been initialized.
     * Safe to call multiple times from any thread.
     */
    public static void init() {
        if (initialized.compareAndSet(false, true)) {
            try {
                // Platform.startup throws IllegalStateException if already started
                CountDownLatch latch = new CountDownLatch(1);
                try {
                    Platform.startup(() -> {
                        fxRunning = true;
                        Platform.setImplicitExit(false);
                        latch.countDown();
                    });
                    latch.await();
                } catch (IllegalStateException e) {
                    // JavaFX was already initialized by host application
                    fxRunning = true;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable t) {
                fxRunning = true; // Best effort
            }
        }
    }

    public static boolean isFxRunning() {
        return fxRunning;
    }

    public static javafx.scene.paint.Color toFxColor(Color color) {
        if (color == null) return null;
        return color.toFxColor();
    }

    public static Color fromFxColor(javafx.scene.paint.Color color) {
        return Color.fromFxColor(color);
    }

    public static javafx.scene.text.Font toFxFont(Font font) {
        if (font == null) return null;
        return font.toFxFont();
    }

    public static Font fromFxFont(javafx.scene.text.Font fxFont) {
        return Font.fromFxFont(fxFont);
    }

    public static javafx.scene.Cursor toFxCursor(Cursor cursor) {
        if (cursor == null) return javafx.scene.Cursor.DEFAULT;
        return cursor.toFxCursor();
    }

    public static javafx.geometry.Insets toFxInsets(Insets insets) {
        if (insets == null) return javafx.geometry.Insets.EMPTY;
        return new javafx.geometry.Insets(insets.top, insets.right, insets.bottom, insets.left);
    }

    public static Insets toAwtInsets(javafx.geometry.Insets insets) {
        if (insets == null) return new Insets(0, 0, 0, 0);
        return new Insets((int) insets.getTop(), (int) insets.getLeft(), (int) insets.getBottom(), (int) insets.getRight());
    }

    /**
     * Executes a task on the JavaFX application thread.
     */
    public static void runOnFxThread(Runnable runnable) {
        init();
        if (Platform.isFxApplicationThread()) {
            runnable.run();
        } else {
            Platform.runLater(runnable);
        }
    }

    /**
     * Executes a task synchronously on the JavaFX application thread.
     */
    public static void runOnFxThreadAndWait(Runnable runnable) throws InterruptedException {
        init();
        if (Platform.isFxApplicationThread()) {
            runnable.run();
        } else {
            CountDownLatch latch = new CountDownLatch(1);
            Throwable[] error = new Throwable[1];
            Platform.runLater(() -> {
                try {
                    runnable.run();
                } catch (Throwable t) {
                    error[0] = t;
                } finally {
                    latch.countDown();
                }
            });
            latch.await();
            if (error[0] != null) {
                if (error[0] instanceof RuntimeException re) throw re;
                if (error[0] instanceof Error err) throw err;
                throw new RuntimeException(error[0]);
            }
        }
    }
}
