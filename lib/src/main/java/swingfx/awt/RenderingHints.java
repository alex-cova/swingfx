package swingfx.awt;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * The RenderingHints class defines and manages collections of keys and associated values which allow
 * an application to provide input to the choice of algorithms used by other classes.
 */
public class RenderingHints implements Map<Object, Object>, Cloneable {

    public abstract static class Key {
        private final int privatekey;
        protected Key(int privatekey) {
            this.privatekey = privatekey;
        }
        public abstract boolean isCompatibleValue(Object val);
        protected final int intKey() { return privatekey; }
        @Override public final int hashCode() { return System.identityHashCode(this); }
        @Override public final boolean equals(Object o) { return this == o; }
    }

    private static class HintKey extends Key {
        HintKey(int privatekey) { super(privatekey); }
        @Override public boolean isCompatibleValue(Object val) { return true; }
    }

    public static final Key KEY_ANTIALIASING = new HintKey(1);
    public static final Object VALUE_ANTIALIAS_ON = "ANTIALIAS_ON";
    public static final Object VALUE_ANTIALIAS_OFF = "ANTIALIAS_OFF";
    public static final Object VALUE_ANTIALIAS_DEFAULT = "ANTIALIAS_DEFAULT";

    public static final Key KEY_TEXT_ANTIALIASING = new HintKey(2);
    public static final Object VALUE_TEXT_ANTIALIAS_ON = "TEXT_ANTIALIAS_ON";
    public static final Object VALUE_TEXT_ANTIALIAS_OFF = "TEXT_ANTIALIAS_OFF";
    public static final Object VALUE_TEXT_ANTIALIAS_DEFAULT = "TEXT_ANTIALIAS_DEFAULT";
    public static final Object VALUE_TEXT_ANTIALIAS_GASP = "TEXT_ANTIALIAS_GASP";

    public static final Key KEY_RENDERING = new HintKey(3);
    public static final Object VALUE_RENDER_SPEED = "RENDER_SPEED";
    public static final Object VALUE_RENDER_QUALITY = "RENDER_QUALITY";
    public static final Object VALUE_RENDER_DEFAULT = "RENDER_DEFAULT";

    public static final Key KEY_INTERPOLATION = new HintKey(4);
    public static final Object VALUE_INTERPOLATION_NEAREST_NEIGHBOR = "NEAREST_NEIGHBOR";
    public static final Object VALUE_INTERPOLATION_BILINEAR = "BILINEAR";
    public static final Object VALUE_INTERPOLATION_BICUBIC = "BICUBIC";

    public static final Key KEY_ALPHA_INTERPOLATION = new HintKey(5);
    public static final Object VALUE_ALPHA_INTERPOLATION_QUALITY = "ALPHA_INTERPOLATION_QUALITY";
    public static final Object VALUE_ALPHA_INTERPOLATION_SPEED = "ALPHA_INTERPOLATION_SPEED";
    public static final Object VALUE_ALPHA_INTERPOLATION_DEFAULT = "ALPHA_INTERPOLATION_DEFAULT";

    public static final Key KEY_COLOR_RENDERING = new HintKey(6);
    public static final Object VALUE_COLOR_RENDER_QUALITY = "COLOR_RENDER_QUALITY";
    public static final Object VALUE_COLOR_RENDER_SPEED = "COLOR_RENDER_SPEED";
    public static final Object VALUE_COLOR_RENDER_DEFAULT = "COLOR_RENDER_DEFAULT";

    public static final Key KEY_DITHERING = new HintKey(7);
    public static final Object VALUE_DITHER_ENABLE = "DITHER_ENABLE";
    public static final Object VALUE_DITHER_DISABLE = "DITHER_DISABLE";
    public static final Object VALUE_DITHER_DEFAULT = "DITHER_DEFAULT";

    public static final Key KEY_FRACTIONALMETRICS = new HintKey(8);
    public static final Object VALUE_FRACTIONALMETRICS_ON = "FRACTIONALMETRICS_ON";
    public static final Object VALUE_FRACTIONALMETRICS_OFF = "FRACTIONALMETRICS_OFF";
    public static final Object VALUE_FRACTIONALMETRICS_DEFAULT = "FRACTIONALMETRICS_DEFAULT";

    public static final Key KEY_STROKE_CONTROL = new HintKey(9);
    public static final Object VALUE_STROKE_NORMALIZE = "STROKE_NORMALIZE";
    public static final Object VALUE_STROKE_PURE = "STROKE_PURE";
    public static final Object VALUE_STROKE_DEFAULT = "STROKE_DEFAULT";

    private final HashMap<Object, Object> hintMap = new HashMap<>();

    public RenderingHints(Map<Key, ?> init) {
        if (init != null) {
            hintMap.putAll(init);
        }
    }

    public RenderingHints(Key key, Object value) {
        put(key, value);
    }

    @Override public int size() { return hintMap.size(); }
    @Override public boolean isEmpty() { return hintMap.isEmpty(); }
    @Override public boolean containsKey(Object key) { return hintMap.containsKey(key); }
    @Override public boolean containsValue(Object value) { return hintMap.containsValue(value); }
    @Override public Object get(Object key) { return hintMap.get(key); }
    @Override public Object put(Object key, Object value) { return hintMap.put(key, value); }
    public void add(RenderingHints hints) { hintMap.putAll(hints.hintMap); }
    @Override public Object remove(Object key) { return hintMap.remove(key); }
    @Override public void putAll(Map<?, ?> t) { hintMap.putAll(t); }
    @Override public void clear() { hintMap.clear(); }
    @Override public Set<Object> keySet() { return hintMap.keySet(); }
    @Override public Collection<Object> values() { return hintMap.values(); }
    @Override public Set<Map.Entry<Object, Object>> entrySet() { return hintMap.entrySet(); }
    @Override public boolean equals(Object o) { return (o instanceof RenderingHints rh) && hintMap.equals(rh.hintMap); }
    @Override public int hashCode() { return hintMap.hashCode(); }
    @Override public Object clone() {
        RenderingHints rh = new RenderingHints(null);
        rh.hintMap.putAll(this.hintMap);
        return rh;
    }
}
