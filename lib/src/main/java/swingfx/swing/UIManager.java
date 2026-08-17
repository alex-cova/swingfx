package swingfx.swing;

import java.io.Serializable;

/**
 * UIManager manages the current look and feel, default look and feel, and default values for Swing components.
 */
public class UIManager implements Serializable {

    /** Describes a LookAndFeel by name and class name. */
    public static class LookAndFeelInfo {
        private final String name;
        private final String className;

        public LookAndFeelInfo(String name, String className) {
            this.name = name;
            this.className = className;
        }

        public String getName() { return name; }
        public String getClassName() { return className; }

        @Override
        public String toString() {
            return getClass().getName() + "[" + name + " " + className + "]";
        }
    }

    private static LookAndFeel currentLaf;
    private static UIDefaults defaults = new UIDefaults();

    private static LookAndFeelInfo[] installedLafs = {
        new LookAndFeelInfo("Nimbus", "swingfx.swing.plaf.nimbus.NimbusLookAndFeel"),
        new LookAndFeelInfo("SwingFx", "swingfx.swing.plaf.nimbus.NimbusLookAndFeel"),
    };

    public static LookAndFeelInfo[] getInstalledLookAndFeels() {
        return installedLafs;
    }

    public static void setInstalledLookAndFeels(LookAndFeelInfo[] infos) {
        installedLafs = infos;
    }

    public static void installLookAndFeel(LookAndFeelInfo info) {
        if (info == null) {
            return;
        }
        LookAndFeelInfo[] current = getInstalledLookAndFeels();
        LookAndFeelInfo[] updated = new LookAndFeelInfo[current.length + 1];
        System.arraycopy(current, 0, updated, 0, current.length);
        updated[current.length] = info;
        setInstalledLookAndFeels(updated);
    }

    public static LookAndFeel getLookAndFeel() {
        return currentLaf;
    }

    public static void setLookAndFeel(LookAndFeel newLaf) throws UnsupportedLookAndFeelException {
        currentLaf = newLaf;
    }

    public static void setLookAndFeel(String className) throws ClassNotFoundException, InstantiationException, IllegalAccessException, UnsupportedLookAndFeelException {}

    public static UIDefaults getDefaults() {
        return defaults;
    }

    public static UIDefaults getLookAndFeelDefaults() {
        return (currentLaf != null) ? currentLaf.getDefaults() : defaults;
    }

    public static Object get(Object key) {
        return defaults.get(key);
    }

    public static int getInt(Object key) {
        Object value = defaults.get(key);
        if (value instanceof Number n) return n.intValue();
        return 0;
    }

    public static swingfx.awt.Color getColor(Object key) {
        Object value = defaults.get(key);
        if (value instanceof swingfx.awt.Color c) return c;
        return null;
    }

    public static swingfx.awt.Font getFont(Object key) {
        Object value = defaults.get(key);
        if (value instanceof swingfx.awt.Font f) return f;
        return null;
    }

    public static swingfx.awt.Insets getInsets(Object key) {
        Object value = defaults.get(key);
        if (value instanceof swingfx.awt.Insets i) return i;
        return null;
    }

    public static String getString(Object key) {
        Object value = defaults.get(key);
        return (value != null) ? value.toString() : null;
    }

    public static Object put(Object key, Object value) {
        return defaults.put(key, value);
    }

    public static String getSystemLookAndFeelClassName() {
        return "swingfx.swing.plaf.nimbus.NimbusLookAndFeel";
    }

    public static String getCrossPlatformLookAndFeelClassName() {
        return "swingfx.swing.plaf.nimbus.NimbusLookAndFeel";
    }
}

