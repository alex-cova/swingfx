package org.example;

import org.junit.jupiter.api.Test;
import swingfx.awt.BufferedImage;
import swingfx.awt.Desktop;
import swingfx.awt.Menu;
import swingfx.awt.MenuItem;
import swingfx.awt.PopupMenu;
import swingfx.awt.SystemTray;
import swingfx.awt.TrayIcon;

import static org.junit.jupiter.api.Assertions.*;

public class DesktopAndSystemTrayTest {

    @Test
    public void testDesktopAPI() {
        assertTrue(Desktop.isDesktopSupported());
        Desktop desktop = Desktop.getDesktop();
        assertNotNull(desktop);

        assertTrue(desktop.isSupported(Desktop.Action.BROWSE));
        assertTrue(desktop.isSupported(Desktop.Action.OPEN));
    }

    @Test
    public void testMenuAndPopupMenu() {
        Menu fileMenu = new Menu("File");
        MenuItem openItem = new MenuItem("Open");
        MenuItem saveItem = new MenuItem("Save");

        fileMenu.add(openItem);
        fileMenu.addSeparator();
        fileMenu.add(saveItem);

        assertEquals(3, fileMenu.getItemCount());
        assertEquals("Open", fileMenu.getItem(0).getLabel());

        final boolean[] clicked = new boolean[1];
        openItem.addActionListener(e -> clicked[0] = true);
        openItem.fireActionPerformed();
        assertTrue(clicked[0]);

        PopupMenu popup = new PopupMenu("Context");
        popup.add(new MenuItem("Cut"));
        popup.add(new MenuItem("Copy"));
        assertEquals(2, popup.getItemCount());
    }

    @Test
    public void testTrayIconAndSystemTray() {
        BufferedImage iconImage = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        TrayIcon trayIcon = new TrayIcon(iconImage, "SwingFx Notification");

        assertEquals("SwingFx Notification", trayIcon.getToolTip());
        assertEquals(iconImage, trayIcon.getImage());

        trayIcon.setToolTip("Updated ToolTip");
        assertEquals("Updated ToolTip", trayIcon.getToolTip());

        trayIcon.displayMessage("SwingFx", "Ready for deployment", TrayIcon.MessageType.INFO);
    }
}
