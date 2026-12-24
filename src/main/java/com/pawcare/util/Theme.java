
package com.pawcare.util;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;

public class Theme {

    public static final Color CREAM =
            new Color(248, 249, 245);

    public static final Color SOFT_SAGE =
            new Color(227, 237, 228);

    public static final Color SAGE =
            new Color(120, 154, 130);

    public static final Color FOREST =
            new Color(53, 94, 72);

    public static final Color TEXT =
            new Color(38, 56, 45);

    public static final Color MUTED =
            new Color(117, 130, 120);

    public static final Color WHITE = Color.WHITE;

    public static void setup() {

        FlatLightLaf.setup();

        UIManager.put("defaultFont",
                new Font("Segoe UI", Font.PLAIN, 14));

        UIManager.put("Panel.background", CREAM);
        UIManager.put("Label.foreground", TEXT);

        UIManager.put("Button.arc", 15);
        UIManager.put("Component.arc", 12);
        UIManager.put("TextComponent.arc", 12);

        UIManager.put("Button.background", FOREST);
        UIManager.put("Button.foreground", WHITE);

        UIManager.put("Component.focusColor", SAGE);

        UIManager.put("Table.rowHeight", 35);
        UIManager.put("Table.selectionBackground", SOFT_SAGE);
        UIManager.put("Table.selectionForeground", TEXT);
        UIManager.put("TableHeader.background", SOFT_SAGE);
        UIManager.put("TableHeader.foreground", FOREST);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", false);

        UIManager.put("ScrollBar.width", 10);
        UIManager.put("TextField.background", WHITE);
        UIManager.put("ComboBox.background", WHITE);
    }

    public static JButton button(String text) {

        JButton button = new JButton(text);

        button.setBackground(FOREST);
        button.setForeground(WHITE);
        button.setFocusPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        return button;
    }
}
