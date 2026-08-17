package org.jdesktop.swingbinding;

import org.jdesktop.beansbinding.*;
import org.jdesktop.observablecollections.ObservableList;
import org.jdesktop.observablecollections.ObservableListListener;

import java.util.List;

/**
 * A binding that connects an {@link ObservableList} of elements to a JComboBox.
 *
 * @param <E>  the element type in the source list
 * @param <SS> the source object type that holds the list property
 */
public class JComboBoxBinding<E, SS> extends AutoBinding<SS, List<E>, Object, List> {

    private Object comboBox;
    private ObservableListListener listListener;
    private List<E> currentList;

    @SuppressWarnings("unchecked")
    public JComboBoxBinding(AutoBinding.UpdateStrategy strategy, SS source,
                            Property<SS, List<E>> sourceProperty, Object comboBox, String name) {
        super(strategy, source, (Property) sourceProperty, comboBox, (Property) BeanProperty.create("model"), name);
        this.comboBox = comboBox;
    }

    @Override
    public void bind() {
        populateComboBox();
        observeList();
    }

    @Override
    public void unbind() {
        unobserveList();
    }

    @SuppressWarnings("unchecked")
    private void populateComboBox() {
        List<E> list = getSourceProperty().getValue(getSource());
        this.currentList = list;

        if (comboBox == null || list == null) return;

        try {
            // Create a DefaultComboBoxModel and populate it
            Class<?> dcbmClass;
            try {
                dcbmClass = Class.forName("swingfx.swing.DefaultComboBoxModel");
            } catch (ClassNotFoundException e) {
                dcbmClass = Class.forName("javax.swing.DefaultComboBoxModel");
            }

            Object[] items = list.toArray();
            Object model = dcbmClass.getConstructor(Object[].class).newInstance((Object) items);

            // Set model on the JComboBox
            java.lang.reflect.Method setModel = findSetModelMethod(comboBox.getClass());
            if (setModel != null) {
                setModel.invoke(comboBox, model);
            }
        } catch (Exception e) {
            // Silently fail
        }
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
                    populateComboBox();
                }

                @Override
                public void listElementsRemoved(ObservableList oList, int index, java.util.List oldElements) {
                    populateComboBox();
                }

                @Override
                public void listElementReplaced(ObservableList oList, int index, Object oldElement) {
                    populateComboBox();
                }

                @Override
                public void listElementPropertyChanged(ObservableList oList, int index) {
                    populateComboBox();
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
