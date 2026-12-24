
package com.pawcare.util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class TableFilter {

    public static JPanel create(
            JTable table,
            String placeholder,
            String[] options,
            int filterColumn) {

        DefaultTableModel model =
                (DefaultTableModel) table.getModel();

        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(model);

        table.setRowSorter(sorter);

        JPanel panel = new JPanel(
                new BorderLayout(12, 0));

        panel.setBorder(
                new EmptyBorder(0, 0, 5, 0));

        JTextField search = new JTextField();

        search.putClientProperty(
                "JTextField.placeholderText",
                placeholder);

        search.setPreferredSize(
                new Dimension(250, 36));

        JComboBox<String> filter =
                new JComboBox<>(options);

        filter.setPreferredSize(
                new Dimension(150, 36));

        Runnable applyFilter = () -> {

            ArrayList<RowFilter<DefaultTableModel, Integer>>
                    filters = new ArrayList<>();

            String text = search.getText().trim();

            if (!text.isEmpty()) {

                filters.add(RowFilter.regexFilter(
                        "(?i)" + Pattern.quote(text)));
            }

            if (filter.getSelectedIndex() > 0
                    && filterColumn >= 0) {

                String selected =
                        (String) filter.getSelectedItem();

                filters.add(RowFilter.regexFilter(
                        "(?i)^" + Pattern.quote(selected) + "$",
                        filterColumn));
            }

            sorter.setRowFilter(
                    filters.isEmpty()
                            ? null
                            : RowFilter.andFilter(filters));
        };

        search.getDocument().addDocumentListener(
                new DocumentListener() {

                    public void insertUpdate(DocumentEvent e) {
                        applyFilter.run();
                    }

                    public void removeUpdate(DocumentEvent e) {
                        applyFilter.run();
                    }

                    public void changedUpdate(DocumentEvent e) {
                        applyFilter.run();
                    }
                });

        filter.addActionListener(e -> applyFilter.run());

        JButton clear = Theme.button("Reset");

        clear.setBackground(Theme.SOFT_SAGE);
        clear.setForeground(Theme.FOREST);

        clear.addActionListener(e -> {

            search.setText("");
            filter.setSelectedIndex(0);
            applyFilter.run();
        });

        JPanel right = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0));

        if (options.length > 1) {
            right.add(filter);
        }

        right.add(clear);

        panel.add(search, BorderLayout.CENTER);
        panel.add(right, BorderLayout.EAST);

        return panel;
    }

    // Get the correct record even after filtering or sorting
    public static int selectedRow(JTable table) {

        int row = table.getSelectedRow();

        if (row == -1) {
            return -1;
        }

        return table.convertRowIndexToModel(row);
    }
}
