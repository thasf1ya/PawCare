
package com.pawcare;

import com.pawcare.ui.MainFrame;
import com.pawcare.util.Theme;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        Theme.setup();

        SwingUtilities.invokeLater(() -> {

            MainFrame frame = new MainFrame();

            frame.setVisible(true);
        });
    }
}
