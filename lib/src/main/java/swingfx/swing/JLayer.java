package swingfx.swing;

import swingfx.swing.plaf.LayerUI;

/**
 * JLayer is a universal decorator for Swing components.
 */
public class JLayer<V extends JComponent> extends JComponent {

    private V view;
    private LayerUI<? super V> ui;

    public JLayer() {
        this(null);
    }

    public JLayer(V view) {
        this(view, null);
    }

    public JLayer(V view, LayerUI<V> ui) {
        setLayout(new swingfx.awt.BorderLayout());
        if (view != null) {
            this.view = view;
            add(view, swingfx.awt.BorderLayout.CENTER);
        }
        this.ui = ui;
    }

    public V getView() {
        return view;
    }

    public void setView(V view) {
        if (this.view != null) {
            remove(this.view);
        }
        this.view = view;
        if (view != null) {
            add(view, swingfx.awt.BorderLayout.CENTER);
        }
    }

    public LayerUI<? super V> getUI() {
        return ui;
    }

    public void setUI(LayerUI<? super V> ui) {
        this.ui = ui;
    }
}
