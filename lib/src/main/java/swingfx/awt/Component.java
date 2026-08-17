package swingfx.awt;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Region;
import swingfx.accessibility.*;
import swingfx.awt.dnd.DropTarget;
import swingfx.awt.event.*;
import swingfx.core.FxGraphics2D;
import swingfx.core.SwingFxToolkit;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A Component is an object having a graphical representation that can be displayed on the screen
 * and that can interact with the user.
 */
public abstract class Component implements Serializable, Accessible {

    static {
        SwingFxToolkit.init();
    }

    protected Node fxNode;
    protected Container parent;

    protected int x;
    protected int y;
    protected int width;
    protected int height;

    protected Dimension prefSize;
    protected Dimension minSize;
    protected Dimension maxSize;

    protected boolean visible = true;
    protected boolean enabled = true;
    protected boolean focusable = true;
    protected String name;

    protected Color foreground;
    protected Color background;
    protected Font font;
    protected Cursor cursor;

    protected final List<ComponentListener> componentListeners = new ArrayList<>();
    protected final List<FocusListener> focusListeners = new ArrayList<>();
    protected final List<HierarchyListener> hierarchyListeners = new ArrayList<>();
    protected final List<KeyListener> keyListeners = new ArrayList<>();
    protected final List<MouseListener> mouseListeners = new ArrayList<>();
    protected final List<MouseMotionListener> mouseMotionListeners = new ArrayList<>();
    protected final List<MouseWheelListener> mouseWheelListeners = new ArrayList<>();
    protected final PropertyChangeSupport changeSupport = new PropertyChangeSupport(this);

    private Canvas customCanvas;
    private boolean isCustomPainting = false;

    public Component() {
        initFxNode();
    }

    protected Node createFxNode() {
        // Default node is a Canvas for custom rendering or Region for containers
        customCanvas = new Canvas(10, 10);
        isCustomPainting = true;
        return customCanvas;
    }

    protected void initFxNode() {
        if (fxNode == null) {
            fxNode = createFxNode();
            if (fxNode != null) {
                fxNode.setManaged(false); // Managed manually by Swing LayoutManagers
                setupFxEvents(fxNode);
            }
        }
    }

    public Node getFxNode() {
        if (fxNode == null) {
            initFxNode();
        }
        return fxNode;
    }

    protected void setupFxEvents(Node node) {
        if (node == null) return;

        node.setOnMouseClicked(e -> {
            if (!mouseListeners.isEmpty()) {
                int button = switch (e.getButton()) {
                    case PRIMARY -> MouseEvent.BUTTON1;
                    case SECONDARY -> MouseEvent.BUTTON2;
                    case MIDDLE -> MouseEvent.BUTTON3;
                    default -> MouseEvent.NOBUTTON;
                };
                MouseEvent me = new MouseEvent(this, MouseEvent.MOUSE_CLICKED, System.currentTimeMillis(),
                        0, (int) e.getX(), (int) e.getY(), e.getClickCount(), e.isPopupTrigger(), button);
                for (MouseListener l : new ArrayList<>(mouseListeners)) {
                    l.mouseClicked(me);
                }
            }
        });

        node.setOnMousePressed(e -> {
            if (!mouseListeners.isEmpty()) {
                int button = switch (e.getButton()) {
                    case PRIMARY -> MouseEvent.BUTTON1;
                    case SECONDARY -> MouseEvent.BUTTON2;
                    case MIDDLE -> MouseEvent.BUTTON3;
                    default -> MouseEvent.NOBUTTON;
                };
                MouseEvent me = new MouseEvent(this, MouseEvent.MOUSE_PRESSED, System.currentTimeMillis(),
                        0, (int) e.getX(), (int) e.getY(), e.getClickCount(), e.isPopupTrigger(), button);
                for (MouseListener l : new ArrayList<>(mouseListeners)) {
                    l.mousePressed(me);
                }
            }
        });

        node.setOnMouseReleased(e -> {
            if (!mouseListeners.isEmpty()) {
                int button = switch (e.getButton()) {
                    case PRIMARY -> MouseEvent.BUTTON1;
                    case SECONDARY -> MouseEvent.BUTTON2;
                    case MIDDLE -> MouseEvent.BUTTON3;
                    default -> MouseEvent.NOBUTTON;
                };
                MouseEvent me = new MouseEvent(this, MouseEvent.MOUSE_RELEASED, System.currentTimeMillis(),
                        0, (int) e.getX(), (int) e.getY(), e.getClickCount(), e.isPopupTrigger(), button);
                for (MouseListener l : new ArrayList<>(mouseListeners)) {
                    l.mouseReleased(me);
                }
            }
        });

        node.setOnMouseEntered(e -> {
            if (!mouseListeners.isEmpty()) {
                MouseEvent me = new MouseEvent(this, MouseEvent.MOUSE_ENTERED, System.currentTimeMillis(),
                        0, (int) e.getX(), (int) e.getY(), 0, false, MouseEvent.NOBUTTON);
                for (MouseListener l : new ArrayList<>(mouseListeners)) {
                    l.mouseEntered(me);
                }
            }
        });

        node.setOnMouseExited(e -> {
            if (!mouseListeners.isEmpty()) {
                MouseEvent me = new MouseEvent(this, MouseEvent.MOUSE_EXITED, System.currentTimeMillis(),
                        0, (int) e.getX(), (int) e.getY(), 0, false, MouseEvent.NOBUTTON);
                for (MouseListener l : new ArrayList<>(mouseListeners)) {
                    l.mouseExited(me);
                }
            }
        });

        node.setOnMouseMoved(e -> {
            if (!mouseMotionListeners.isEmpty()) {
                MouseEvent me = new MouseEvent(this, MouseEvent.MOUSE_MOVED, System.currentTimeMillis(),
                        0, (int) e.getX(), (int) e.getY(), 0, false, MouseEvent.NOBUTTON);
                for (MouseMotionListener l : new ArrayList<>(mouseMotionListeners)) {
                    l.mouseMoved(me);
                }
            }
        });

        node.setOnMouseDragged(e -> {
            if (!mouseMotionListeners.isEmpty()) {
                MouseEvent me = new MouseEvent(this, MouseEvent.MOUSE_DRAGGED, System.currentTimeMillis(),
                        0, (int) e.getX(), (int) e.getY(), 0, false, MouseEvent.NOBUTTON);
                for (MouseMotionListener l : new ArrayList<>(mouseMotionListeners)) {
                    l.mouseDragged(me);
                }
            }
        });

        node.setOnScroll(e -> {
            if (!mouseWheelListeners.isEmpty()) {
                MouseWheelEvent me = new MouseWheelEvent(this, MouseEvent.MOUSE_WHEEL, System.currentTimeMillis(),
                        0, (int) e.getX(), (int) e.getY(), 0, false,
                        MouseWheelEvent.WHEEL_UNIT_SCROLL, (int) Math.abs(e.getDeltaY()), (int) -Math.signum(e.getDeltaY()));
                for (MouseWheelListener l : new ArrayList<>(mouseWheelListeners)) {
                    l.mouseWheelMoved(me);
                }
            }
        });

        node.setOnKeyPressed(e -> {
            if (!keyListeners.isEmpty()) {
                KeyEvent ke = new KeyEvent(this, KeyEvent.KEY_PRESSED, System.currentTimeMillis(),
                        0, e.getCode().getCode(), e.getText().isEmpty() ? KeyEvent.CHAR_UNDEFINED : e.getText().charAt(0));
                for (KeyListener l : new ArrayList<>(keyListeners)) {
                    l.keyPressed(ke);
                }
            }
        });

        node.setOnKeyReleased(e -> {
            if (!keyListeners.isEmpty()) {
                KeyEvent ke = new KeyEvent(this, KeyEvent.KEY_RELEASED, System.currentTimeMillis(),
                        0, e.getCode().getCode(), e.getText().isEmpty() ? KeyEvent.CHAR_UNDEFINED : e.getText().charAt(0));
                for (KeyListener l : new ArrayList<>(keyListeners)) {
                    l.keyReleased(ke);
                }
            }
        });

        node.setOnKeyTyped(e -> {
            if (!keyListeners.isEmpty() && !e.getCharacter().isEmpty()) {
                KeyEvent ke = new KeyEvent(this, KeyEvent.KEY_TYPED, System.currentTimeMillis(),
                        0, KeyEvent.VK_UNDEFINED, e.getCharacter().charAt(0));
                for (KeyListener l : new ArrayList<>(keyListeners)) {
                    l.keyTyped(ke);
                }
            }
        });

        node.focusedProperty().addListener((obs, oldV, newV) -> {
            if (!focusListeners.isEmpty()) {
                FocusEvent fe = new FocusEvent(this, newV ? FocusEvent.FOCUS_GAINED : FocusEvent.FOCUS_LOST);
                for (FocusListener l : new ArrayList<>(focusListeners)) {
                    if (newV) l.focusGained(fe);
                    else l.focusLost(fe);
                }
            }
        });
    }

    public Container getParent() { return parent; }
    void setParent(Container parent) { this.parent = parent; }

    public void transferFocus() {
        KeyboardFocusManager.getCurrentKeyboardFocusManager().focusNextComponent();
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public Point getLocation() { return new Point(x, y); }
    public void setLocation(Point p) { setLocation(p.x, p.y); }
    public void setLocation(int x, int y) {
        setBounds(x, y, this.width, this.height);
    }

    public Dimension getSize() { return new Dimension(width, height); }
    public void setSize(Dimension d) { setSize(d.width, d.height); }
    public void setSize(int width, int height) {
        setBounds(this.x, this.y, width, height);
    }

    public Rectangle getBounds() { return new Rectangle(x, y, width, height); }
    public void setBounds(Rectangle r) { setBounds(r.x, r.y, r.width, r.height); }

    public void setBounds(int x, int y, int width, int height) {
        int oldX = this.x;
        int oldY = this.y;
        int oldW = this.width;
        int oldH = this.height;

        this.x = x;
        this.y = y;
        this.width = Math.max(0, width);
        this.height = Math.max(0, height);

        if (fxNode != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                fxNode.setLayoutX(x);
                fxNode.setLayoutY(y);
                if (fxNode instanceof Region r) {
                    r.resize(width, height);
                    r.setPrefSize(width, height);
                } else if (fxNode instanceof Canvas c) {
                    c.setWidth(width);
                    c.setHeight(height);
                    repaint();
                }
            });
        }

        if (oldX != x || oldY != y || oldW != width || oldH != height) {
            if (!componentListeners.isEmpty()) {
                if (oldX != x || oldY != y) {
                    ComponentEvent ce = new ComponentEvent(this, ComponentEvent.COMPONENT_MOVED);
                    for (ComponentListener l : new ArrayList<>(componentListeners)) l.componentMoved(ce);
                }
                if (oldW != width || oldH != height) {
                    ComponentEvent ce = new ComponentEvent(this, ComponentEvent.COMPONENT_RESIZED);
                    for (ComponentListener l : new ArrayList<>(componentListeners)) l.componentResized(ce);
                }
            }
        }
    }

    public Point getLocationOnScreen() {
        int sx = x, sy = y;
        Component p = parent;
        while (p != null) {
            sx += p.getX();
            sy += p.getY();
            p = p.getParent();
        }
        return new Point(sx, sy);
    }

    public Dimension getPreferredSize() {
        if (prefSize != null) {
            return new Dimension(prefSize);
        }
        if (fxNode instanceof Region r) {
            double pw = r.prefWidth(-1);
            double ph = r.prefHeight(-1);
            return new Dimension((int) Math.ceil(pw), (int) Math.ceil(ph));
        }
        return new Dimension(width, height);
    }

    public void setPreferredSize(Dimension preferredSize) {
        this.prefSize = preferredSize != null ? new Dimension(preferredSize) : null;
        if (fxNode instanceof Region r && preferredSize != null) {
            SwingFxToolkit.runOnFxThread(() -> r.setPrefSize(preferredSize.width, preferredSize.height));
        }
    }

    public Dimension getMinimumSize() {
        if (minSize != null) return new Dimension(minSize);
        return getPreferredSize();
    }

    public void setMinimumSize(Dimension minimumSize) {
        this.minSize = minimumSize != null ? new Dimension(minimumSize) : null;
    }

    public Dimension getMaximumSize() {
        if (maxSize != null) return new Dimension(maxSize);
        return new Dimension(Short.MAX_VALUE, Short.MAX_VALUE);
    }

    public void setMaximumSize(Dimension maximumSize) {
        this.maxSize = maximumSize != null ? new Dimension(maximumSize) : null;
    }

    public boolean isVisible() { return visible; }
    public void setVisible(boolean b) {
        if (this.visible != b) {
            this.visible = b;
            if (fxNode != null) {
                SwingFxToolkit.runOnFxThread(() -> fxNode.setVisible(b));
            }
            if (!componentListeners.isEmpty()) {
                ComponentEvent ce = new ComponentEvent(this, b ? ComponentEvent.COMPONENT_SHOWN : ComponentEvent.COMPONENT_HIDDEN);
                for (ComponentListener l : new ArrayList<>(componentListeners)) {
                    if (b) l.componentShown(ce);
                    else l.componentHidden(ce);
                }
            }
            if (parent != null) parent.revalidate();
        }
    }

    public boolean isShowing() {
        if (!visible) return false;
        return parent == null || parent.isShowing();
    }

    public boolean isEnabled() { return enabled; }

    public boolean isDisplayable() {
        return fxNode != null;
    }

    public void setEnabled(boolean b) {
        if (this.enabled != b) {
            this.enabled = b;
            if (fxNode != null) {
                SwingFxToolkit.runOnFxThread(() -> fxNode.setDisable(!b));
            }
        }
    }

    public boolean isFocusable() { return focusable; }
    public void setFocusable(boolean focusable) {
        this.focusable = focusable;
        if (fxNode != null) {
            SwingFxToolkit.runOnFxThread(() -> fxNode.setFocusTraversable(focusable));
        }
    }

    public boolean hasFocus() {
        return fxNode != null && fxNode.isFocused();
    }

    public void requestFocus() {
        if (fxNode != null) {
            SwingFxToolkit.runOnFxThread(() -> fxNode.requestFocus());
        }
    }

    public void requestFocus(boolean temporary) {
        requestFocus();
    }

    public boolean requestFocusInWindow() {
        requestFocus();
        return true;
    }

    public Color getForeground() { return foreground; }
    public void setForeground(Color c) {
        Color old = this.foreground;
        this.foreground = c;
        changeSupport.firePropertyChange("foreground", old, c);
        applyStyle();
    }

    public Color getBackground() { return background; }
    public void setBackground(Color c) {
        Color old = this.background;
        this.background = c;
        changeSupport.firePropertyChange("background", old, c);
        applyStyle();
    }

    public Font getFont() {
        if (font != null) return font;
        if (parent != null) return parent.getFont();
        return new Font(Font.DIALOG, Font.PLAIN, 12);
    }

    public void setFont(Font f) {
        Font old = this.font;
        this.font = f;
        changeSupport.firePropertyChange("font", old, f);
        applyStyle();
    }

    public FontMetrics getFontMetrics(Font f) {
        return new FontMetrics(f);
    }

    public Cursor getCursor() { return cursor != null ? cursor : Cursor.getDefaultCursor(); }
    public void setCursor(Cursor cursor) {
        this.cursor = cursor;
        if (fxNode != null && cursor != null) {
            SwingFxToolkit.runOnFxThread(() -> fxNode.setCursor(cursor.toFxCursor()));
        }
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void repaint() {
        if (customCanvas != null && isCustomPainting) {
            SwingFxToolkit.runOnFxThread(() -> {
                GraphicsContext gc = customCanvas.getGraphicsContext2D();
                gc.clearRect(0, 0, width, height);
                Graphics2D g2 = new FxGraphics2D(gc);
                paint(g2);
                g2.dispose();
            });
        } else if (fxNode instanceof swingfx.core.SwingContainerPane scp) {
            SwingFxToolkit.runOnFxThread(scp::repaintCanvas);
        }
    }

    public void repaint(int x, int y, int width, int height) {
        if (customCanvas != null && isCustomPainting) {
            SwingFxToolkit.runOnFxThread(() -> {
                GraphicsContext gc = customCanvas.getGraphicsContext2D();
                Graphics2D g2 = new FxGraphics2D(gc);
                Shape oldClip = g2.getClip();
                g2.clipRect(x, y, width, height);
                paint(g2);
                g2.setClip(oldClip);
                g2.dispose();
            });
        } else if (fxNode instanceof swingfx.core.SwingContainerPane scp) {
            SwingFxToolkit.runOnFxThread(scp::repaintCanvas);
        } else {
            repaint();
        }
    }

    public Graphics getGraphics() {
        if (customCanvas != null) {
            return new FxGraphics2D(customCanvas.getGraphicsContext2D());
        }
        if (fxNode instanceof swingfx.core.SwingContainerPane scp) {
            return new FxGraphics2D(scp.getCanvas().getGraphicsContext2D());
        }
        return null;
    }

    public Image createImage(int width, int height) {
        return new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    }

    public void paint(Graphics g) {
        // Subclasses can override
    }

    public void update(Graphics g) {
        paint(g);
    }

    protected boolean valid = false;

    public boolean isValid() {
        return valid;
    }

    public void invalidate() {
        this.valid = false;
    }

    public void validate() {
        this.valid = true;
    }

    public void revalidate() {
        invalidate();
        if (parent != null) {
            parent.revalidate();
        }
    }

    public void repaint(long tm) {
        repaint();
    }

    public void repaint(long tm, int x, int y, int width, int height) {
        repaint(x, y, width, height);
    }

    public boolean inside(int x, int y) {
        return (x >= 0) && (x < width) && (y >= 0) && (y < height);
    }

    protected void applyStyle() {
        if (fxNode instanceof Region r) {
            StringBuilder sb = new StringBuilder();
            if (background != null) {
                sb.append(String.format("-fx-background-color: rgb(%d,%d,%d); ", background.getRed(), background.getGreen(), background.getBlue()));
            }
            if (foreground != null) {
                sb.append(String.format("-fx-text-fill: rgb(%d,%d,%d); ", foreground.getRed(), foreground.getGreen(), foreground.getBlue()));
            }
            if (font != null) {
                sb.append(String.format("-fx-font-family: '%s'; -fx-font-size: %dpt; ", font.getFamily(), font.getSize()));
            }
            if (sb.length() > 0) {
                SwingFxToolkit.runOnFxThread(() -> r.setStyle(sb.toString()));
            }
        }
    }

    public synchronized void addComponentListener(ComponentListener l) { if (l != null) componentListeners.add(l); }
    public synchronized void removeComponentListener(ComponentListener l) { componentListeners.remove(l); }

    public synchronized void addFocusListener(FocusListener l) { if (l != null) focusListeners.add(l); }
    public synchronized void removeFocusListener(FocusListener l) { focusListeners.remove(l); }

    public synchronized void addHierarchyListener(HierarchyListener l) { if (l != null) hierarchyListeners.add(l); }
    public synchronized void removeHierarchyListener(HierarchyListener l) { hierarchyListeners.remove(l); }

    public synchronized void addKeyListener(KeyListener l) { if (l != null) keyListeners.add(l); }
    public synchronized void removeKeyListener(KeyListener l) { keyListeners.remove(l); }
    public synchronized KeyListener[] getKeyListeners() { return keyListeners.toArray(new KeyListener[0]); }

    public synchronized void addMouseListener(MouseListener l) { if (l != null) mouseListeners.add(l); }
    public synchronized void removeMouseListener(MouseListener l) { mouseListeners.remove(l); }
    public synchronized MouseListener[] getMouseListeners() { return mouseListeners.toArray(new MouseListener[0]); }

    public synchronized void addMouseMotionListener(MouseMotionListener l) { if (l != null) mouseMotionListeners.add(l); }
    public synchronized void removeMouseMotionListener(MouseMotionListener l) { mouseMotionListeners.remove(l); }
    public synchronized MouseMotionListener[] getMouseMotionListeners() { return mouseMotionListeners.toArray(new MouseMotionListener[0]); }

    public synchronized void addMouseWheelListener(MouseWheelListener l) { if (l != null) mouseWheelListeners.add(l); }
    public synchronized void removeMouseWheelListener(MouseWheelListener l) { mouseWheelListeners.remove(l); }
    public synchronized MouseWheelListener[] getMouseWheelListeners() { return mouseWheelListeners.toArray(new MouseWheelListener[0]); }

    public synchronized FocusListener[] getFocusListeners() { return focusListeners.toArray(new FocusListener[0]); }
    public synchronized ComponentListener[] getComponentListeners() { return componentListeners.toArray(new ComponentListener[0]); }

    protected DropTarget dropTarget;
    protected AccessibleContext accessibleContext;

    public synchronized void setDropTarget(DropTarget dt) {
        if (dt != this.dropTarget) {
            this.dropTarget = dt;
            if (dt != null) {
                dt.setComponent(this);
            }
        }
    }

    public synchronized DropTarget getDropTarget() {
        return dropTarget;
    }

    @Override
    public AccessibleContext getAccessibleContext() {
        if (accessibleContext == null) {
            accessibleContext = new AccessibleAWTComponent();
        }
        return accessibleContext;
    }

    protected class AccessibleAWTComponent extends AccessibleContext implements Serializable, AccessibleComponent {
        @Override
        public String getAccessibleName() {
            return (accessibleName != null) ? accessibleName : name;
        }

        @Override
        public AccessibleRole getAccessibleRole() {
            return AccessibleRole.UNKNOWN;
        }

        @Override
        public AccessibleStateSet getAccessibleStateSet() {
            AccessibleStateSet states = new AccessibleStateSet();
            if (Component.this.isEnabled()) states.add(AccessibleState.ENABLED);
            if (Component.this.isVisible()) states.add(AccessibleState.VISIBLE);
            if (Component.this.isFocusable()) states.add(AccessibleState.FOCUSABLE);
            return states;
        }

        @Override
        public int getAccessibleIndexInParent() {
            return (parent != null) ? parent.getComponentZOrder(Component.this) : -1;
        }

        @Override
        public int getAccessibleChildrenCount() {
            return 0;
        }

        @Override
        public Accessible getAccessibleChild(int i) {
            return null;
        }

        @Override
        public AccessibleComponent getAccessibleComponent() {
            return this;
        }

        @Override public Color getBackground() { return Component.this.getBackground(); }
        @Override public void setBackground(Color c) { Component.this.setBackground(c); }
        @Override public Color getForeground() { return Component.this.getForeground(); }
        @Override public void setForeground(Color c) { Component.this.setForeground(c); }
        @Override public Cursor getCursor() { return Component.this.getCursor(); }
        @Override public void setCursor(Cursor cursor) { Component.this.setCursor(cursor); }
        @Override public Font getFont() { return Component.this.getFont(); }
        @Override public void setFont(Font f) { Component.this.setFont(f); }
        @Override public FontMetrics getFontMetrics(Font f) { return Component.this.getFontMetrics(f); }
        @Override public boolean isEnabled() { return Component.this.isEnabled(); }
        @Override public void setEnabled(boolean b) { Component.this.setEnabled(b); }
        @Override public boolean isVisible() { return Component.this.isVisible(); }
        @Override public void setVisible(boolean b) { Component.this.setVisible(b); }
        @Override public boolean isShowing() { return Component.this.isVisible(); }
        @Override public boolean contains(Point p) { return Component.this.inside(p.x, p.y); }
        @Override public Point getLocationOnScreen() { return Component.this.getLocationOnScreen(); }
        @Override public Point getLocation() { return Component.this.getLocation(); }
        @Override public void setLocation(Point p) { Component.this.setLocation(p); }
        @Override public Rectangle getBounds() { return Component.this.getBounds(); }
        @Override public void setBounds(Rectangle r) { Component.this.setBounds(r); }
        @Override public Dimension getSize() { return Component.this.getSize(); }
        @Override public void setSize(Dimension d) { Component.this.setSize(d); }
        @Override public Accessible getAccessibleAt(Point p) { return null; }
        @Override public boolean isFocusTraversable() { return Component.this.isFocusable(); }
        @Override public void requestFocus() { Component.this.requestFocus(); }
        @Override public void addFocusListener(FocusListener l) { Component.this.addFocusListener(l); }
        @Override public void removeFocusListener(FocusListener l) { Component.this.removeFocusListener(l); }
    }

    public boolean isOpaque() {
        return false;
    }

    public void setOpaque(boolean isOpaque) {}

    public void repaint(Rectangle r) {
        if (r != null) {
            repaint(r.x, r.y, r.width, r.height);
        } else {
            repaint();
        }
    }

    protected void firePropertyChange(String propertyName, Object oldValue, Object newValue) {
        changeSupport.firePropertyChange(propertyName, oldValue, newValue);
    }

    protected void firePropertyChange(String propertyName, boolean oldValue, boolean newValue) {
        changeSupport.firePropertyChange(propertyName, oldValue, newValue);
    }

    protected void firePropertyChange(String propertyName, int oldValue, int newValue) {
        changeSupport.firePropertyChange(propertyName, oldValue, newValue);
    }

    public boolean isFocusOwner() {
        return KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner() == this;
    }

    public final Object getTreeLock() {
        return this;
    }

    public Container getFocusCycleRootAncestor() {
        Component c = this;
        while (c != null) {
            if (c instanceof Container container && container.isFocusCycleRoot()) {
                return container;
            }
            c = c.getParent();
        }
        return null;
    }

    protected String paramString() {
        return name != null ? name : "";
    }

    public synchronized void addPropertyChangeListener(PropertyChangeListener l) { changeSupport.addPropertyChangeListener(l); }
    public synchronized void removePropertyChangeListener(PropertyChangeListener l) { changeSupport.removePropertyChangeListener(l); }
    public synchronized void addPropertyChangeListener(String propertyName, PropertyChangeListener l) { changeSupport.addPropertyChangeListener(propertyName, l); }
    public synchronized void removePropertyChangeListener(String propertyName, PropertyChangeListener l) { changeSupport.removePropertyChangeListener(propertyName, l); }
}
