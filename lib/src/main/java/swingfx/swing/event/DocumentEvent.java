package swingfx.swing.event;

import swingfx.swing.text.Document;
import swingfx.swing.text.Element;

/**
 * Interface for document change notifications.
 */
public interface DocumentEvent {
    int getOffset();
    int getLength();
    Document getDocument();
    EventType getType();
    ElementChange getChange(Element elem);

    final class EventType {
        public static final EventType INSERT = new EventType("INSERT");
        public static final EventType REMOVE = new EventType("REMOVE");
        public static final EventType CHANGE = new EventType("CHANGE");

        private final String typeString;
        private EventType(String s) { this.typeString = s; }
        @Override public String toString() { return typeString; }
    }

    interface ElementChange {
        Element getElement();
        int getIndex();
        Element[] getChildrenRemoved();
        Element[] getChildrenAdded();
    }
}
