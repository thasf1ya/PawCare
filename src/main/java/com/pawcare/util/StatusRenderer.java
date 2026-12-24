
package com.pawcare.util;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class StatusRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        super.getTableCellRendererComponent(
                table, value, isSelected,
                hasFocus, row, column);

        setHorizontalAlignment(SwingConstants.CENTER);

        setFont(new Font(
                "Segoe UI", Font.BOLD, 12));

        String status = String.valueOf(value);

        switch (status) {

            case "COMPLETED" -> {

                setText("Completed");

                setBackground(new Color(227, 237, 228));

                setForeground(new Color(53, 94, 72));
            }

            case "SCHEDULED" -> {

                setText("Scheduled");

                setBackground(new Color(251, 241, 217));

                setForeground(new Color(148, 106, 37));
            }

            case "CANCELLED" -> {

                setText("Cancelled");

                setBackground(new Color(248, 229, 229));

                setForeground(new Color(163, 79, 79));
            }

            default -> {

                setBackground(Theme.WHITE);

                setForeground(Theme.TEXT);
            }
        }

        if (isSelected) {

            setBackground(getBackground().darker());
        }

        return this;
    }
}
