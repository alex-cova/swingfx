package swingfx.swing.plaf.synth;

import swingfx.swing.JComponent;
import swingfx.swing.plaf.ComponentUI;
import swingfx.swing.JTable;
import swingfx.swing.plaf.TableUI;
import swingfx.swing.table.TableCellRenderer;

public class SynthTableUI extends TableUI {

    public static ComponentUI createUI(JComponent c) {
        return new SynthTableUI();
    }

    @Override
    public void installUI(JComponent c) {
        if (c instanceof JTable tableComponent) {
            table = tableComponent;
        }
        installDefaults();
    }

    protected void installDefaults() {}

    protected void setDefaultRenderer(Class<?> columnClass, TableCellRenderer renderer) {
        if (table != null) {
            table.setDefaultRenderer(columnClass, renderer);
        }
    }
}
