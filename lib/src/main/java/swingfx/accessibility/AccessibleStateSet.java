package swingfx.accessibility;

import java.util.HashSet;
import java.util.Set;

/**
 * Class AccessibleStateSet determines a component's state set.
 */
public class AccessibleStateSet {

    protected Set<AccessibleState> states = new HashSet<>();

    public AccessibleStateSet() {}

    public AccessibleStateSet(AccessibleState[] states) {
        if (states != null) {
            for (AccessibleState s : states) {
                if (s != null) this.states.add(s);
            }
        }
    }

    public boolean add(AccessibleState state) {
        return state != null && states.add(state);
    }

    public void addAll(AccessibleState[] states) {
        if (states != null) {
            for (AccessibleState s : states) {
                if (s != null) this.states.add(s);
            }
        }
    }

    public boolean remove(AccessibleState state) {
        return states.remove(state);
    }

    public void clear() {
        states.clear();
    }

    public boolean contains(AccessibleState state) {
        return states.contains(state);
    }

    public AccessibleState[] toArray() {
        return states.toArray(new AccessibleState[0]);
    }

    @Override
    public String toString() {
        return states.toString();
    }
}
