
package com.pawcare.util;

import javax.swing.*;
import java.awt.*;

public class IconUtil {

    public static Icon create(String type, Color color, int size) {

        return new Icon() {

            @Override
            public int getIconWidth() {
                return size;
            }

            @Override
            public int getIconHeight() {
                return size;
            }

            @Override
            public void paintIcon(
                    Component c, Graphics g, int x, int y) {

                Graphics2D p = (Graphics2D) g.create();

                p.translate(x, y);
                p.scale(size / 24.0, size / 24.0);

                p.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                p.setColor(color);

                p.setStroke(new BasicStroke(
                        1.8f,
                        BasicStroke.CAP_ROUND,
                        BasicStroke.JOIN_ROUND));

                switch (type) {

                    case "home" -> {
                        p.drawRoundRect(3, 3, 7, 7, 2, 2);
                        p.drawRoundRect(14, 3, 7, 7, 2, 2);
                        p.drawRoundRect(3, 14, 7, 7, 2, 2);
                        p.drawRoundRect(14, 14, 7, 7, 2, 2);
                    }

                    case "paw" -> {
                        p.fillOval(6, 12, 12, 9);
                        p.fillOval(2, 7, 5, 6);
                        p.fillOval(7, 3, 4, 7);
                        p.fillOval(13, 3, 4, 7);
                        p.fillOval(18, 7, 5, 6);
                    }

                    case "vet" -> {
                        p.drawRoundRect(3, 5, 18, 16, 4, 4);
                        p.drawRoundRect(8, 2, 8, 4, 2, 2);
                        p.drawLine(12, 9, 12, 17);
                        p.drawLine(8, 13, 16, 13);
                    }

                    case "calendar" -> {
                        p.drawRoundRect(3, 5, 18, 16, 3, 3);
                        p.drawLine(3, 10, 21, 10);
                        p.drawLine(8, 2, 8, 7);
                        p.drawLine(16, 2, 16, 7);
                        p.fillOval(7, 13, 3, 3);
                        p.fillOval(14, 13, 3, 3);
                    }

                    case "check" -> {
                        p.drawOval(3, 3, 18, 18);
                        p.drawLine(7, 12, 10, 15);
                        p.drawLine(10, 15, 17, 8);
                    }

                    case "tip" -> {
                        p.drawOval(6, 2, 12, 13);
                        p.drawLine(9, 15, 9, 18);
                        p.drawLine(15, 15, 15, 18);
                        p.drawLine(9, 18, 15, 18);
                        p.drawLine(10, 21, 14, 21);
                    }

                    default -> p.drawOval(4, 4, 16, 16);
                }

                p.dispose();
            }
        };
    }
}
