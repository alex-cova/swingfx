package swingfx.swing.filechooser;

import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * An implementation of FileFilter that filters using a specified set of extensions.
 */
public final class FileNameExtensionFilter extends FileFilter {
    private final String description;
    private final Set<String> lowerCaseExtensions;
    private final String[] extensions;

    public FileNameExtensionFilter(String description, String... extensions) {
        if (extensions == null || extensions.length == 0) {
            throw new IllegalArgumentException("Extensions must be non-null and not empty");
        }
        this.description = description;
        this.extensions = extensions.clone();
        this.lowerCaseExtensions = new HashSet<>();
        for (String ext : extensions) {
            if (ext == null || ext.isEmpty()) {
                throw new IllegalArgumentException("Each extension must be non-null and not empty");
            }
            this.lowerCaseExtensions.add(ext.toLowerCase(Locale.ENGLISH));
        }
    }

    @Override
    public boolean accept(File f) {
        if (f == null) return false;
        if (f.isDirectory()) return true;
        String fileName = f.getName();
        int i = fileName.lastIndexOf('.');
        if (i > 0 && i < fileName.length() - 1) {
            String desiredExtension = fileName.substring(i + 1).toLowerCase(Locale.ENGLISH);
            return lowerCaseExtensions.contains(desiredExtension);
        }
        return false;
    }

    @Override
    public String getDescription() {
        return description;
    }

    public String[] getExtensions() {
        return extensions.clone();
    }
}
