
package com.pawcare.ui;

import com.pawcare.model.*;
import com.pawcare.storage.FileStorage;
import com.pawcare.util.Theme;
import com.pawcare.util.TableFilter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class VeterinarianPanel extends JPanel {

    private final ArrayList<Veterinarian> vets =
            FileStorage.load(FileStorage.VET_FILE);

    private final JTextField nameField =
            new JTextField();

    private final JTextField specializationField =
            new JTextField();

    private final JTextField contactField =
            new JTextField();

    private final DefaultTableModel tableModel =
            new DefaultTableModel(
                    new String[]{
                            "ID", "Name",
                            "Specialization", "Contact"
                    }, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private final JTable table = new JTable(tableModel);

    public VeterinarianPanel() {

        setLayout(new BorderLayout(0, 20));

        setBorder(
                new EmptyBorder(25, 30, 25, 30));

        JPanel top =
                new JPanel(new BorderLayout(0, 15));

        JLabel heading =
                new JLabel("Veterinarian Management");

        heading.setFont(
                new Font("Georgia", Font.BOLD, 30));

        heading.setForeground(Theme.FOREST);

        top.add(heading, BorderLayout.NORTH);
        top.add(createForm(), BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);

        table.setRowHeight(35);

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        table.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        selectVet();
                    }
                });

        JPanel tablePanel =
                new JPanel(new BorderLayout(0, 10));

        JLabel tableTitle =
                new JLabel("Registered Veterinarians");

        tableTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 18));

        // Search bar
        JPanel tableTop =
                new JPanel(new BorderLayout(0, 10));

        tableTop.add(tableTitle, BorderLayout.NORTH);

        tableTop.add(
                TableFilter.create(
                        table,
                        "Search veterinarians or specialization...",
                        new String[]{"All"},
                        -1
                ),
                BorderLayout.CENTER
        );

        tablePanel.add(tableTop, BorderLayout.NORTH);

        tablePanel.add(
                new JScrollPane(table),
                BorderLayout.CENTER);

        add(tablePanel, BorderLayout.CENTER);

        refreshTable();
    }

    private JPanel createForm() {

        JPanel form =
                new JPanel(new BorderLayout(0, 15));

        form.setBackground(Theme.WHITE);

        form.setBorder(
                new EmptyBorder(20, 20, 20, 20));

        JPanel fields =
                new JPanel(new GridLayout(2, 2, 15, 12));

        fields.setOpaque(false);

        fields.add(field(
                "Veterinarian Name", nameField));

        fields.add(field(
                "Specialization", specializationField));

        fields.add(field(
                "Contact Number", contactField));

        JPanel empty = new JPanel();
        empty.setOpaque(false);

        fields.add(empty);

        form.add(fields, BorderLayout.CENTER);

        JPanel buttons =
                new JPanel(new FlowLayout(
                        FlowLayout.LEFT, 10, 0));

        buttons.setOpaque(false);

        JButton add =
                Theme.button("Add Veterinarian");

        JButton update = Theme.button("Update");
        JButton delete = Theme.button("Delete");
        JButton clear = Theme.button("Clear");

        delete.setBackground(new Color(170, 75, 75));

        clear.setBackground(Theme.SOFT_SAGE);
        clear.setForeground(Theme.FOREST);

        add.addActionListener(e -> addVet());
        update.addActionListener(e -> updateVet());
        delete.addActionListener(e -> deleteVet());
        clear.addActionListener(e -> clearForm());

        buttons.add(add);
        buttons.add(update);
        buttons.add(delete);
        buttons.add(clear);

        form.add(buttons, BorderLayout.SOUTH);

        return form;
    }

    private JPanel field(String label, JComponent input) {

        JPanel panel =
                new JPanel(new BorderLayout(0, 5));

        panel.setOpaque(false);

        input.setPreferredSize(new Dimension(200, 35));

        panel.add(new JLabel(label), BorderLayout.NORTH);
        panel.add(input, BorderLayout.CENTER);

        return panel;
    }

    private int nextId() {

        int max = 0;

        for (Veterinarian vet : vets) {

            max = Math.max(max, vet.getVetId());
        }

        return max + 1;
    }

    private boolean validInput() {

        if (nameField.getText().trim().isEmpty()
                || specializationField.getText().trim().isEmpty()
                || contactField.getText().trim().isEmpty()) {

            message("Please fill in all fields.");
            return false;
        }

        return true;
    }

    private void addVet() {

        if (!validInput()) return;

        Veterinarian vet = new Veterinarian(
                nextId(),
                nameField.getText().trim(),
                specializationField.getText().trim(),
                contactField.getText().trim()
        );

        vets.add(vet);

        saveRecords();
        clearForm();

        message("Veterinarian added successfully!");
    }

    private void updateVet() {

        int row = TableFilter.selectedRow(table);

        if (row == -1) {

            message("Please select a veterinarian first.");
            return;
        }

        if (!validInput()) return;

        Veterinarian vet = vets.get(row);

        vet.setName(nameField.getText().trim());

        vet.setSpecialization(
                specializationField.getText().trim());

        vet.setContact(
                contactField.getText().trim());

        saveRecords();
        clearForm();

        message("Veterinarian updated successfully!");
    }

    private void deleteVet() {

        int row = TableFilter.selectedRow(table);

        if (row == -1) {

            message("Please select a veterinarian first.");
            return;
        }

        Veterinarian vet = vets.get(row);

        ArrayList<Appointment> appointments =
                FileStorage.load(
                        FileStorage.APPOINTMENT_FILE);

        for (Appointment appointment : appointments) {

            if (appointment.getVetId() == vet.getVetId()) {

                message(
                        "This veterinarian has appointment records.\n"
                                + "Delete those appointments first.");

                return;
            }
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Delete this veterinarian?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            vets.remove(row);

            saveRecords();
            clearForm();

            message("Veterinarian deleted successfully!");
        }
    }

    private void selectVet() {

        int row = TableFilter.selectedRow(table);

        if (row < 0 || row >= vets.size()) return;

        Veterinarian vet = vets.get(row);

        nameField.setText(vet.getName());

        specializationField.setText(
                vet.getSpecialization());

        contactField.setText(vet.getContact());
    }

    private void clearForm() {

        table.clearSelection();

        nameField.setText("");
        specializationField.setText("");
        contactField.setText("");
    }

    private void saveRecords() {

        FileStorage.save(FileStorage.VET_FILE, vets);

        refreshTable();
    }

    private void refreshTable() {

        table.clearSelection();
        tableModel.setRowCount(0);

        for (Veterinarian vet : vets) {

            tableModel.addRow(new Object[]{
                    vet.getVetId(),
                    vet.getName(),
                    vet.getSpecialization(),
                    vet.getContact()
            });
        }
    }

    private void message(String text) {

        JOptionPane.showMessageDialog(this, text);
    }
}
