package swingfx.swing.text.html;

import java.io.Serializable;

/**
 * Constants used in the HTML parser and document model.
 */
public class HTML {

    public static class Tag implements Serializable {
        public static final Tag A = new Tag("a");
        public static final Tag B = new Tag("b");
        public static final Tag BODY = new Tag("body");
        public static final Tag BR = new Tag("br");
        public static final Tag CENTER = new Tag("center");
        public static final Tag CODE = new Tag("code");
        public static final Tag DIV = new Tag("div");
        public static final Tag EM = new Tag("em");
        public static final Tag FONT = new Tag("font");
        public static final Tag H1 = new Tag("h1");
        public static final Tag H2 = new Tag("h2");
        public static final Tag H3 = new Tag("h3");
        public static final Tag H4 = new Tag("h4");
        public static final Tag H5 = new Tag("h5");
        public static final Tag H6 = new Tag("h6");
        public static final Tag HEAD = new Tag("head");
        public static final Tag HR = new Tag("hr");
        public static final Tag HTML = new Tag("html");
        public static final Tag I = new Tag("i");
        public static final Tag IMG = new Tag("img");
        public static final Tag LI = new Tag("li");
        public static final Tag OL = new Tag("ol");
        public static final Tag P = new Tag("p");
        public static final Tag PRE = new Tag("pre");
        public static final Tag S = new Tag("s");
        public static final Tag SMALL = new Tag("small");
        public static final Tag SPAN = new Tag("span");
        public static final Tag STRIKE = new Tag("strike");
        public static final Tag STRONG = new Tag("strong");
        public static final Tag STYLE = new Tag("style");
        public static final Tag SUB = new Tag("sub");
        public static final Tag SUP = new Tag("sup");
        public static final Tag TABLE = new Tag("table");
        public static final Tag TD = new Tag("td");
        public static final Tag TH = new Tag("th");
        public static final Tag TITLE = new Tag("title");
        public static final Tag TR = new Tag("tr");
        public static final Tag TT = new Tag("tt");
        public static final Tag U = new Tag("u");
        public static final Tag UL = new Tag("ul");

        private final String name;

        public Tag() {
            this(null);
        }

        protected Tag(String id) {
            this.name = id;
        }

        @Override
        public String toString() {
            return name != null ? name : "";
        }
    }

    public static class Attribute implements Serializable {
        public static final Attribute ACTION = new Attribute("action");
        public static final Attribute ALIGN = new Attribute("align");
        public static final Attribute BGCOLOR = new Attribute("bgcolor");
        public static final Attribute BORDER = new Attribute("border");
        public static final Attribute CELLPADDING = new Attribute("cellpadding");
        public static final Attribute CELLSPACING = new Attribute("cellspacing");
        public static final Attribute CLASS = new Attribute("class");
        public static final Attribute COLOR = new Attribute("color");
        public static final Attribute FACE = new Attribute("face");
        public static final Attribute HEIGHT = new Attribute("height");
        public static final Attribute HREF = new Attribute("href");
        public static final Attribute ID = new Attribute("id");
        public static final Attribute NAME = new Attribute("name");
        public static final Attribute SIZE = new Attribute("size");
        public static final Attribute SRC = new Attribute("src");
        public static final Attribute STYLE = new Attribute("style");
        public static final Attribute TITLE = new Attribute("title");
        public static final Attribute TYPE = new Attribute("type");
        public static final Attribute VALUE = new Attribute("value");
        public static final Attribute WIDTH = new Attribute("width");

        private final String name;

        Attribute(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name != null ? name : "";
        }
    }
}
