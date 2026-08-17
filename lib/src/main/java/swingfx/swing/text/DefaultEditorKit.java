package swingfx.swing.text;

import swingfx.swing.AbstractAction;
import swingfx.swing.Action;
import swingfx.swing.TransferHandler;
import swingfx.awt.event.ActionEvent;
import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * This is the set of things needed by a text component to be a reasonably functioning editor for raw text.
 */
public class DefaultEditorKit extends EditorKit {

    public static final String copyAction = "copy-to-clipboard";
    public static final String cutAction = "cut-to-clipboard";
    public static final String pasteAction = "paste-from-clipboard";
    public static final String selectAllAction = "select-all";
    public static final String insertBreakAction = "insert-break";
    public static final String insertTabAction = "insert-tab";
    public static final String deletePrevCharAction = "delete-previous";
    public static final String deleteNextCharAction = "delete-next";
    public static final String readOnlyAction = "set-read-only";
    public static final String writableAction = "set-writable";

    public DefaultEditorKit() {}

    @Override
    public String getContentType() {
        return "text/plain";
    }

    @Override
    public Document createDefaultDocument() {
        return new PlainDocument();
    }

    @Override
    public Action[] getActions() {
        return new Action[]{
                new DefaultEditorKitAction(copyAction, JTextComponent::copy),
                new DefaultEditorKitAction(cutAction, JTextComponent::cut),
                new DefaultEditorKitAction(pasteAction, JTextComponent::paste),
                new DefaultEditorKitAction(selectAllAction, JTextComponent::selectAll)
        };
    }

    @Override
    public void read(InputStream in, Document doc, int pos) throws IOException, BadLocationException {
        read(new InputStreamReader(in, StandardCharsets.UTF_8), doc, pos);
    }

    @Override
    public void write(OutputStream out, Document doc, int pos, int len) throws IOException, BadLocationException {
        write(new OutputStreamWriter(out, StandardCharsets.UTF_8), doc, pos, len);
    }

    @Override
    public void read(Reader in, Document doc, int pos) throws IOException, BadLocationException {
        char[] buf = new char[4096];
        int n;
        while ((n = in.read(buf, 0, buf.length)) != -1) {
            doc.insertString(pos, new String(buf, 0, n), null);
            pos += n;
        }
    }

    @Override
    public void write(Writer out, Document doc, int pos, int len) throws IOException, BadLocationException {
        String str = doc.getText(pos, len);
        out.write(str);
        out.flush();
    }

    public static class DefaultEditorKitAction extends AbstractAction {
        interface TextActionConsumer {
            void accept(JTextComponent c);
        }
        private final TextActionConsumer consumer;

        public DefaultEditorKitAction(String name, TextActionConsumer consumer) {
            super(name);
            this.consumer = consumer;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() instanceof JTextComponent c) {
                consumer.accept(c);
            }
        }
    }
}
