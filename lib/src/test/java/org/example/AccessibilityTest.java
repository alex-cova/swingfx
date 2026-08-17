package org.example;

import org.junit.jupiter.api.Test;
import swingfx.accessibility.AccessibleContext;
import swingfx.accessibility.AccessibleRole;
import swingfx.accessibility.AccessibleState;
import swingfx.accessibility.AccessibleStateSet;
import swingfx.swing.JButton;
import swingfx.swing.JPanel;
import swingfx.swing.JTextField;

import static org.junit.jupiter.api.Assertions.*;

public class AccessibilityTest {

    @Test
    public void testAccessibleStateSet() {
        AccessibleStateSet set = new AccessibleStateSet();
        set.add(AccessibleState.ENABLED);
        set.add(AccessibleState.VISIBLE);
        set.add(AccessibleState.FOCUSABLE);

        assertTrue(set.contains(AccessibleState.ENABLED));
        assertTrue(set.contains(AccessibleState.VISIBLE));
        assertFalse(set.contains(AccessibleState.PRESSED));

        set.remove(AccessibleState.VISIBLE);
        assertFalse(set.contains(AccessibleState.VISIBLE));
    }

    @Test
    public void testComponentAccessibleContext() {
        JButton button = new JButton("Submit");
        button.setToolTipText("Click to submit data");

        AccessibleContext ac = button.getAccessibleContext();
        assertNotNull(ac);
        assertEquals("Submit", ac.getAccessibleName());
        assertEquals("Click to submit data", ac.getAccessibleDescription());
        assertNotNull(ac.getAccessibleComponent());
        assertTrue(ac.getAccessibleStateSet().contains(AccessibleState.ENABLED));
        assertTrue(ac.getAccessibleStateSet().contains(AccessibleState.VISIBLE));

        JTextField textField = new JTextField("Initial");
        AccessibleContext textAc = textField.getAccessibleContext();
        assertNotNull(textAc);
        assertEquals("Initial", textField.getText());

        JPanel panel = new JPanel();
        AccessibleContext panelAc = panel.getAccessibleContext();
        assertNotNull(panelAc);
        assertEquals(AccessibleRole.SWING_COMPONENT, panelAc.getAccessibleRole());
    }
}
