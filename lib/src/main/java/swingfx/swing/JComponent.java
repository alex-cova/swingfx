package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.control.Tooltip;
import swingfx.awt.Color;
import swingfx.awt.Component;
import swingfx.awt.Container;
import swingfx.awt.Dimension;
import swingfx.awt.Graphics;
import swingfx.awt.Insets;
import swingfx.awt.Rectangle;
import swingfx.awt.event.ActionEvent;
import swingfx.awt.event.ActionListener;
import swingfx.awt.event.KeyEvent;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.border.Border;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The base class for all Swing components except top-level containers.
 */
public abstract class JComponent extends Container {

    public static final int WHEN_FOCUSED = 0;
    public static final int WHEN_ANCESTOR_OF_FOCUSED_COMPONENT = 1;
    public static final int WHEN_IN_FOCUSED_WINDOW = 2;
    public static final int UNDEFINED_CONDITION = -1;

    protected Border border;
    protected String toolTipText;
    protected boolean opaque = true;
    protected boolean doubleBuffered = true;
    protected float alignmentX = 0.5f;
    protected float alignmentY = 0.5f;

    private final Map<Object, Object> clientProperties = new HashMap<>();
    private final InputMap[] inputMaps = new InputMap[3];
    private ActionMap actionMap;

    public JComponent() {
        super();
        setupKeyBindings();
    }

    private void setupKeyBindings() {
        addKeyListener(new swingfx.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                processKeyBinding(KeyStroke.getKeyStrokeForEvent(e), e, WHEN_FOCUSED);
            }
            @Override
            public void keyReleased(KeyEvent e) {
                processKeyBinding(KeyStroke.getKeyStrokeForEvent(e), e, WHEN_FOCUSED);
            }
        });
    }

    protected boolean processKeyBinding(KeyStroke ks, KeyEvent e, int condition) {
        InputMap map = getInputMap(condition);
        if (map != null) {
            Object actionKey = map.get(ks);
            if (actionKey != null && actionMap != null) {
                Action action = actionMap.get(actionKey);
                if (action != null && action.isEnabled()) {
                    action.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, ks.toString(), e.getModifiersEx()));
                    e.consume();
                    return true;
                }
            }
        }
        return false;
    }

    public Border getBorder() {
        return border;
    }

    public void setBorder(Border border) {
        Border old = this.border;
        this.border = border;
        changeSupport.firePropertyChange("border", old, border);
        revalidate();
        repaint();
    }

    @Override
    public Insets getInsets() {
        if (border != null) {
            return border.getBorderInsets(this);
        }
        return super.getInsets();
    }

    public Insets getInsets(Insets insets) {
        Insets in = getInsets();
        insets.left = in.left;
        insets.top = in.top;
        insets.right = in.right;
        insets.bottom = in.bottom;
        return insets;
    }

    public String getToolTipText() {
        return toolTipText;
    }

    public void setToolTipText(String text) {
        String old = this.toolTipText;
        this.toolTipText = text;
        changeSupport.firePropertyChange("toolTipText", old, text);
        if (fxNode != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                if (text == null || text.isEmpty()) {
                    Tooltip.uninstall(fxNode, null);
                } else {
                    Tooltip.install(fxNode, new Tooltip(text));
                }
            });
        }
    }

    public boolean isOpaque() {
        return opaque;
    }

    public void setOpaque(boolean isOpaque) {
        boolean old = this.opaque;
        this.opaque = isOpaque;
        changeSupport.firePropertyChange("opaque", old, isOpaque);
        repaint();
    }

    public boolean isDoubleBuffered() {
        return doubleBuffered;
    }

    public void setDoubleBuffered(boolean aFlag) {
        this.doubleBuffered = aFlag;
    }

    public float getAlignmentX() {
        return alignmentX;
    }

    public void setAlignmentX(float alignmentX) {
        this.alignmentX = alignmentX;
    }

    public float getAlignmentY() {
        return alignmentY;
    }

    public void setAlignmentY(float alignmentY) {
        this.alignmentY = alignmentY;
    }

    public final Object getClientProperty(Object key) {
        return clientProperties.get(key);
    }

    public final void putClientProperty(Object key, Object value) {
        Object old = (value == null) ? clientProperties.remove(key) : clientProperties.put(key, value);
        changeSupport.firePropertyChange(key.toString(), old, value);
    }

    public final InputMap getInputMap() {
        return getInputMap(WHEN_FOCUSED);
    }

    public final InputMap getInputMap(int condition) {
        if (condition < 0 || condition > 2) return null;
        if (inputMaps[condition] == null) {
            inputMaps[condition] = (condition == WHEN_IN_FOCUSED_WINDOW)
                    ? new ComponentInputMap(this) : new InputMap();
        }
        return inputMaps[condition];
    }

    public final void setInputMap(int condition, InputMap map) {
        if (condition >= 0 && condition <= 2) {
            inputMaps[condition] = map;
        }
    }

    public final ActionMap getActionMap() {
        if (actionMap == null) {
            actionMap = new ActionMap();
        }
        return actionMap;
    }

    public final void setActionMap(ActionMap am) {
        this.actionMap = am;
    }

    public void registerKeyboardAction(ActionListener anAction, String aCommand, KeyStroke aKeyStroke, int aCondition) {
        InputMap map = getInputMap(aCondition);
        ActionMap am = getActionMap();
        if (map != null && am != null) {
            map.put(aKeyStroke, aCommand);
            am.put(aCommand, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    anAction.actionPerformed(new ActionEvent(JComponent.this, ActionEvent.ACTION_PERFORMED, aCommand));
                }
            });
        }
    }

    public void registerKeyboardAction(ActionListener anAction, KeyStroke aKeyStroke, int aCondition) {
        registerKeyboardAction(anAction, null, aKeyStroke, aCondition);
    }

    public void unregisterKeyboardAction(KeyStroke aKeyStroke) {
        for (int i = 0; i < 3; i++) {
            if (inputMaps[i] != null) {
                inputMaps[i].remove(aKeyStroke);
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        paintComponent(g);
        paintBorder(g);
        paintChildren(g);
    }

    protected void paintComponent(Graphics g) {
        if (opaque && background != null) {
            Color old = g.getColor();
            g.setColor(background);
            g.fillRect(0, 0, width, height);
            g.setColor(old);
        }
    }

    protected void paintBorder(Graphics g) {
        if (border != null) {
            border.paintBorder(this, g, 0, 0, width, height);
        }
    }

    protected void paintChildren(Graphics g) {
        for (Component c : componentList) {
            if (c.isVisible()) {
                Graphics cg = g.create(c.getX(), c.getY(), c.getWidth(), c.getHeight());
                if (cg != null) {
                    c.paint(cg);
                    cg.dispose();
                }
            }
        }
    }

    public void paintImmediately(int x, int y, int w, int h) {
        repaint(x, y, w, h);
    }

    public void paintImmediately(Rectangle r) {
        if (r != null) {
            repaint(r.x, r.y, r.width, r.height);
        }
    }

    public void paintAll(Graphics g) {
        paint(g);
    }

    public void print(Graphics g) {
        paint(g);
    }

    public void printAll(Graphics g) {
        paint(g);
    }

    public void printComponent(Graphics g) {
        paintComponent(g);
    }

    public void printBorder(Graphics g) {
        paintBorder(g);
    }

    public void printChildren(Graphics g) {
        paintChildren(g);
    }

    protected final List<swingfx.swing.event.AncestorListener> ancestorListeners = new ArrayList<>();

    public synchronized void addAncestorListener(swingfx.swing.event.AncestorListener listener) {
        if (listener != null && !ancestorListeners.contains(listener)) {
            ancestorListeners.add(listener);
        }
    }

    public synchronized void removeAncestorListener(swingfx.swing.event.AncestorListener listener) {
        ancestorListeners.remove(listener);
    }

    public synchronized swingfx.swing.event.AncestorListener[] getAncestorListeners() {
        return ancestorListeners.toArray(new swingfx.swing.event.AncestorListener[0]);
    }

    public void fireAncestorAdded(JComponent source, int id, Container ancestor, Container ancestorParent) {
        if (!ancestorListeners.isEmpty()) {
            swingfx.swing.event.AncestorEvent e = new swingfx.swing.event.AncestorEvent(source, id, ancestor, ancestorParent);
            for (swingfx.swing.event.AncestorListener l : new ArrayList<>(ancestorListeners)) {
                l.ancestorAdded(e);
            }
        }
    }

    protected swingfx.swing.plaf.ComponentUI ui;

    public void updateUI() {
        invalidate();
        revalidate();
        repaint();
    }

    public swingfx.swing.plaf.ComponentUI getUI() {
        return ui;
    }

    public void setUI(swingfx.swing.plaf.ComponentUI newUI) {
        if (this.ui != null) {
            this.ui.uninstallUI(this);
        }
        this.ui = newUI;
        if (this.ui != null) {
            this.ui.installUI(this);
        }
        invalidate();
        revalidate();
        repaint();
    }

    public String getUIClassID() {
        return "ComponentUI";
    }

    public boolean isValidateRoot() {
        return false;
    }

    @Override
    public void revalidate() {
        invalidate();
        if (fxNode instanceof javafx.scene.layout.Pane p) {
            SwingFxToolkit.runOnFxThread(() -> {
                p.requestLayout();
                Component root = this;
                while (root != null) {
                    if (root instanceof JComponent jc && jc.isValidateRoot()) {
                        break;
                    }
                    if (root.getParent() == null) {
                        break;
                    }
                    root = root.getParent();
                }
                if (root instanceof Container cont) {
                    cont.validate();
                }
            });
        }
        repaint();
    }

    protected TransferHandler transferHandler;

    public void setTransferHandler(TransferHandler newHandler) {
        TransferHandler old = this.transferHandler;
        this.transferHandler = newHandler;
        changeSupport.firePropertyChange("transferHandler", old, newHandler);
    }

    public TransferHandler getTransferHandler() {
        return transferHandler;
    }

    public Rectangle getVisibleRect() {
        return new Rectangle(0, 0, Math.max(0, getWidth()), Math.max(0, getHeight()));
    }

    public void setVerifyInputWhenFocusTarget(boolean verifyInputWhenFocusTarget) {}

    private boolean requestFocusEnabled = true;

    /**
     * Sets whether this component can request focus.
     */
    public void setRequestFocusEnabled(boolean requestFocusEnabled) {
        this.requestFocusEnabled = requestFocusEnabled;
    }

    /**
     * Returns whether this component can request focus.
     */
    public boolean isRequestFocusEnabled() {
        return requestFocusEnabled;
    }

    /**
     * Requests that this component get the input focus.
     */
    public void grabFocus() {
        requestFocus();
    }

    /**
     * Returns the JRootPane ancestor for this component.
     */
    public JRootPane getRootPane() {
        return SwingUtilities.getRootPane(this);
    }

    /**
     * Forwards the scrollRectToVisible() message to the JComponent's parent.
     */
    public void scrollRectToVisible(Rectangle aRect) {
        Container parent = getParent();
        if (parent instanceof JComponent jc) {
            Rectangle bounds = new Rectangle(getX() + aRect.x, getY() + aRect.y, aRect.width, aRect.height);
            jc.scrollRectToVisible(bounds);
        }
    }

    @Override
    public swingfx.accessibility.AccessibleContext getAccessibleContext() {
        if (accessibleContext == null) {
            accessibleContext = new AccessibleJComponent();
        }
        return accessibleContext;
    }

    public class AccessibleJComponent extends AccessibleAWTComponent {
        @Override
        public String getAccessibleName() {
            return (accessibleName != null) ? accessibleName : JComponent.this.getName();
        }

        @Override
        public String getAccessibleDescription() {
            return (accessibleDescription != null) ? accessibleDescription : JComponent.this.getToolTipText();
        }

        @Override
        public swingfx.accessibility.AccessibleRole getAccessibleRole() {
            return swingfx.accessibility.AccessibleRole.SWING_COMPONENT;
        }

        @Override
        public swingfx.accessibility.AccessibleStateSet getAccessibleStateSet() {
            swingfx.accessibility.AccessibleStateSet states = super.getAccessibleStateSet();
            if (JComponent.this.isOpaque()) states.add(swingfx.accessibility.AccessibleState.OPAQUE);
            return states;
        }
    }

    // Auto-scrolls support
    private boolean autoscrolls = false;

    public void setAutoscrolls(boolean autoscrolls) {
        this.autoscrolls = autoscrolls;
    }

    public boolean getAutoscrolls() {
        return autoscrolls;
    }

    // Component popup menu support
    private JPopupMenu componentPopupMenu;

    public void setComponentPopupMenu(JPopupMenu popup) {
        this.componentPopupMenu = popup;
    }

    public JPopupMenu getComponentPopupMenu() {
        return componentPopupMenu;
    }
}
