package org.example;

import org.jdesktop.beansbinding.*;
import org.jdesktop.beansbinding.Binding.SyncFailure;
import org.jdesktop.beansbinding.Binding.SyncFailureType;
import org.jdesktop.observablecollections.ObservableCollections;
import org.jdesktop.observablecollections.ObservableList;
import org.jdesktop.observablecollections.ObservableListListener;
import org.jdesktop.swingbinding.JTableBinding;
import org.jdesktop.swingbinding.SwingBindings;
import org.jdesktop.swingx.VerticalLayout;
import org.jdesktop.swingx.StackLayout;

import org.junit.jupiter.api.Test;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests that mimic real SModulos binding patterns.
 * Verifies the drop-in replacement of org.jdesktop.beansbinding,
 * org.jdesktop.swingbinding, org.jdesktop.observablecollections,
 * and org.jdesktop.swingx libraries.
 */
class SwingFxDropInDemoAppTest {

    // ============================================================
    // Test beans that mimic SModulos patterns
    // ============================================================

    /**
     * A mock paginated controller with PropertyChangeSupport — mimics
     * an AbstractFacadePaginado-style pattern.
     */
    public static class MockPaginado {
        private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
        private int pagina = 0;
        private int maxPag = 0;
        private int maxRes = 0;
        private int tamPag = 20;
        private String busqueda = "";
        private List<?> listaElementos = new ArrayList<>();

        public int getPagina() { return pagina; }
        public void setPagina(int pagina) {
            int old = this.pagina;
            this.pagina = pagina;
            pcs.firePropertyChange("pagina", old, pagina);
        }

        public int getMaxPag() { return maxPag; }
        public void setMaxPag(int maxPag) {
            int old = this.maxPag;
            this.maxPag = maxPag;
            pcs.firePropertyChange("maxPag", old, maxPag);
        }

        public int getMaxRes() { return maxRes; }
        public void setMaxRes(int maxRes) {
            int old = this.maxRes;
            this.maxRes = maxRes;
            pcs.firePropertyChange("maxRes", old, maxRes);
        }

        public int getTamPag() { return tamPag; }
        public void setTamPag(int tamPag) {
            int old = this.tamPag;
            this.tamPag = tamPag;
            pcs.firePropertyChange("tamPag", old, tamPag);
        }

        public String getBusqueda() { return busqueda; }
        public void setBusqueda(String busqueda) {
            String old = this.busqueda;
            this.busqueda = busqueda;
            pcs.firePropertyChange("busqueda", old, busqueda);
        }

        public List<?> getListaElementos() { return listaElementos; }
        public void setListaElementos(List<?> lista) {
            List<?> old = this.listaElementos;
            this.listaElementos = lista;
            pcs.firePropertyChange("listaElementos", old, lista);
        }

        public void addPropertyChangeListener(PropertyChangeListener listener) {
            pcs.addPropertyChangeListener(listener);
        }
        public void removePropertyChangeListener(PropertyChangeListener listener) {
            pcs.removePropertyChangeListener(listener);
        }
    }

    /**
     * Holds a reference to a MockPaginado — mimics how the JPagePanel
     * source bean has a "paginado" property evaluated via EL.
     */
    public static class PagePanelSource {
        private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
        private MockPaginado paginado;

        public MockPaginado getPaginado() { return paginado; }
        public void setPaginado(MockPaginado paginado) {
            MockPaginado old = this.paginado;
            this.paginado = paginado;
            pcs.firePropertyChange("paginado", old, paginado);
        }

        public void addPropertyChangeListener(PropertyChangeListener listener) {
            pcs.addPropertyChangeListener(listener);
        }
        public void removePropertyChangeListener(PropertyChangeListener listener) {
            pcs.removePropertyChangeListener(listener);
        }
    }

    /**
     * Mock target with a text and enabled property — mimics JTextField/JButton.
     */
    public static class MockTarget {
        private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
        private String text = "";
        private boolean enabled = true;
        private boolean editable = true;
        private boolean selected = false;

        public String getText() { return text; }
        public void setText(String text) {
            String old = this.text;
            this.text = text;
            pcs.firePropertyChange("text", old, text);
        }

        public boolean isEnabled() { return enabled; }
        public void setEnabled(boolean enabled) {
            boolean old = this.enabled;
            this.enabled = enabled;
            pcs.firePropertyChange("enabled", old, enabled);
        }

        public boolean isEditable() { return editable; }
        public void setEditable(boolean editable) {
            boolean old = this.editable;
            this.editable = editable;
            pcs.firePropertyChange("editable", old, editable);
        }

        public boolean isSelected() { return selected; }
        public void setSelected(boolean selected) {
            boolean old = this.selected;
            this.selected = selected;
            pcs.firePropertyChange("selected", old, selected);
        }

        public void addPropertyChangeListener(PropertyChangeListener listener) {
            pcs.addPropertyChangeListener(listener);
        }
        public void removePropertyChangeListener(PropertyChangeListener listener) {
            pcs.removePropertyChangeListener(listener);
        }
    }

    /**
     * A bean for table binding tests — mimics article/product entities.
     */
    public static class Articulo {
        private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
        private String clave;
        private String descripcion;
        private double precio1;
        private Unidad unidad1;

        public Articulo() {}
        public Articulo(String clave, String descripcion, double precio1) {
            this.clave = clave;
            this.descripcion = descripcion;
            this.precio1 = precio1;
        }

        public String getClave() { return clave; }
        public void setClave(String clave) { this.clave = clave; pcs.firePropertyChange("clave", null, clave); }
        public String getDescripcion() { return descripcion; }
        public void setDescripcion(String descripcion) { this.descripcion = descripcion; pcs.firePropertyChange("descripcion", null, descripcion); }
        public double getPrecio1() { return precio1; }
        public void setPrecio1(double precio1) { this.precio1 = precio1; pcs.firePropertyChange("precio1", null, precio1); }
        public Unidad getUnidad1() { return unidad1; }
        public void setUnidad1(Unidad unidad1) { this.unidad1 = unidad1; pcs.firePropertyChange("unidad1", null, unidad1); }

        public void addPropertyChangeListener(PropertyChangeListener listener) { pcs.addPropertyChangeListener(listener); }
        public void removePropertyChangeListener(PropertyChangeListener listener) { pcs.removePropertyChangeListener(listener); }
    }

    public static class Unidad {
        private String nombre;
        public Unidad(String nombre) { this.nombre = nombre; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
    }

    // ============================================================
    // Test 1: BeanProperty basic read/write
    // ============================================================

    @Test
    void testBeanPropertyReadWrite() {
        MockTarget target = new MockTarget();
        target.setText("hello");

        BeanProperty<MockTarget, String> textProp = BeanProperty.create("text");

        // Read
        assertEquals("hello", textProp.getValue(target));
        assertTrue(textProp.isReadable(target));
        assertTrue(textProp.isWriteable(target));

        // Write
        textProp.setValue(target, "world");
        assertEquals("world", target.getText());
    }

    // ============================================================
    // Test 2: BeanProperty nested path (like "paginado.pagina")
    // ============================================================

    @Test
    void testBeanPropertyNestedPath() {
        PagePanelSource source = new PagePanelSource();
        MockPaginado paginado = new MockPaginado();
        paginado.setPagina(5);
        source.setPaginado(paginado);

        BeanProperty<PagePanelSource, Object> nestedProp = BeanProperty.create("paginado.pagina");

        assertEquals(5, nestedProp.getValue(source));
        assertTrue(nestedProp.isReadable(source));
    }

    // ============================================================
    // Test 3: ELProperty simple expression
    // ============================================================

    @Test
    void testELPropertySimple() {
        MockPaginado paginado = new MockPaginado();
        paginado.setPagina(3);
        paginado.setMaxPag(10);

        ELProperty<MockPaginado, Object> pagProp = ELProperty.create("${pagina}");
        assertEquals(3, pagProp.getValue(paginado));
    }

    // ============================================================
    // Test 4: ELProperty comparison expression (like "${paginado.pagina > 1}")
    // ============================================================

    @Test
    void testELPropertyComparison() {
        PagePanelSource source = new PagePanelSource();
        MockPaginado paginado = new MockPaginado();
        paginado.setPagina(5);
        paginado.setMaxPag(10);
        source.setPaginado(paginado);

        ELProperty<PagePanelSource, Object> expr = ELProperty.create("${paginado.pagina > 1}");
        Object result = expr.getValue(source);
        assertEquals(Boolean.TRUE, result);

        // Change pagina to 1
        paginado.setPagina(1);
        source.setPaginado(paginado); // trigger change
        // Re-read with fresh paginado
        ELProperty<PagePanelSource, Object> expr2 = ELProperty.create("${paginado.pagina > 1}");
        assertNotEquals(Boolean.TRUE, expr2.getValue(source));
    }

    // ============================================================
    // Test 5: ELProperty with nested property and ternary
    // ============================================================

    @Test
    void testELPropertyTernary() {
        MockPaginado paginado = new MockPaginado();
        paginado.setMaxPag(0);

        ELProperty<MockPaginado, Object> expr = ELProperty.create("${maxPag == 0 ? 'None' : maxPag}");
        Object result = expr.getValue(paginado);
        assertEquals("None", result);

        paginado.setMaxPag(5);
        result = ELProperty.create("${maxPag == 0 ? 'None' : maxPag}").getValue(paginado);
        assertEquals(5, result);
    }

    // ============================================================
    // Test 6: Converter (Integer <-> String)
    // ============================================================

    @Test
    void testConverter() {
        Converter<Object, String> intToString = new Converter<>() {
            @Override
            public String convertForward(Object value) {
                return value != null ? value.toString() : "0";
            }

            @Override
            public Object convertReverse(String value) {
                try {
                    return Integer.parseInt(value);
                } catch (NumberFormatException e) {
                    return 0;
                }
            }
        };

        assertEquals("42", intToString.convertForward(42));
        assertEquals(42, intToString.convertReverse("42"));
        assertEquals(0, intToString.convertReverse("notanumber"));
    }

    // ============================================================
    // Test 7: Validator with failure Result
    // ============================================================

    @Test
    void testValidator() {
        Validator<Object> pageValidator = new Validator<>() {
            @Override
            public Result validate(Object value) {
                if (value instanceof Integer i) {
                    if (i < 1 || i > 100) {
                        return new Result(null, "Página debe estar entre 1 y 100");
                    }
                }
                return null; // valid
            }
        };

        assertNull(pageValidator.validate(5));
        assertNull(pageValidator.validate(100));
        assertNotNull(pageValidator.validate(0));
        assertEquals("Página debe estar entre 1 y 100", pageValidator.validate(200).getDescription());
    }

    // ============================================================
    // Test 8: Full binding — Bindings.createAutoBinding with ELProperty and BeanProperty
    // ============================================================

    @Test
    void testAutoBindingELToBeanProperty() {
        MockPaginado source = new MockPaginado();
        source.setPagina(3);
        source.setMaxPag(10);

        MockTarget target = new MockTarget();

        // Mimic: Bindings.createAutoBinding(READ_WRITE, source, ELProperty.create("${pagina}"), target, BeanProperty.create("text"))
        Binding binding = org.jdesktop.beansbinding.Bindings.createAutoBinding(
                AutoBinding.UpdateStrategy.READ_WRITE,
                source,
                org.jdesktop.beansbinding.ELProperty.create("${pagina}"),
                target,
                org.jdesktop.beansbinding.BeanProperty.create("text")
        );
        binding.bind();

        // After bind, target should have the source value
        assertEquals("3", target.getText().toString().trim().isEmpty() ? "" : target.getText());
    }

    // ============================================================
    // Test 9: BindingGroup with AbstractBindingListener and validation failure
    // ============================================================

    @Test
    void testBindingGroupWithValidationFailure() {
        MockPaginado source = new MockPaginado();
        source.setPagina(5);
        source.setMaxPag(10);

        MockTarget target = new MockTarget();

        AtomicBoolean syncFailed = new AtomicBoolean(false);
        AtomicReference<String> failDescription = new AtomicReference<>("");

        Validator<Object> validator = new Validator<>() {
            @Override
            public Result validate(Object value) {
                if (value instanceof Integer i && (i < 1 || i > 10)) {
                    return new Result(null, "Página fuera de rango");
                }
                return null;
            }
        };

        BindingGroup bindingGroup = new org.jdesktop.beansbinding.BindingGroup();

        Binding binding = org.jdesktop.beansbinding.Bindings.createAutoBinding(
                AutoBinding.UpdateStrategy.READ_WRITE,
                source,
                org.jdesktop.beansbinding.ELProperty.create("${pagina}"),
                target,
                org.jdesktop.beansbinding.BeanProperty.create("text")
        );
        binding.setValidator(validator);
        bindingGroup.addBinding(binding);

        bindingGroup.addBindingListener(new AbstractBindingListener() {
            @Override
            public void syncFailed(Binding binding, SyncFailure fail) {
                syncFailed.set(true);
                if (fail != null && fail.getType() == SyncFailureType.VALIDATION_FAILED) {
                    failDescription.set(fail.getValidationResult().getDescription());
                }
            }
        });

        bindingGroup.bind();

        // Valid pagina — should have synced without failure
        assertFalse(syncFailed.get());

        // Now set pagina to invalid value and refresh manually
        source.setPagina(99);
        // The binding auto-refreshes on property change
        // Check if sync failed was triggered
        assertTrue(syncFailed.get(), "Expected syncFailed to be triggered for invalid page value");
        assertEquals("Página fuera de rango", failDescription.get());
    }

    // ============================================================
    // Test 10: ObservableCollections.observableList — add/remove fires events
    // ============================================================

    @Test
    void testObservableListEvents() {
        List<String> backing = new ArrayList<>();
        List<String> observable = ObservableCollections.observableList(backing);

        AtomicInteger addedCount = new AtomicInteger(0);
        AtomicInteger removedCount = new AtomicInteger(0);

        ((ObservableList<String>) observable).addObservableListListener(new ObservableListListener() {
            @Override
            public void listElementsAdded(ObservableList list, int index, int length) {
                addedCount.addAndGet(length);
            }
            @Override
            public void listElementsRemoved(ObservableList list, int index, List oldElements) {
                removedCount.addAndGet(oldElements.size());
            }
            @Override
            public void listElementReplaced(ObservableList list, int index, Object oldElement) {}
            @Override
            public void listElementPropertyChanged(ObservableList list, int index) {}
        });

        observable.add("A");
        observable.add("B");
        observable.add("C");
        assertEquals(3, addedCount.get());

        observable.remove("B");
        assertEquals(1, removedCount.get());

        assertEquals(2, observable.size());
        assertEquals("A", observable.get(0));
        assertEquals("C", observable.get(1));
    }

    // ============================================================
    // Test 11: VerticalLayout basics
    // ============================================================

    @Test
    void testVerticalLayout() {
        VerticalLayout layout = new VerticalLayout();
        assertNotNull(layout);
        assertEquals(0, layout.getGap());

        VerticalLayout layoutWithGap = new VerticalLayout(5);
        assertEquals(5, layoutWithGap.getGap());
    }

    // ============================================================
    // Test 12: StackLayout basics
    // ============================================================

    @Test
    void testStackLayout() {
        StackLayout layout = new StackLayout();
        assertNotNull(layout);
        assertEquals(0.5f, layout.getLayoutAlignmentX(null));
        assertEquals(0.5f, layout.getLayoutAlignmentY(null));
    }

    // ============================================================
    // Test 13: Full SModulos pattern — binding page navigation
    // ============================================================

    @Test
    void testSModulosPageNavigationPattern() {
        // This mimics the JPagePanel.crearBindings() pattern from SModulos
        PagePanelSource panelSource = new PagePanelSource();
        MockPaginado paginado = new MockPaginado();
        paginado.setPagina(3);
        paginado.setMaxPag(10);
        panelSource.setPaginado(paginado);

        MockTarget bBack = new MockTarget();       // Back button
        MockTarget bNext = new MockTarget();       // Next button
        MockTarget tfPagSel = new MockTarget();    // Page text field
        MockTarget tfPagCount = new MockTarget();  // Page count display

        BindingGroup bindingGroup = new org.jdesktop.beansbinding.BindingGroup();

        // Binding 1: enable back button when pagina > 1
        Binding binding1 = org.jdesktop.beansbinding.Bindings.createAutoBinding(
                AutoBinding.UpdateStrategy.READ_WRITE,
                panelSource,
                org.jdesktop.beansbinding.ELProperty.create("${paginado.pagina > 1}"),
                bBack,
                org.jdesktop.beansbinding.BeanProperty.create("enabled")
        );
        bindingGroup.addBinding(binding1);

        // Binding 2: page number text
        Binding binding2 = org.jdesktop.beansbinding.Bindings.createAutoBinding(
                AutoBinding.UpdateStrategy.READ_WRITE,
                panelSource,
                org.jdesktop.beansbinding.ELProperty.create("${paginado.pagina}"),
                tfPagSel,
                org.jdesktop.beansbinding.BeanProperty.create("text")
        );
        binding2.setSourceNullValue("0");
        binding2.setSourceUnreadableValue("0");
        bindingGroup.addBinding(binding2);

        // Binding 3: editable when maxPag > 1
        Binding binding3 = org.jdesktop.beansbinding.Bindings.createAutoBinding(
                AutoBinding.UpdateStrategy.READ_WRITE,
                panelSource,
                org.jdesktop.beansbinding.ELProperty.create("${paginado.maxPag > 1}"),
                tfPagSel,
                org.jdesktop.beansbinding.BeanProperty.create("editable")
        );
        bindingGroup.addBinding(binding3);

        // Binding 4: page count display
        Binding binding4 = org.jdesktop.beansbinding.Bindings.createAutoBinding(
                AutoBinding.UpdateStrategy.READ_WRITE,
                panelSource,
                org.jdesktop.beansbinding.ELProperty.create("${paginado.maxPag}"),
                tfPagCount,
                org.jdesktop.beansbinding.BeanProperty.create("text")
        );
        binding4.setSourceNullValue("0");
        binding4.setSourceUnreadableValue("0");
        bindingGroup.addBinding(binding4);

        // Binding 5: next button enabled when pagina < maxPag
        Binding binding5 = org.jdesktop.beansbinding.Bindings.createAutoBinding(
                AutoBinding.UpdateStrategy.READ_WRITE,
                panelSource,
                org.jdesktop.beansbinding.ELProperty.create("${paginado.pagina < paginado.maxPag}"),
                bNext,
                org.jdesktop.beansbinding.BeanProperty.create("enabled")
        );
        bindingGroup.addBinding(binding5);

        // Bind all
        bindingGroup.bind();

        // Verify initial state: pagina=3, maxPag=10
        // bBack should be enabled (3 > 1 = true)
        assertTrue(bBack.isEnabled());
        // bNext should be enabled (3 < 10 = true)
        assertTrue(bNext.isEnabled());
        // tfPagSel text should be "3" (or 3 depending on conversion)
        assertNotNull(tfPagSel.getText());
        // tfPagSel should be editable (maxPag 10 > 1 = true)
        assertTrue(tfPagSel.isEditable());
    }

    // ============================================================
    // Test 14: ObservableCollections usage pattern — list used as typed field
    // ============================================================

    @Test
    void testObservableCollectionsPatternUsedAsList() {
        // This mimics the SModulos pattern:
        // private final List<T> listaElementos = ObservableCollections.observableList(new ArrayList<>());
        List<Articulo> listaElementos = ObservableCollections.observableList(new ArrayList<>());

        // Add items (mimics updateListaElementos)
        listaElementos.add(new Articulo("001", "Product A", 10.0));
        listaElementos.add(new Articulo("002", "Product B", 20.0));
        listaElementos.add(new Articulo("003", "Product C", 30.0));

        assertEquals(3, listaElementos.size());
        assertEquals("001", listaElementos.get(0).getClave());
        assertEquals("Product B", listaElementos.get(1).getDescripcion());

        // Clear and repopulate (common SModulos pattern)
        listaElementos.clear();
        assertEquals(0, listaElementos.size());

        listaElementos.add(new Articulo("004", "Product D", 40.0));
        assertEquals(1, listaElementos.size());
    }

    // ============================================================
    // Test 15: ELProperty on a bean with nested object (articulo.unidad1.nombre)
    // ============================================================

    @Test
    void testELPropertyNestedObject() {
        Articulo articulo = new Articulo("001", "Widget", 9.99);
        articulo.setUnidad1(new Unidad("Pieza"));

        ELProperty<Articulo, Object> prop = ELProperty.create("${unidad1.nombre}");
        assertEquals("Pieza", prop.getValue(articulo));
    }

    // ============================================================
    // Test 16: ELProperty with null safety
    // ============================================================

    @Test
    void testELPropertyNullHandling() {
        Articulo articulo = new Articulo("001", "Widget", 9.99);
        // unidad1 is null

        ELProperty<Articulo, Object> prop = ELProperty.create("${unidad1.nombre}");
        // Should not throw — should return null gracefully
        assertNull(prop.getValue(articulo));
    }

    // ============================================================
    // Test 17: Binding with Converter for pagination int<->String
    // ============================================================

    @Test
    void testBindingWithConverter() {
        MockPaginado source = new MockPaginado();
        source.setPagina(7);

        MockTarget target = new MockTarget();

        Converter<Object, String> pageConverter = new Converter<>() {
            @Override
            public String convertForward(Object value) {
                return value != null ? String.valueOf(value) : "0";
            }
            @Override
            public Object convertReverse(String value) {
                try { return Integer.parseInt(value); }
                catch (NumberFormatException e) { return 0; }
            }
        };

        Binding binding = org.jdesktop.beansbinding.Bindings.createAutoBinding(
                AutoBinding.UpdateStrategy.READ_WRITE,
                source,
                org.jdesktop.beansbinding.ELProperty.create("${pagina}"),
                target,
                org.jdesktop.beansbinding.BeanProperty.create("text")
        );
        binding.setConverter(pageConverter);
        binding.bind();

        assertEquals("7", target.getText());
    }

    // ============================================================
    // Test 18: SwingBindings.createJTableBinding API compiles (smoke test)
    // ============================================================

    @SuppressWarnings({"unchecked", "rawtypes"})
    @Test
    void testJTableBindingAPICompiles() {
        // This verifies the API matches what SModulos uses (raw types, NetBeans-generated code)
        PagePanelSource source = new PagePanelSource();
        source.setPaginado(new MockPaginado());

        // Create table binding (without a real JTable, just Object)
        Object mockTable = new Object();

        org.jdesktop.beansbinding.ELProperty eLProperty =
                org.jdesktop.beansbinding.ELProperty.create("${paginado.listaElementos}");

        // SModulos uses raw types — this should compile without errors
        org.jdesktop.swingbinding.JTableBinding jTableBinding =
                org.jdesktop.swingbinding.SwingBindings.createJTableBinding(
                        org.jdesktop.beansbinding.AutoBinding.UpdateStrategy.READ_WRITE,
                        source, eLProperty, mockTable);

        // Add column bindings (SModulos pattern)
        org.jdesktop.swingbinding.JTableBinding.ColumnBinding columnBinding =
                jTableBinding.addColumnBinding(org.jdesktop.beansbinding.ELProperty.create("${clave}"));
        columnBinding.setColumnName("Clave");
        columnBinding.setColumnClass(String.class);
        columnBinding.setEditable(false);

        org.jdesktop.swingbinding.JTableBinding.ColumnBinding col2 =
                jTableBinding.addColumnBinding(org.jdesktop.beansbinding.ELProperty.create("${descripcion}"));
        col2.setColumnName("Descripción");

        org.jdesktop.swingbinding.JTableBinding.ColumnBinding col3 =
                jTableBinding.addColumnBinding(org.jdesktop.beansbinding.ELProperty.create("${precio1}"));
        col3.setColumnName("Precio");
        col3.setColumnClass(Double.class);

        assertEquals(3, jTableBinding.getColumnBindings().size());
        assertEquals("Clave", ((org.jdesktop.swingbinding.JTableBinding.ColumnBinding) jTableBinding.getColumnBindings().get(0)).getColumnName());
        assertFalse(((org.jdesktop.swingbinding.JTableBinding.ColumnBinding) jTableBinding.getColumnBindings().get(0)).isEditable());
    }

    // ============================================================
    // Test 19: Composite EL expression (multiple ${} blocks)
    // ============================================================

    @Test
    void testCompositeELExpression() {
        Articulo articulo = new Articulo("001", "Widget", 9.99);

        // Mimics: "${clave} - ${descripcion}"
        ELProperty<Articulo, Object> prop = ELProperty.create("${clave} - ${descripcion}");
        Object result = prop.getValue(articulo);
        assertEquals("001 - Widget", result);
    }

    // ============================================================
    // Test 20: Binding.unbind() lifecycle
    // ============================================================

    @Test
    void testBindUnbindLifecycle() {
        MockPaginado source = new MockPaginado();
        source.setPagina(1);

        MockTarget target = new MockTarget();

        Binding binding = org.jdesktop.beansbinding.Bindings.createAutoBinding(
                AutoBinding.UpdateStrategy.READ,
                source,
                org.jdesktop.beansbinding.ELProperty.create("${pagina}"),
                target,
                org.jdesktop.beansbinding.BeanProperty.create("text")
        );

        assertFalse(binding.isBound());
        binding.bind();
        assertTrue(binding.isBound());

        binding.unbind();
        assertFalse(binding.isBound());
    }
}
