package org.example;

import org.junit.jupiter.api.Test;
import swingfx.awt.Color;
import swingfx.awt.Font;
import swingfx.awt.font.FontRenderContext;
import swingfx.awt.font.TextAttribute;
import swingfx.awt.font.TextLayout;
import swingfx.swing.JEditorPane;
import swingfx.swing.JTextPane;
import swingfx.swing.text.*;
import swingfx.swing.text.html.HTML;
import swingfx.swing.text.html.HTMLDocument;
import swingfx.swing.text.html.HTMLEditorKit;

import static org.junit.jupiter.api.Assertions.*;

public class FontLayoutAndTextTest {

    @Test
    public void testFontRenderContextAndTextLayout() {
        Font font = new Font("SansSerif", Font.BOLD, 14);
        FontRenderContext frc = new FontRenderContext(null, true, true);
        assertTrue(frc.isAntiAliased());
        assertTrue(frc.usesFractionalMetrics());

        TextLayout layout = new TextLayout("Hello SwingFx TextLayout", font, frc);
        assertEquals(24, layout.getCharacterCount());
        assertTrue(layout.getAdvance() > 0);
        assertTrue(layout.getAscent() > 0);
        assertNotNull(layout.getBounds());
    }

    @Test
    public void testTextAttributeConstants() {
        assertNotNull(TextAttribute.FONT);
        assertNotNull(TextAttribute.FOREGROUND);
        assertNotNull(TextAttribute.BACKGROUND);
        assertNotNull(TextAttribute.UNDERLINE);
        assertEquals(Float.valueOf(2.0f), TextAttribute.WEIGHT_BOLD);
    }

    @Test
    public void testStyleAndStyleContext() {
        StyleContext sc = new StyleContext();
        Style style = sc.addStyle("CustomHeading", null);
        StyleConstants.setFontFamily(style, "Monospaced");
        StyleConstants.setFontSize(style, 18);
        StyleConstants.setBold(style, true);
        StyleConstants.setForeground(style, Color.RED);

        assertEquals("Monospaced", StyleConstants.getFontFamily(style));
        assertEquals(18, StyleConstants.getFontSize(style));
        assertTrue(StyleConstants.isBold(style));
        assertEquals(Color.RED, StyleConstants.getForeground(style));

        Font f = sc.getFont(style);
        assertEquals(18, f.getSize());
        assertTrue(f.isBold());
    }

    @Test
    public void testDefaultStyledDocument() throws Exception {
        DefaultStyledDocument doc = new DefaultStyledDocument();
        doc.insertString(0, "Formatted Text Line", null);
        assertEquals("Formatted Text Line", doc.getText(0, doc.getLength()));

        SimpleAttributeSet attr = new SimpleAttributeSet();
        StyleConstants.setItalic(attr, true);
        doc.setCharacterAttributes(0, 9, attr, false);

        assertEquals(19, doc.getLength());
    }

    @Test
    public void testEditorKitsAndHtmlSupport() {
        DefaultEditorKit plainKit = new DefaultEditorKit();
        assertEquals("text/plain", plainKit.getContentType());
        assertTrue(plainKit.createDefaultDocument() instanceof PlainDocument);

        HTMLEditorKit htmlKit = new HTMLEditorKit();
        assertEquals("text/html", htmlKit.getContentType());
        Document htmlDoc = htmlKit.createDefaultDocument();
        assertTrue(htmlDoc instanceof HTMLDocument);

        assertNotNull(HTML.Tag.HTML);
        assertNotNull(HTML.Tag.BODY);
        assertNotNull(HTML.Tag.TABLE);
        assertNotNull(HTML.Attribute.HREF);
    }

    @Test
    public void testCaretHighlighterAndTabSet() throws Exception {
        DefaultCaret caret = new DefaultCaret();
        caret.setDot(5);
        assertEquals(5, caret.getDot());
        assertEquals(5, caret.getMark());

        DefaultHighlighter highlighter = new DefaultHighlighter();
        Object tag = highlighter.addHighlight(2, 8, null);
        assertNotNull(tag);
        assertEquals(1, highlighter.getHighlights().length);
        highlighter.removeHighlight(tag);
        assertEquals(0, highlighter.getHighlights().length);

        TabStop[] tabs = new TabStop[]{
                new TabStop(72.0f, TabStop.ALIGN_LEFT, TabStop.LEAD_NONE),
                new TabStop(144.0f, TabStop.ALIGN_RIGHT, TabStop.LEAD_DOTS)
        };
        TabSet tabSet = new TabSet(tabs);
        assertEquals(2, tabSet.getTabCount());
        assertEquals(144.0f, tabSet.getTabAfter(80.0f).getPosition());
    }
}
