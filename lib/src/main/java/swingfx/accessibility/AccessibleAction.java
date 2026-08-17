package swingfx.accessibility;

public interface AccessibleAction {
    public static final String TOGGLE_EXPAND = "toggleExpand";
    public static final String INCREMENT = "increment";
    public static final String DECREMENT = "decrement";
    public static final String CLICK = "click";

    int getAccessibleActionCount();
    String getAccessibleActionDescription(int i);
    boolean doAccessibleAction(int i);
}
