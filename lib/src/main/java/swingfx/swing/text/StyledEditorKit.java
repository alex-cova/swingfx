package swingfx.swing.text;

import swingfx.swing.Action;

/**
 * This is the set of things needed by a text component to be a reasonably functioning editor for styled text.
 */
public class StyledEditorKit extends DefaultEditorKit {

    public StyledEditorKit() {}

    @Override
    public String getContentType() {
        return "text/rtf";
    }

    @Override
    public Document createDefaultDocument() {
        return new DefaultStyledDocument();
    }

    public static class BoldAction extends StyledTextAction {
        public BoldAction() { super("font-bold"); }
        @Override
        public void actionPerformed(swingfx.awt.event.ActionEvent e) {
            // Apply bold formatting
        }
    }

    public static class ItalicAction extends StyledTextAction {
        public ItalicAction() { super("font-italic"); }
        @Override
        public void actionPerformed(swingfx.awt.event.ActionEvent e) {
            // Apply italic formatting
        }
    }

    public static class UnderlineAction extends StyledTextAction {
        public UnderlineAction() { super("font-underline"); }
        @Override
        public void actionPerformed(swingfx.awt.event.ActionEvent e) {
            // Apply underline formatting
        }
    }

    public static class FontSizeAction extends StyledTextAction {
        private final int size;
        public FontSizeAction(String actionName, int size) {
            super(actionName);
            this.size = size;
        }
        @Override
        public void actionPerformed(swingfx.awt.event.ActionEvent e) {}
    }

    public static class FontFamilyAction extends StyledTextAction {
        private final String family;
        public FontFamilyAction(String actionName, String family) {
            super(actionName);
            this.family = family;
        }
        @Override
        public void actionPerformed(swingfx.awt.event.ActionEvent e) {}
    }

    public static class ForegroundAction extends StyledTextAction {
        private final swingfx.awt.Color fg;
        public ForegroundAction(String actionName, swingfx.awt.Color fg) {
            super(actionName);
            this.fg = fg;
        }
        @Override
        public void actionPerformed(swingfx.awt.event.ActionEvent e) {}
    }

    public static class AlignmentAction extends StyledTextAction {
        private final int a;
        public AlignmentAction(String actionName, int a) {
            super(actionName);
            this.a = a;
        }
        @Override
        public void actionPerformed(swingfx.awt.event.ActionEvent e) {}
    }

    public abstract static class StyledTextAction extends swingfx.swing.AbstractAction {
        public StyledTextAction(String nm) {
            super(nm);
        }
    }
}
