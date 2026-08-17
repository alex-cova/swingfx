package swingfx.swing.filechooser;

import java.io.File;

/**
 * FileFilter is an abstract class used by a JFileChooser for filtering the set of files shown to the user.
 */
public abstract class FileFilter {
    public abstract boolean accept(File f);
    public abstract String getDescription();
}
