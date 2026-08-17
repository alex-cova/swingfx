package swingfx.accessibility;

public interface AccessibleValue {
    Number getCurrentAccessibleValue();
    boolean setCurrentAccessibleValue(Number n);
    Number getMinimumAccessibleValue();
    Number getMaximumAccessibleValue();
}
