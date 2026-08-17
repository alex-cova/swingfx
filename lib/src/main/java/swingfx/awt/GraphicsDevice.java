package swingfx.awt;

/**
 * The GraphicsDevice class describes the graphics devices that might be available in a particular graphics environment.
 */
public abstract class GraphicsDevice {

    public static final int TYPE_RASTER_SCREEN = 0;
    public static final int TYPE_PRINTER = 1;
    public static final int TYPE_IMAGE_BUFFER = 2;

    protected GraphicsDevice() {}

    public abstract int getType();

    public abstract String getIDstring();

    public abstract GraphicsConfiguration[] getConfigurations();

    public abstract GraphicsConfiguration getDefaultConfiguration();

    public DisplayMode getDisplayMode() {
        Rectangle bounds = getDefaultConfiguration().getBounds();
        return new DisplayMode(bounds.width, bounds.height, 32, 60);
    }

    public DisplayMode[] getDisplayModes() {
        return new DisplayMode[]{getDisplayMode()};
    }

    public void setDisplayMode(DisplayMode dm) {}

    public boolean isDisplayChangeSupported() {
        return false;
    }

    public boolean isFullScreenSupported() {
        return true;
    }

    public Window getFullScreenWindow() {
        return null;
    }

    public void setFullScreenWindow(Window w) {}
}
