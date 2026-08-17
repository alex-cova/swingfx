package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.DatePicker;
import swingfx.awt.Dimension;
import swingfx.awt.event.ActionEvent;
import swingfx.awt.event.ActionListener;
import swingfx.core.SwingFxToolkit;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * A date picker component that wraps JavaFX's DatePicker.
 * Drop-in replacement for org.jdesktop.swingx.JXDatePicker.
 */
public class JDatePicker extends JComponent {

    private Date date;
    private String[] formats;
    private final List<ActionListener> actionListeners = new ArrayList<>();

    public JDatePicker() {
        this(new Date());
    }

    public JDatePicker(Date date) {
        this.date = date;
    }

    @Override
    protected Node createFxNode() {
        DatePicker dp = new DatePicker();
        if (date != null) {
            dp.setValue(dateToLocalDate(date));
        }
        dp.setOnAction(e -> {
            LocalDate ld = dp.getValue();
            Date oldDate = this.date;
            this.date = ld != null ? localDateToDate(ld) : null;
            changeSupport.firePropertyChange("date", oldDate, this.date);
            fireActionPerformed();
        });
        dp.valueProperty().addListener((obs, oldVal, newVal) -> {
            Date oldDate = this.date;
            this.date = newVal != null ? localDateToDate(newVal) : null;
            changeSupport.firePropertyChange("date", oldDate, this.date);
        });
        return dp;
    }

    /**
     * Gets the current date value.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Sets the current date value.
     */
    public void setDate(Date date) {
        Date oldDate = this.date;
        this.date = date;
        changeSupport.firePropertyChange("date", oldDate, date);
        if (fxNode instanceof DatePicker dp) {
            SwingFxToolkit.runOnFxThread(() -> {
                dp.setValue(date != null ? dateToLocalDate(date) : null);
            });
        }
    }

    /**
     * Sets the date formats used for parsing text input.
     * Compatible with JXDatePicker API.
     */
    public void setFormats(String... formats) {
        this.formats = formats;
        // JavaFX DatePicker uses its own formatter; store for potential text parsing
        if (formats != null && formats.length > 0 && fxNode instanceof DatePicker dp) {
            SwingFxToolkit.runOnFxThread(() -> {
                java.time.format.DateTimeFormatter dtf = java.time.format.DateTimeFormatter.ofPattern(formats[0]);
                dp.setConverter(new javafx.util.StringConverter<LocalDate>() {
                    @Override
                    public String toString(LocalDate localDate) {
                        return localDate != null ? localDate.format(dtf) : "";
                    }

                    @Override
                    public LocalDate fromString(String string) {
                        if (string == null || string.trim().isEmpty()) return null;
                        try {
                            return LocalDate.parse(string, dtf);
                        } catch (Exception e) {
                            return null;
                        }
                    }
                });
            });
        }
    }

    /**
     * Gets the date formats.
     */
    public String[] getFormats() {
        return formats;
    }

    /**
     * Commits the current text value as the date.
     * Compatible with JXDatePicker API.
     */
    public void commitEdit() throws java.text.ParseException {
        if (fxNode instanceof DatePicker dp) {
            LocalDate val = dp.getValue();
            if (val != null) {
                Date oldDate = this.date;
                this.date = localDateToDate(val);
                changeSupport.firePropertyChange("date", oldDate, this.date);
            }
        }
    }

    /**
     * Adds an ActionListener that is notified when the date selection changes.
     */
    public synchronized void addActionListener(ActionListener l) {
        if (l != null && !actionListeners.contains(l)) {
            actionListeners.add(l);
        }
    }

    /**
     * Removes an ActionListener.
     */
    public synchronized void removeActionListener(ActionListener l) {
        actionListeners.remove(l);
    }

    private void fireActionPerformed() {
        ActionEvent e = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "dateChanged");
        for (ActionListener l : new ArrayList<>(actionListeners)) {
            l.actionPerformed(e);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        if (prefSize != null) return new Dimension(prefSize);
        return new Dimension(200, 30);
    }

    @Override
    public String getUIClassID() {
        return "DatePickerUI";
    }

    // --- Conversion utilities ---

    private static LocalDate dateToLocalDate(Date date) {
        if (date == null) return null;
        return Instant.ofEpochMilli(date.getTime())
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }

    private static Date localDateToDate(LocalDate localDate) {
        if (localDate == null) return null;
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}
