package swingfx.swing.plaf.synth;

import java.io.Serializable;

/**
 * A distinct rendering area of a Swing component.
 */
public class Region implements Serializable {

    public static final Region ARROW_BUTTON = new Region("ArrowButton", false);
    public static final Region BUTTON = new Region("Button", false);
    public static final Region CHECK_BOX = new Region("CheckBox", false);
    public static final Region CHECK_BOX_MENU_ITEM = new Region("CheckBoxMenuItem", false);
    public static final Region COLOR_CHOOSER = new Region("ColorChooser", false);
    public static final Region COMBO_BOX = new Region("ComboBox", false);
    public static final Region DESKTOP_PANE = new Region("DesktopPane", false);
    public static final Region DESKTOP_ICON = new Region("DesktopIcon", false);
    public static final Region EDITOR_PANE = new Region("EditorPane", false);
    public static final Region FILE_CHOOSER = new Region("FileChooser", false);
    public static final Region FORMATTED_TEXT_FIELD = new Region("FormattedTextField", false);
    public static final Region INTERNAL_FRAME = new Region("InternalFrame", false);
    public static final Region INTERNAL_FRAME_TITLE_PANE = new Region("InternalFrameTitlePane", false);
    public static final Region LABEL = new Region("Label", false);
    public static final Region LIST = new Region("List", false);
    public static final Region MENU = new Region("Menu", false);
    public static final Region MENU_BAR = new Region("MenuBar", false);
    public static final Region MENU_ITEM = new Region("MenuItem", false);
    public static final Region MENU_ITEM_ACCELERATOR = new Region("MenuItemAccelerator", true);
    public static final Region OPTION_PANE = new Region("OptionPane", false);
    public static final Region PANEL = new Region("Panel", false);
    public static final Region PASSWORD_FIELD = new Region("PasswordField", false);
    public static final Region POPUP_MENU = new Region("PopupMenu", false);
    public static final Region POPUP_MENU_SEPARATOR = new Region("PopupMenuSeparator", false);
    public static final Region PROGRESS_BAR = new Region("ProgressBar", false);
    public static final Region RADIO_BUTTON = new Region("RadioButton", false);
    public static final Region RADIO_BUTTON_MENU_ITEM = new Region("RadioButtonMenuItem", false);
    public static final Region ROOT_PANE = new Region("RootPane", false);
    public static final Region SCROLL_BAR = new Region("ScrollBar", false);
    public static final Region SCROLL_BAR_TRACK = new Region("ScrollBarTrack", true);
    public static final Region SCROLL_BAR_THUMB = new Region("ScrollBarThumb", true);
    public static final Region SCROLL_PANE = new Region("ScrollPane", false);
    public static final Region SEPARATOR = new Region("Separator", false);
    public static final Region SLIDER = new Region("Slider", false);
    public static final Region SLIDER_TRACK = new Region("SliderTrack", true);
    public static final Region SLIDER_THUMB = new Region("SliderThumb", true);
    public static final Region SPINNER = new Region("Spinner", false);
    public static final Region SPLIT_PANE = new Region("SplitPane", false);
    public static final Region SPLIT_PANE_DIVIDER = new Region("SplitPaneDivider", true);
    public static final Region TABBED_PANE = new Region("TabbedPane", false);
    public static final Region TABBED_PANE_TAB = new Region("TabbedPaneTab", true);
    public static final Region TABBED_PANE_TAB_AREA = new Region("TabbedPaneTabArea", true);
    public static final Region TABBED_PANE_CONTENT = new Region("TabbedPaneContent", true);
    public static final Region TABLE = new Region("Table", false);
    public static final Region TABLE_HEADER = new Region("TableHeader", false);
    public static final Region TEXT_AREA = new Region("TextArea", false);
    public static final Region TEXT_FIELD = new Region("TextField", false);
    public static final Region TEXT_PANE = new Region("TextPane", false);
    public static final Region TOGGLE_BUTTON = new Region("ToggleButton", false);
    public static final Region TOOL_BAR = new Region("ToolBar", false);
    public static final Region TOOL_BAR_CONTENT = new Region("ToolBarContent", true);
    public static final Region TOOL_BAR_DRAG_WINDOW = new Region("ToolBarDragWindow", false);
    public static final Region TOOL_BAR_SEPARATOR = new Region("ToolBarSeparator", false);
    public static final Region TOOL_TIP = new Region("ToolTip", false);
    public static final Region TREE = new Region("Tree", false);
    public static final Region TREE_CELL = new Region("TreeCell", true);
    public static final Region VIEWPORT = new Region("Viewport", false);

    private final String name;
    private final boolean subregion;

    protected Region(String name, boolean subregion) {
        this.name = name;
        this.subregion = subregion;
    }

    public String getName() {
        return name;
    }

    public boolean isSubregion() {
        return subregion;
    }

    @Override
    public String toString() {
        return name;
    }
}
