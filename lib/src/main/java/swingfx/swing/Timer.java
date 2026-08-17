package swingfx.swing;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import swingfx.awt.event.ActionEvent;
import swingfx.awt.event.ActionListener;
import swingfx.core.SwingFxToolkit;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Fires one or more ActionEvents at specified intervals. Backed by JavaFX Timeline.
 */
public class Timer implements Serializable {
    private int delay;
    private int initialDelay;
    private boolean repeats = true;
    private boolean coalesce = true;
    private String actionCommand = "Timer";
    private final List<ActionListener> listeners = new ArrayList<>();

    private transient Timeline timeline;
    private boolean running = false;

    public Timer(int delay, ActionListener listener) {
        this.delay = delay;
        this.initialDelay = delay;
        if (listener != null) {
            addActionListener(listener);
        }
    }

    public synchronized void addActionListener(ActionListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public synchronized void removeActionListener(ActionListener listener) {
        listeners.remove(listener);
    }

    public synchronized ActionListener[] getActionListeners() {
        return listeners.toArray(new ActionListener[0]);
    }

    public int getDelay() { return delay; }
    public void setDelay(int delay) {
        if (delay < 0) throw new IllegalArgumentException("Invalid delay: " + delay);
        this.delay = delay;
        if (running) restart();
    }

    public int getInitialDelay() { return initialDelay; }
    public void setInitialDelay(int initialDelay) {
        if (initialDelay < 0) throw new IllegalArgumentException("Invalid initial delay: " + initialDelay);
        this.initialDelay = initialDelay;
    }

    public boolean isRepeats() { return repeats; }
    public void setRepeats(boolean flag) {
        this.repeats = flag;
        if (running) restart();
    }

    public boolean isCoalesce() { return coalesce; }
    public void setCoalesce(boolean flag) { this.coalesce = flag; }

    public String getActionCommand() { return actionCommand; }
    public void setActionCommand(String command) { this.actionCommand = command; }

    public boolean isRunning() { return running; }

    public void start() {
        SwingFxToolkit.runOnFxThread(() -> {
            stop();
            timeline = new Timeline(new KeyFrame(Duration.millis(delay), e -> fireActionPerformed()));
            timeline.setCycleCount(repeats ? Animation.INDEFINITE : 1);
            if (initialDelay != delay) {
                timeline.setDelay(Duration.millis(initialDelay));
            }
            timeline.play();
            running = true;
        });
    }

    public void stop() {
        SwingFxToolkit.runOnFxThread(() -> {
            if (timeline != null) {
                timeline.stop();
                timeline = null;
            }
            running = false;
        });
    }

    public void restart() {
        start();
    }

    protected void fireActionPerformed() {
        ActionEvent event = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, actionCommand);
        for (ActionListener l : new ArrayList<>(listeners)) {
            l.actionPerformed(event);
        }
    }
}
