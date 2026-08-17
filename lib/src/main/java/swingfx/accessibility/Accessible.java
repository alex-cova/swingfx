package swingfx.accessibility;

/**
 * Interface Accessible is the main interface for the accessibility package.
 * All components that support the accessibility package must implement this interface.
 */
public interface Accessible {
    AccessibleContext getAccessibleContext();
}
