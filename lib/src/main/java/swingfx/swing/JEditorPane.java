package swingfx.swing;

import javafx.scene.Node;
import javafx.scene.web.WebView;
import swingfx.core.SwingFxToolkit;
import swingfx.swing.text.JTextComponent;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/**
 * A text component to edit and display various kinds of content, including HTML.
 */
public class JEditorPane extends JTextComponent {
    private String contentType = "text/plain";
    private URL page;

    public JEditorPane() {
        super();
    }

    public JEditorPane(String url) throws IOException {
        this();
        setPage(url);
    }

    public JEditorPane(URL initialPage) throws IOException {
        this();
        setPage(initialPage);
    }

    public JEditorPane(String type, String text) {
        this();
        setContentType(type);
        setText(text);
    }

    @Override
    protected Node createFxNode() {
        return new WebView();
    }

    public final String getContentType() {
        return contentType;
    }

    public final void setContentType(String type) {
        this.contentType = type;
    }

    public void setPage(String url) throws IOException {
        setPage(new URL(url));
    }

    public void setPage(URL page) throws IOException {
        this.page = page;
        if (page != null) {
            try (InputStream in = page.openStream()) {
                String content = new String(in.readAllBytes(), StandardCharsets.UTF_8);
                setText(content);
            }
        }
    }

    public URL getPage() {
        return page;
    }

    @Override
    public void setText(String t) {
        super.setText(t);
        if (fxNode instanceof WebView wv && t != null) {
            SwingFxToolkit.runOnFxThread(() -> {
                if ("text/html".equalsIgnoreCase(contentType) || t.trim().toLowerCase().startsWith("<html")) {
                    wv.getEngine().loadContent(t, "text/html");
                } else {
                    wv.getEngine().loadContent("<pre>" + t + "</pre>", "text/html");
                }
            });
        }
    }
}
