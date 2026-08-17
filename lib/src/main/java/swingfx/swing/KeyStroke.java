package swingfx.swing;

import swingfx.awt.event.InputEvent;
import swingfx.awt.event.KeyEvent;
import java.io.Serializable;
import java.util.Objects;
import java.util.StringTokenizer;

/**
 * A KeyStroke represents a key action on the keyboard, or equivalent input device.
 */
public class KeyStroke implements Serializable {
    private final char keyChar;
    private final int keyCode;
    private final int modifiers;
    private final boolean onKeyRelease;

    private KeyStroke(char keyChar, int keyCode, int modifiers, boolean onKeyRelease) {
        this.keyChar = keyChar;
        this.keyCode = keyCode;
        this.modifiers = modifiers;
        this.onKeyRelease = onKeyRelease;
    }

    public static KeyStroke getKeyStroke(char keyChar) {
        return new KeyStroke(keyChar, KeyEvent.VK_UNDEFINED, 0, false);
    }

    public static KeyStroke getKeyStroke(int keyCode, int modifiers, boolean onKeyRelease) {
        return new KeyStroke(KeyEvent.CHAR_UNDEFINED, keyCode, modifiers, onKeyRelease);
    }

    public static KeyStroke getKeyStroke(int keyCode, int modifiers) {
        return getKeyStroke(keyCode, modifiers, false);
    }

    public static KeyStroke getKeyStrokeForEvent(KeyEvent anEvent) {
        if (anEvent.getID() == KeyEvent.KEY_TYPED) {
            return getKeyStroke(anEvent.getKeyChar());
        }
        return getKeyStroke(anEvent.getKeyCode(), anEvent.getModifiersEx(), (anEvent.getID() == KeyEvent.KEY_RELEASED));
    }

    public static KeyStroke getKeyStroke(String s) {
        if (s == null) return null;
        StringTokenizer st = new StringTokenizer(s, " ");
        int mask = 0;
        boolean released = false;
        int code = KeyEvent.VK_UNDEFINED;
        char typedChar = KeyEvent.CHAR_UNDEFINED;

        while (st.hasMoreTokens()) {
            String token = st.nextToken();
            String upper = token.toUpperCase();
            if (upper.equals("CTRL") || upper.equals("CONTROL")) {
                mask |= InputEvent.CTRL_DOWN_MASK;
            } else if (upper.equals("ALT")) {
                mask |= InputEvent.ALT_DOWN_MASK;
            } else if (upper.equals("SHIFT")) {
                mask |= InputEvent.SHIFT_DOWN_MASK;
            } else if (upper.equals("META")) {
                mask |= InputEvent.META_DOWN_MASK;
            } else if (upper.equals("RELEASED")) {
                released = true;
            } else if (upper.equals("TYPED")) {
                if (st.hasMoreTokens()) {
                    typedChar = st.nextToken().charAt(0);
                }
            } else {
                // Key name
                if (token.length() == 1) {
                    char ch = token.charAt(0);
                    if (ch >= 'a' && ch <= 'z') ch = Character.toUpperCase(ch);
                    code = (int) ch;
                } else {
                    try {
                        code = KeyEvent.class.getField("VK_" + upper).getInt(null);
                    } catch (Exception e) {
                        code = KeyEvent.VK_UNDEFINED;
                    }
                }
            }
        }
        return new KeyStroke(typedChar, code, mask, released);
    }

    public char getKeyChar() { return keyChar; }
    public int getKeyCode() { return keyCode; }
    public int getModifiers() { return modifiers; }
    public boolean isOnKeyRelease() { return onKeyRelease; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o instanceof KeyStroke ks) {
            return keyChar == ks.keyChar && keyCode == ks.keyCode &&
                    modifiers == ks.modifiers && onKeyRelease == ks.onKeyRelease;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(keyChar, keyCode, modifiers, onKeyRelease);
    }

    @Override
    public String toString() {
        StringBuilder buf = new StringBuilder();
        if (modifiers > 0) {
            buf.append(InputEvent.getModifiersExText(modifiers)).append(" ");
        }
        if (keyCode != KeyEvent.VK_UNDEFINED) {
            buf.append(KeyEvent.getKeyText(keyCode));
        } else if (keyChar != KeyEvent.CHAR_UNDEFINED) {
            buf.append("'").append(keyChar).append("'");
        }
        return buf.toString();
    }
}
