package swingfx.accessibility;

public interface AccessibleTable {
    Accessible getAccessibleCaption();
    void setAccessibleCaption(Accessible a);
    Accessible getAccessibleSummary();
    void setAccessibleSummary(Accessible a);
    int getAccessibleRowCount();
    int getAccessibleColumnCount();
    Accessible getAccessibleAt(int r, int c);
    int getAccessibleRowExtentAt(int r, int c);
    int getAccessibleColumnExtentAt(int r, int c);
    AccessibleTable getAccessibleRowHeader();
    void setAccessibleRowHeader(AccessibleTable table);
    AccessibleTable getAccessibleColumnHeader();
    void setAccessibleColumnHeader(AccessibleTable table);
    Accessible getAccessibleRowDescription(int r);
    void setAccessibleRowDescription(int r, Accessible a);
    Accessible getAccessibleColumnDescription(int c);
    void setAccessibleColumnDescription(int c, Accessible a);
    boolean isAccessibleSelected(int r, int c);
    boolean isAccessibleRowSelected(int r);
    boolean isAccessibleColumnSelected(int c);
    int[] getSelectedAccessibleRows();
    int[] getSelectedAccessibleColumns();
}
