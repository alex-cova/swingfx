package swingfx.awt;

import java.awt.AWTException;

/**
 * This class is used to generate native system input events for the purposes of test automation, self-running demos, and other applications where control of the mouse and keyboard is needed.
 */
public class Robot {

    private java.awt.Robot delegate;

    public Robot() throws swingfx.awt.AWTException {
        try {
            this.delegate = new java.awt.Robot();
        } catch (AWTException e) {
            throw new swingfx.awt.AWTException(e.getMessage());
        } catch (Throwable ignored) {
            // In headless/sandboxed environment, allow creation without crashing
        }
    }

    public synchronized void mouseMove(int x, int y) {
        if (delegate != null) delegate.mouseMove(x, y);
    }

    public synchronized void mousePress(int buttons) {
        if (delegate != null) delegate.mousePress(buttons);
    }

    public synchronized void mouseRelease(int buttons) {
        if (delegate != null) delegate.mouseRelease(buttons);
    }

    public synchronized void mouseWheel(int wheelAmt) {
        if (delegate != null) delegate.mouseWheel(wheelAmt);
    }

    public synchronized void keyPress(int keycode) {
        if (delegate != null) {
            try {
                delegate.keyPress(keycode);
            } catch (Exception ignored) {}
        }
    }

    public synchronized void keyRelease(int keycode) {
        if (delegate != null) {
            try {
                delegate.keyRelease(keycode);
            } catch (Exception ignored) {}
        }
    }

    public synchronized Color getPixelColor(int x, int y) {
        if (delegate != null) {
            java.awt.Color c = delegate.getPixelColor(x, y);
            return new Color(c.getRed(), c.getGreen(), c.getBlue(), c.getAlpha());
        }
        return Color.BLACK;
    }

    public synchronized BufferedImage createScreenCapture(Rectangle screenRect) {
        if (delegate != null) {
            java.awt.image.BufferedImage img = delegate.createScreenCapture(
                    new java.awt.Rectangle(screenRect.x, screenRect.y, screenRect.width, screenRect.height)
            );
            return new BufferedImage(img.getWidth(), img.getHeight(), BufferedImage.TYPE_INT_ARGB);
        }
        return new BufferedImage(screenRect.width, screenRect.height, BufferedImage.TYPE_INT_ARGB);
    }

    public synchronized void delay(int ms) {
        if (delegate != null) delegate.delay(ms);
        else {
            try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
        }
    }

    public synchronized void waitForIdle() {
        if (delegate != null) delegate.waitForIdle();
    }

    public synchronized void setAutoDelay(int ms) {
        if (delegate != null) delegate.setAutoDelay(ms);
    }

    public synchronized int getAutoDelay() {
        return (delegate != null) ? delegate.getAutoDelay() : 0;
    }

    public synchronized void setAutoWaitForIdle(boolean isOn) {
        if (delegate != null) delegate.setAutoWaitForIdle(isOn);
    }

    public synchronized boolean isAutoWaitForIdle() {
        return delegate != null && delegate.isAutoWaitForIdle();
    }
}
