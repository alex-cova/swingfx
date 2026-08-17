package org.jdesktop.swingbinding;

import org.jdesktop.beansbinding.AutoBinding;
import org.jdesktop.beansbinding.Property;

import java.util.List;

/**
 * Factory class for creating Swing component bindings.
 * Provides methods for binding observable lists to JTable, JList, and JComboBox components.
 */
public final class SwingBindings {

    private SwingBindings() {
    }

    /**
     * Creates a JTableBinding that connects a list property to a JTable.
     *
     * @param <E>            the element type
     * @param <SS>           the source object type
     * @param strategy       the update strategy
     * @param source         the source object containing the list
     * @param sourceProperty the property that returns the list from the source
     * @param table          the target JTable
     * @return a new JTableBinding
     */
    @SuppressWarnings("unchecked")
    public static <E, SS> JTableBinding<E, SS> createJTableBinding(
            AutoBinding.UpdateStrategy strategy,
            SS source,
            Property<SS, List<E>> sourceProperty,
            Object table) {
        return new JTableBinding<>(strategy, source, sourceProperty, table, null);
    }

    /**
     * Creates a JTableBinding with a name.
     */
    @SuppressWarnings("unchecked")
    public static <E, SS> JTableBinding<E, SS> createJTableBinding(
            AutoBinding.UpdateStrategy strategy,
            SS source,
            Property<SS, List<E>> sourceProperty,
            Object table,
            String name) {
        return new JTableBinding<>(strategy, source, sourceProperty, table, name);
    }

    /**
     * Creates a JListBinding that connects a list property to a JList.
     *
     * @param <E>            the element type
     * @param <SS>           the source object type
     * @param strategy       the update strategy
     * @param source         the source object containing the list
     * @param sourceProperty the property that returns the list from the source
     * @param jList          the target JList
     * @return a new JListBinding
     */
    @SuppressWarnings("unchecked")
    public static <E, SS> JListBinding<E, SS> createJListBinding(
            AutoBinding.UpdateStrategy strategy,
            SS source,
            Property<SS, List<E>> sourceProperty,
            Object jList) {
        return new JListBinding<>(strategy, source, sourceProperty, jList, null);
    }

    /**
     * Creates a JListBinding with a name.
     */
    @SuppressWarnings("unchecked")
    public static <E, SS> JListBinding<E, SS> createJListBinding(
            AutoBinding.UpdateStrategy strategy,
            SS source,
            Property<SS, List<E>> sourceProperty,
            Object jList,
            String name) {
        return new JListBinding<>(strategy, source, sourceProperty, jList, name);
    }

    /**
     * Creates a JComboBoxBinding that connects a list property to a JComboBox.
     *
     * @param <E>            the element type
     * @param <SS>           the source object type
     * @param strategy       the update strategy
     * @param source         the source object containing the list
     * @param sourceProperty the property that returns the list from the source
     * @param comboBox       the target JComboBox
     * @return a new JComboBoxBinding
     */
    @SuppressWarnings("unchecked")
    public static <E, SS> JComboBoxBinding<E, SS> createJComboBoxBinding(
            AutoBinding.UpdateStrategy strategy,
            SS source,
            Property<SS, List<E>> sourceProperty,
            Object comboBox) {
        return new JComboBoxBinding<>(strategy, source, sourceProperty, comboBox, null);
    }

    /**
     * Creates a JComboBoxBinding with a name.
     */
    @SuppressWarnings("unchecked")
    public static <E, SS> JComboBoxBinding<E, SS> createJComboBoxBinding(
            AutoBinding.UpdateStrategy strategy,
            SS source,
            Property<SS, List<E>> sourceProperty,
            Object comboBox,
            String name) {
        return new JComboBoxBinding<>(strategy, source, sourceProperty, comboBox, name);
    }
}
