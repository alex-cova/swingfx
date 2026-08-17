package org.jdesktop.beansbinding;

import java.util.EventListener;

/**
 * A listener that is notified when the state of a {@link Property} changes.
 */
public interface PropertyStateListener extends EventListener {

    /**
     * Called when the state of a property has changed.
     *
     * @param pse the event describing the property state change
     */
    void propertyStateChanged(PropertyStateEvent pse);
}
