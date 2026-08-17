package org.jdesktop.swingx;

import javafx.scene.Node;
import javafx.scene.control.Hyperlink;
import swingfx.swing.JButton;

import java.net.URI;

/**
 * A button that looks and behaves like a hyperlink.
 * Drop-in replacement for org.jdesktop.swingx.JXHyperlink.
 */
public class JXHyperlink extends JButton {

    private URI uri;
    private boolean visited = false;

    public JXHyperlink() {
        super();
    }

    public JXHyperlink(swingfx.swing.Action action) {
        super(action);
    }

    /**
     * Returns the URI associated with this hyperlink.
     */
    public URI getURI() {
        return uri;
    }

    /**
     * Sets the URI associated with this hyperlink.
     */
    public void setURI(URI uri) {
        this.uri = uri;
    }

    /**
     * Returns whether this hyperlink has been visited/clicked.
     */
    public boolean isVisited() {
        return visited;
    }

    /**
     * Sets the visited state of this hyperlink.
     */
    public void setVisited(boolean visited) {
        this.visited = visited;
    }

    @Override
    protected Node createFxNode() {
        Hyperlink link = new Hyperlink();
        link.setOnAction(e -> {
            visited = true;
            if (model != null) {
                model.setArmed(true);
                model.setPressed(true);
                model.setPressed(false);
                model.setArmed(false);
            }
        });
        if (getText() != null) {
            link.setText(getText());
        }
        return link;
    }

    @Override
    public void setText(String text) {
        super.setText(text);
        if (fxNode instanceof Hyperlink link) {
            link.setText(text);
        }
    }
}
