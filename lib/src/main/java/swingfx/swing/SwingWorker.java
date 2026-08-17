package swingfx.swing;

import swingfx.core.SwingFxToolkit;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

/**
 * An abstract class to perform lengthy GUI-interaction tasks in a background thread.
 */
public abstract class SwingWorker<T, V> implements RunnableFuture<T> {

    public enum StateValue {
        PENDING, STARTED, DONE
    }

    private static final ExecutorService executorService = Executors.newCachedThreadPool(r -> {
        Thread t = new Thread(r, "SwingWorker-Thread");
        t.setDaemon(true);
        return t;
    });

    private final PropertyChangeSupport changeSupport = new PropertyChangeSupport(this);
    private final FutureTask<T> future;
    private volatile StateValue state = StateValue.PENDING;
    private volatile int progress = 0;
    private final List<V> chunkBuffer = new ArrayList<>();

    public SwingWorker() {
        this.future = new FutureTask<>(() -> {
            setState(StateValue.STARTED);
            return doInBackground();
        }) {
            @Override
            protected void done() {
                SwingFxToolkit.runOnFxThread(() -> {
                    setState(StateValue.DONE);
                    SwingWorker.this.done();
                });
            }
        };
    }

    protected abstract T doInBackground() throws Exception;

    @Override
    public void run() {
        future.run();
    }

    public final void execute() {
        executorService.submit(this);
    }

    @SafeVarargs
    protected final void publish(V... chunks) {
        if (chunks == null || chunks.length == 0) return;
        synchronized (chunkBuffer) {
            boolean wasEmpty = chunkBuffer.isEmpty();
            chunkBuffer.addAll(Arrays.asList(chunks));
            if (wasEmpty) {
                SwingFxToolkit.runOnFxThread(() -> {
                    List<V> drain;
                    synchronized (chunkBuffer) {
                        drain = new ArrayList<>(chunkBuffer);
                        chunkBuffer.clear();
                    }
                    process(drain);
                });
            }
        }
    }

    protected void process(List<V> chunks) {}

    protected void done() {}

    public final void setProgress(int progress) {
        if (progress < 0 || progress > 100) {
            throw new IllegalArgumentException("progress must be in [0, 100]");
        }
        int old = this.progress;
        this.progress = progress;
        changeSupport.firePropertyChange("progress", old, progress);
    }

    public final int getProgress() { return progress; }

    public final StateValue getState() { return state; }

    private void setState(StateValue state) {
        StateValue old = this.state;
        this.state = state;
        changeSupport.firePropertyChange("state", old, state);
    }

    @Override
    public final boolean cancel(boolean mayInterruptIfRunning) {
        return future.cancel(mayInterruptIfRunning);
    }

    @Override
    public final boolean isCancelled() {
        return future.isCancelled();
    }

    @Override
    public final boolean isDone() {
        return future.isDone();
    }

    @Override
    public final T get() throws InterruptedException, ExecutionException {
        return future.get();
    }

    @Override
    public final T get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return future.get(timeout, unit);
    }

    public final void addPropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.addPropertyChangeListener(listener);
    }

    public final void removePropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.removePropertyChangeListener(listener);
    }
}
