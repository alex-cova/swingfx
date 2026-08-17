package swingfx.awt;

import javafx.application.Platform;
import swingfx.core.SwingFxToolkit;
import java.lang.reflect.InvocationTargetException;

/**
 * EventQueue is a platform-independent class that queues events, both from the underlying peer classes
 * and from trusted application classes.
 */
public class EventQueue {

    public static void invokeLater(Runnable runnable) {
        SwingFxToolkit.init();
        Platform.runLater(runnable);
    }

    public static void invokeAndWait(Runnable runnable) throws InterruptedException, InvocationTargetException {
        try {
            SwingFxToolkit.runOnFxThreadAndWait(runnable);
        } catch (InterruptedException e) {
            throw e;
        } catch (Exception e) {
            throw new InvocationTargetException(e);
        }
    }

    public static boolean isDispatchThread() {
        return Platform.isFxApplicationThread();
    }
}
