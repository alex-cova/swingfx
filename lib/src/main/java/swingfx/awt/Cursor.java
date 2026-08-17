package swingfx.awt;

import java.io.Serializable;
import java.util.Objects;

/**
 * A class to encapsulate the bitmap representation of the mouse cursor.
 */
public class Cursor implements Serializable {
    public static final int DEFAULT_CURSOR = 0;
    public static final int CROSSHAIR_CURSOR = 1;
    public static final int TEXT_CURSOR = 2;
    public static final int WAIT_CURSOR = 3;
    public static final int SW_RESIZE_CURSOR = 4;
    public static final int SE_RESIZE_CURSOR = 5;
    public static final int NW_RESIZE_CURSOR = 6;
    public static final int NE_RESIZE_CURSOR = 7;
    public static final int N_RESIZE_CURSOR = 8;
    public static final int S_RESIZE_CURSOR = 9;
    public static final int W_RESIZE_CURSOR = 10;
    public static final int E_RESIZE_CURSOR = 11;
    public static final int HAND_CURSOR = 12;
    public static final int MOVE_CURSOR = 13;
    public static final int CUSTOM_CURSOR = -1;

    private static final Cursor[] predefined = new Cursor[14];
    static {
        for (int i = 0; i < predefined.length; i++) {
            predefined[i] = new Cursor(i);
        }
    }

    protected final int type;
    protected final String name;

    public Cursor(int type) {
        if (type < DEFAULT_CURSOR || type > MOVE_CURSOR) {
            throw new IllegalArgumentException("illegal type " + type);
        }
        this.type = type;
        this.name = switch (type) {
            case DEFAULT_CURSOR -> "Default Cursor";
            case CROSSHAIR_CURSOR -> "Crosshair Cursor";
            case TEXT_CURSOR -> "Text Cursor";
            case WAIT_CURSOR -> "Wait Cursor";
            case SW_RESIZE_CURSOR -> "Southwest Resize Cursor";
            case SE_RESIZE_CURSOR -> "Southeast Resize Cursor";
            case NW_RESIZE_CURSOR -> "Northwest Resize Cursor";
            case NE_RESIZE_CURSOR -> "Northeast Resize Cursor";
            case N_RESIZE_CURSOR -> "North Resize Cursor";
            case S_RESIZE_CURSOR -> "South Resize Cursor";
            case W_RESIZE_CURSOR -> "West Resize Cursor";
            case E_RESIZE_CURSOR -> "East Resize Cursor";
            case HAND_CURSOR -> "Hand Cursor";
            case MOVE_CURSOR -> "Move Cursor";
            default -> "Custom Cursor";
        };
    }

    protected Cursor(String name) {
        this.type = CUSTOM_CURSOR;
        this.name = name;
    }

    public static Cursor getPredefinedCursor(int type) {
        if (type < DEFAULT_CURSOR || type > MOVE_CURSOR) {
            throw new IllegalArgumentException("illegal type " + type);
        }
        return predefined[type];
    }

    public static Cursor getDefaultCursor() {
        return getPredefinedCursor(DEFAULT_CURSOR);
    }

    public int getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public javafx.scene.Cursor toFxCursor() {
        return switch (type) {
            case CROSSHAIR_CURSOR -> javafx.scene.Cursor.CROSSHAIR;
            case TEXT_CURSOR -> javafx.scene.Cursor.TEXT;
            case WAIT_CURSOR -> javafx.scene.Cursor.WAIT;
            case SW_RESIZE_CURSOR -> javafx.scene.Cursor.SW_RESIZE;
            case SE_RESIZE_CURSOR -> javafx.scene.Cursor.SE_RESIZE;
            case NW_RESIZE_CURSOR -> javafx.scene.Cursor.NW_RESIZE;
            case NE_RESIZE_CURSOR -> javafx.scene.Cursor.NE_RESIZE;
            case N_RESIZE_CURSOR -> javafx.scene.Cursor.N_RESIZE;
            case S_RESIZE_CURSOR -> javafx.scene.Cursor.S_RESIZE;
            case W_RESIZE_CURSOR -> javafx.scene.Cursor.W_RESIZE;
            case E_RESIZE_CURSOR -> javafx.scene.Cursor.E_RESIZE;
            case HAND_CURSOR -> javafx.scene.Cursor.HAND;
            case MOVE_CURSOR -> javafx.scene.Cursor.MOVE;
            default -> javafx.scene.Cursor.DEFAULT;
        };
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Cursor c) {
            return type == c.type && Objects.equals(name, c.name);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, name);
    }

    @Override
    public String toString() {
        return getClass().getName() + "[" + getName() + "]";
    }
}
