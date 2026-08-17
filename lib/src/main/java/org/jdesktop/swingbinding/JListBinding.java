package org.jdesktop.swingbinding;

import org.jdesktop.beansbinding.*;
import org.jdesktop.observablecollections.ObservableList;
import org.jdesktop.observablecollections.ObservableListListener;

import java.util.List;

/**
 * A binding that connects an {@link ObservableList} of elements to a JList,
 * optionally using an EL detail binding to control display text.
 *
 * @param <E>  the element type in the source list
 * @param <SS> the source object type that holds the list property
 */
public class JListBinding<E, SS> extends AutoBinding<SS, List<E>, Object, List> {

    private Property<E, ?> detailBinding;
    private Object jList;
    private ObservableListListener listListener;
    private List<E> currentList;

    @SuppressWarnings("unchecked")
    public JListBinding(AutoBinding.UpdateStrategy strategy, SS source,
                        Property<SS, List<E>> sourceProperty, Object jList, String name) {
        super(strategy, source, (Property) sourceProperty, jList, (Property) BeanProperty.create("model"), name);
        this.jList = jList;
    }

    /**
     * Sets the detail binding property that controls what is displayed for each element.
     *
     * @param detailProperty the EL property to evaluate against each element for display
     */
    public void setDetailBinding(Property<E, ?> detailProperty) {
        this.detailBinding = detailProperty;
    }

    public Property<E, ?> getDetailBinding() {
        return detailBinding;
    }

    @Override
    public void bind() {
        populateList();
        observeList();
    }

    @Override
    public void unbind() {
        unobserveList();
    }

    @SuppressWarnings("unchecked")
    private void populateList() {
        List<E> list = getSourceProperty().getValue(getSource());
        this.currentList = list;

        if (jList == null || list == null) return;

        try {
            // Create a DefaultListModel and populate it
            Class<?> dlmClass;
            try {
                dlmClass = Class.forName("swingfx.swing.DefaultListModel");
            } catch (ClassNotFoundException e) {
                dlmClass = Class.forName("javax.swing.DefaultListModel");
            }

            Object model = dlmClass.getDeclaredConstructor().newInstance();
            java.lang.reflect.Method addElement = dlmClass.getMethod("addElement", Object.class);

            for (E element : list) {
                Object displayValue = getDisplayValue(element);
                addElement.invoke(model, displayValue);
            }

            // Set model on the JList
            java.lang.reflect.Method setModel = findSetModelMethod(jList.getClass());
            if (setModel != null) {
                setModel.invoke(jList, model);
            }
        } catch (Exception e) {
            // Silently fail
        }
    }

    private Object getDisplayValue(E element) {
        if (detailBinding != null && element != null) {
            try {
                if (detailBinding.isReadable(element)) {
                    return detailBinding.getValue(element);
                }
            } catch (Exception e) {
                // fall through
            }
        }
        return element != null ? element.toString() : "";
    }

    private java.lang.reflect.Method findSetModelMethod(Class<?> clazz) {
        for (java.lang.reflect.Method m : clazz.getMethods()) {
            if (m.getName().equals("setModel") && m.getParameterCount() == 1) {
                return m;
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private void observeList() {
        List<E> list = currentList;
        if (list instanceof ObservableList) {
            listListener = new ObservableListListener() {
                @Override
                public void listElementsAdded(ObservableList oList, int index, int length) {
                    populateList();
                }

                @Override
                public void listElementsRemoved(ObservableList oList, int index, java.util.List oldElements) {
                    populateList();
                }

                @Override
                public void listElementReplaced(ObservableList oList, int index, Object oldElement) {
                    populateList();
                }

                @Override
                public void listElementPropertyChanged(ObservableList oList, int index) {
                    populateList();
                }
            };
            ((ObservableList<E>) list).addObservableListListener(listListener);
        }
    }

    @SuppressWarnings("unchecked")
    private void unobserveList() {
        if (currentList instanceof ObservableList && listListener != null) {
            ((ObservableList<E>) currentList).removeObservableListListener(listListener);
            listListener = null;
        }
    }
}
