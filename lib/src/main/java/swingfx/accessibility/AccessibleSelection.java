package swingfx.accessibility;

public interface AccessibleSelection {
    int getAccessibleSelectionCount();
    Accessible getAccessibleSelection(int i);
    boolean isAccessibleChildSelected(int i);
    void addAccessibleSelection(int i);
    void removeAccessibleSelection(int i);
    void clearAccessibleSelection();
    void selectAllAccessibleSelection();
}
