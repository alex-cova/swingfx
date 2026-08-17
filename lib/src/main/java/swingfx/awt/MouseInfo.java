package swingfx.awt;

/**
 * MouseInfo provides methods for getting information about the mouse,
 * such as mouse pointer location.
 */
public class MouseInfo {

    private MouseInfo() {}

    public static PointerInfo getPointerInfo() {
        return new PointerInfo();
    }

    public static class PointerInfo {
        public Point getLocation() {
            // Return a default point - actual mouse location would require platform integration
            double x = 0, y = 0;
            try {
                java.awt.PointerInfo pi = java.awt.MouseInfo.getPointerInfo();
                if (pi != null) {
                    java.awt.Point p = pi.getLocation();
                    x = p.getX();
                    y = p.getY();
                }
            } catch (Exception ignored) {}
            return new Point((int) x, (int) y);
        }
    }
}
