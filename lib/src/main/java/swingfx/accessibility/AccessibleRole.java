package swingfx.accessibility;

/**
 * Class AccessibleRole determines the role of a component.
 */
public class AccessibleRole {
    public static final AccessibleRole ALERT = new AccessibleRole("alert");
    public static final AccessibleRole CANVAS = new AccessibleRole("canvas");
    public static final AccessibleRole CHECK_BOX = new AccessibleRole("check_box");
    public static final AccessibleRole COLOR_CHOOSER = new AccessibleRole("color_chooser");
    public static final AccessibleRole COLUMN_HEADER = new AccessibleRole("column_header");
    public static final AccessibleRole COMBO_BOX = new AccessibleRole("combo_box");
    public static final AccessibleRole DESKTOP_ICON = new AccessibleRole("desktop_icon");
    public static final AccessibleRole DESKTOP_PANE = new AccessibleRole("desktop_pane");
    public static final AccessibleRole DIALOG = new AccessibleRole("dialog");
    public static final AccessibleRole FILE_CHOOSER = new AccessibleRole("file_chooser");
    public static final AccessibleRole FILLER = new AccessibleRole("filler");
    public static final AccessibleRole FRAME = new AccessibleRole("frame");
    public static final AccessibleRole GLASS_PANE = new AccessibleRole("glass_pane");
    public static final AccessibleRole GROUP_BOX = new AccessibleRole("group_box");
    public static final AccessibleRole HEADER = new AccessibleRole("header");
    public static final AccessibleRole LABEL = new AccessibleRole("label");
    public static final AccessibleRole LAYERED_PANE = new AccessibleRole("layered_pane");
    public static final AccessibleRole LIST = new AccessibleRole("list");
    public static final AccessibleRole LIST_ITEM = new AccessibleRole("list_item");
    public static final AccessibleRole MENU = new AccessibleRole("menu");
    public static final AccessibleRole MENU_BAR = new AccessibleRole("menu_bar");
    public static final AccessibleRole MENU_ITEM = new AccessibleRole("menu_item");
    public static final AccessibleRole OPTION_PANE = new AccessibleRole("option_pane");
    public static final AccessibleRole PAGE_TAB = new AccessibleRole("page_tab");
    public static final AccessibleRole PAGE_TAB_LIST = new AccessibleRole("page_tab_list");
    public static final AccessibleRole PANEL = new AccessibleRole("panel");
    public static final AccessibleRole PASSWORD_TEXT = new AccessibleRole("password_text");
    public static final AccessibleRole POPUP_MENU = new AccessibleRole("popup_menu");
    public static final AccessibleRole PROGRESS_BAR = new AccessibleRole("progress_bar");
    public static final AccessibleRole PUSH_BUTTON = new AccessibleRole("push_button");
    public static final AccessibleRole RADIO_BUTTON = new AccessibleRole("radio_button");
    public static final AccessibleRole ROOT_PANE = new AccessibleRole("root_pane");
    public static final AccessibleRole ROW_HEADER = new AccessibleRole("row_header");
    public static final AccessibleRole SCROLL_BAR = new AccessibleRole("scroll_bar");
    public static final AccessibleRole SCROLL_PANE = new AccessibleRole("scroll_pane");
    public static final AccessibleRole SEPARATOR = new AccessibleRole("separator");
    public static final AccessibleRole SLIDER = new AccessibleRole("slider");
    public static final AccessibleRole SPIN_BOX = new AccessibleRole("spin_box");
    public static final AccessibleRole SPLIT_PANE = new AccessibleRole("split_pane");
    public static final AccessibleRole STATUS_BAR = new AccessibleRole("status_bar");
    public static final AccessibleRole SWING_COMPONENT = new AccessibleRole("swing_component");
    public static final AccessibleRole TABLE = new AccessibleRole("table");
    public static final AccessibleRole TEXT = new AccessibleRole("text");
    public static final AccessibleRole TOOL_BAR = new AccessibleRole("tool_bar");
    public static final AccessibleRole TOOL_TIP = new AccessibleRole("tool_tip");
    public static final AccessibleRole TREE = new AccessibleRole("tree");
    public static final AccessibleRole UNKNOWN = new AccessibleRole("unknown");
    public static final AccessibleRole VIEWPORT = new AccessibleRole("viewport");
    public static final AccessibleRole WINDOW = new AccessibleRole("window");

    protected String key;

    protected AccessibleRole(String key) {
        this.key = key;
    }

    public String toDisplayString() {
        return key;
    }

    @Override
    public String toString() {
        return toDisplayString();
    }
}
