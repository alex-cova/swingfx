package swingfx.swing;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A simple implementation of SpinnerModel whose values are defined by an array or a List.
 */
public class SpinnerListModel extends AbstractSpinnerModel implements Serializable {
    private List<?> list;
    private int index;

    public SpinnerListModel(List<?> values) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("SpinnerListModel(List) values must be non-null and non-empty");
        }
        this.list = values;
        this.index = 0;
    }

    public SpinnerListModel(Object[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("SpinnerListModel(Object[]) values must be non-null and non-empty");
        }
        this.list = Arrays.asList(values);
        this.index = 0;
    }

    public SpinnerListModel() {
        this(new Object[]{"empty"});
    }

    public List<?> getList() { return list; }

    public void setList(List<?> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("invalid list");
        }
        if (!list.equals(this.list)) {
            this.list = list;
            this.index = 0;
            fireStateChanged();
        }
    }

    @Override
    public Object getValue() {
        return list.get(index);
    }

    @Override
    public void setValue(Object elt) {
        int i = list.indexOf(elt);
        if (i < 0) {
            throw new IllegalArgumentException("invalid element");
        }
        if (i != index) {
            index = i;
            fireStateChanged();
        }
    }

    @Override
    public Object getNextValue() {
        return (index >= (list.size() - 1)) ? null : list.get(index + 1);
    }

    @Override
    public Object getPreviousValue() {
        return (index <= 0) ? null : list.get(index - 1);
    }
}
