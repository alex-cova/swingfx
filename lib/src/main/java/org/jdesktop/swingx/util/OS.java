package org.jdesktop.swingx.util;

/**
 * Utility class for detecting the current operating system.
 * Drop-in replacement for org.jdesktop.swingx.util.OS.
 */
public final class OS {

    private static final String OS_NAME = System.getProperty("os.name", "").toLowerCase();

    private OS() {
    }

    /**
     * Returns true if the current OS is Windows.
     */
    public static boolean isWindows() {
        return OS_NAME.contains("win");
    }

    /**
     * Returns true if the current OS is macOS.
     */
    public static boolean isMacOSX() {
        return OS_NAME.contains("mac");
    }

    /**
     * Returns true if the current OS is Linux.
     */
    public static boolean isLinux() {
        return OS_NAME.contains("nux") || OS_NAME.contains("nix");
    }

    /**
     * Returns true if the current OS is Solaris/SunOS.
     */
    public static boolean isSolaris() {
        return OS_NAME.contains("sunos") || OS_NAME.contains("solaris");
    }
}
