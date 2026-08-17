package swingfx.swing;

import javafx.application.Platform;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Window;
import swingfx.awt.Component;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.filechooser.FileFilter;
import swingfx.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * JFileChooser provides a simple mechanism for the user to choose a file.
 */
public class JFileChooser extends JComponent {

    public static final int OPEN_DIALOG = 0;
    public static final int SAVE_DIALOG = 1;
    public static final int CUSTOM_DIALOG = 2;

    public static final int CANCEL_OPTION = 1;
    public static final int APPROVE_OPTION = 0;
    public static final int ERROR_OPTION = -1;

    public static final int FILES_ONLY = 0;
    public static final int DIRECTORIES_ONLY = 1;
    public static final int FILES_AND_DIRECTORIES = 2;

    private int fileSelectionMode = FILES_ONLY;
    private boolean multiSelectionEnabled = false;
    private File currentDirectory;
    private File selectedFile;
    private File[] selectedFiles;
    private FileFilter fileFilter;
    private final List<FileFilter> choosableFilters = new ArrayList<>();
    private String dialogTitle;

    public JFileChooser() {
        this((File) null);
    }

    public JFileChooser(String currentDirectoryPath) {
        this(currentDirectoryPath != null ? new File(currentDirectoryPath) : null);
    }

    public JFileChooser(File currentDirectory) {
        this.currentDirectory = (currentDirectory != null) ? currentDirectory : new File(System.getProperty("user.dir"));
    }

    public int showOpenDialog(Component parent) {
        return showDialog(parent, "Open", OPEN_DIALOG);
    }

    public int showSaveDialog(Component parent) {
        return showDialog(parent, "Save", SAVE_DIALOG);
    }

    public int showDialog(Component parent, String approveButtonText) {
        return showDialog(parent, approveButtonText, CUSTOM_DIALOG);
    }

    private int showDialog(Component parent, String title, int dialogType) {
        SwingFxToolkit.init();
        AtomicInteger result = new AtomicInteger(CANCEL_OPTION);

        runSync(() -> {
            Window owner = null;
            if (parent != null) {
                swingfx.awt.Window win = SwingUtilities.getWindowAncestor(parent);
                if (win != null && win.getStage() != null) {
                    owner = win.getStage();
                }
            }

            if (fileSelectionMode == DIRECTORIES_ONLY) {
                DirectoryChooser dc = new DirectoryChooser();
                dc.setTitle(dialogTitle != null ? dialogTitle : title);
                if (currentDirectory != null && currentDirectory.exists()) {
                    dc.setInitialDirectory(currentDirectory.isDirectory() ? currentDirectory : currentDirectory.getParentFile());
                }
                File chosen = dc.showDialog(owner);
                if (chosen != null) {
                    selectedFile = chosen;
                    selectedFiles = new File[]{chosen};
                    currentDirectory = chosen;
                    result.set(APPROVE_OPTION);
                }
            } else {
                FileChooser fc = new FileChooser();
                fc.setTitle(dialogTitle != null ? dialogTitle : title);
                if (currentDirectory != null && currentDirectory.exists()) {
                    fc.setInitialDirectory(currentDirectory.isDirectory() ? currentDirectory : currentDirectory.getParentFile());
                }
                if (fileFilter instanceof FileNameExtensionFilter fnef) {
                    fc.getExtensionFilters().add(new FileChooser.ExtensionFilter(fnef.getDescription(), "*." + String.join(", *.", fnef.getExtensions())));
                }
                for (FileFilter ff : choosableFilters) {
                    if (ff instanceof FileNameExtensionFilter fnef && ff != fileFilter) {
                        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter(fnef.getDescription(), "*." + String.join(", *.", fnef.getExtensions())));
                    }
                }

                if (dialogType == SAVE_DIALOG) {
                    File chosen = fc.showSaveDialog(owner);
                    if (chosen != null) {
                        selectedFile = chosen;
                        selectedFiles = new File[]{chosen};
                        currentDirectory = chosen.getParentFile();
                        result.set(APPROVE_OPTION);
                    }
                } else if (multiSelectionEnabled) {
                    List<File> chosen = fc.showOpenMultipleDialog(owner);
                    if (chosen != null && !chosen.isEmpty()) {
                        selectedFiles = chosen.toArray(new File[0]);
                        selectedFile = selectedFiles[0];
                        currentDirectory = selectedFile.getParentFile();
                        result.set(APPROVE_OPTION);
                    }
                } else {
                    File chosen = fc.showOpenDialog(owner);
                    if (chosen != null) {
                        selectedFile = chosen;
                        selectedFiles = new File[]{chosen};
                        currentDirectory = chosen.getParentFile();
                        result.set(APPROVE_OPTION);
                    }
                }
            }
        });

        return result.get();
    }

    public File getSelectedFile() { return selectedFile; }
    public void setSelectedFile(File file) { this.selectedFile = file; }

    public File[] getSelectedFiles() { return selectedFiles != null ? selectedFiles.clone() : new File[0]; }
    public void setSelectedFiles(File[] selectedFiles) { this.selectedFiles = selectedFiles; }

    public File getCurrentDirectory() { return currentDirectory; }
    public void setCurrentDirectory(File dir) { this.currentDirectory = dir; }

    public int getFileSelectionMode() { return fileSelectionMode; }
    public void setFileSelectionMode(int mode) { this.fileSelectionMode = mode; }

    public boolean isMultiSelectionEnabled() { return multiSelectionEnabled; }
    public void setMultiSelectionEnabled(boolean b) { this.multiSelectionEnabled = b; }

    public FileFilter getFileFilter() { return fileFilter; }
    public void setFileFilter(FileFilter filter) { this.fileFilter = filter; }

    public void addChoosableFileFilter(FileFilter filter) {
        if (filter != null && !choosableFilters.contains(filter)) {
            choosableFilters.add(filter);
        }
    }

    public String getDialogTitle() { return dialogTitle; }
    public void setDialogTitle(String dialogTitle) { this.dialogTitle = dialogTitle; }

    public void setAcceptAllFileFilterUsed(boolean b) {
        // stub - accept all filter control
    }

    public void setDialogType(int dialogType) {
        // stub - dialog type control
    }

    protected JDialog createDialog(Component parent) throws swingfx.awt.HeadlessException {
        JDialog dialog = new JDialog();
        dialog.setTitle(dialogTitle);
        return dialog;
    }

    private static void runSync(Runnable r) {
        if (Platform.isFxApplicationThread()) {
            r.run();
        } else {
            CountDownLatch latch = new CountDownLatch(1);
            Platform.runLater(() -> {
                try {
                    r.run();
                } finally {
                    latch.countDown();
                }
            });
            try {
                latch.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
