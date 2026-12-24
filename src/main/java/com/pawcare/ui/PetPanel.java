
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

public class PetPanel extends JPanel {

    private final ArrayList<Pet> pets =
            FileStorage.load(FileStorage.PET_FILE);

    private final JTextField nameField = new JTextField();
    private final JTextField ageField = new JTextField();
    private final JTextField ownerField = new JTextField();
    private final JTextField contactField = new JTextField();

    private final JRadioButton cat = new JRadioButton("Cat");
    private final JRadioButton dog = new JRadioButton("Dog");
    private final JRadioButton bird = new JRadioButton("Bird");
    private final JRadioButton other = new JRadioButton("Other");

    private final ButtonGroup typeGroup = new ButtonGroup();

    private final DefaultTableModel tableModel =
            new DefaultTableModel(
                    new String[]{
                            "ID", "Name", "Type",
                            "Age", "Owner", "Contact"
                    }, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private final JTable table = new JTable(tableModel);

    public PetPanel() {

        setLayout(new BorderLayout(0, 20));
        setBorder(new EmptyBorder(25, 30, 25, 30));

        JPanel top = new JPanel(new BorderLayout(0, 15));

        JLabel heading = new JLabel("Pet Management");

        heading.setFont(new Font("Georgia", Font.BOLD, 30));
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
                        selectPet();
                    }
                });

        JPanel tablePanel =
                new JPanel(new BorderLayout(0, 10));

        JLabel tableTitle = new JLabel("Registered Pets");

        tableTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 18));

        // Search and filtering
        JPanel tableTop =
                new JPanel(new BorderLayout(0, 10));

        tableTop.add(tableTitle, BorderLayout.NORTH);

        tableTop.add(
                TableFilter.create(
                        table,
                        "Search pets or owners...",
                        new String[]{
                                "All Animals",
                                "CAT",
                                "DOG",
                                "BIRD",
                                "OTHER"
                        },
                        2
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

        fields.add(field("Pet Name", nameField));
        fields.add(field("Age (Years)", ageField));
        fields.add(field("Owner Name", ownerField));
        fields.add(field("Contact Number", contactField));

        form.add(fields, BorderLayout.NORTH);

        JPanel types =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        types.setOpaque(false);

        typeGroup.add(cat);
        typeGroup.add(dog);
        typeGroup.add(bird);
        typeGroup.add(other);

        cat.setSelected(true);

        types.add(new JLabel("Animal Type:"));

        for (JRadioButton radio :
                new JRadioButton[]{cat, dog, bird, other}) {

            radio.setOpaque(false);
            types.add(radio);
        }

        form.add(types, BorderLayout.CENTER);

        JPanel buttons =
                new JPanel(new FlowLayout(
                        FlowLayout.LEFT, 10, 0));

        buttons.setOpaque(false);

        JButton add = Theme.button("Add Pet");
        JButton update = Theme.button("Update");
        JButton delete = Theme.button("Delete");
        JButton clear = Theme.button("Clear");

        delete.setBackground(new Color(170, 75, 75));

        clear.setBackground(Theme.SOFT_SAGE);
        clear.setForeground(Theme.FOREST);

        add.addActionListener(e -> addPet());
        update.addActionListener(e -> updatePet());
        delete.addActionListener(e -> deletePet());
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

    private AnimalType getAnimalType() {

        if (dog.isSelected()) return AnimalType.DOG;
        if (bird.isSelected()) return AnimalType.BIRD;
        if (other.isSelected()) return AnimalType.OTHER;

        return AnimalType.CAT;
    }

    private int nextId() {

        int max = 0;

        for (Pet pet : pets) {
            max = Math.max(max, pet.getPetId());
        }

        return max + 1;
    }

    private boolean validInput() {

        if (nameField.getText().trim().isEmpty()
                || ageField.getText().trim().isEmpty()
                || ownerField.getText().trim().isEmpty()
                || contactField.getText().trim().isEmpty()) {

            message("Please fill in all fields.");
            return false;
        }

        try {

            int age = Integer.parseInt(
                    ageField.getText().trim());

            if (age < 0) {
                message("Age cannot be negative.");
                return false;
            }

        } catch (NumberFormatException e) {

            message("Please enter a valid age.");
            return false;
        }

        return true;
    }

    private void addPet() {

        if (!validInput()) return;

        Pet pet = new Pet(
                nextId(),
                nameField.getText().trim(),
                getAnimalType(),
                Integer.parseInt(ageField.getText().trim()),
                ownerField.getText().trim(),
                contactField.getText().trim()
        );

        pets.add(pet);

        saveRecords();
        clearForm();

        message("Pet added successfully!");
    }

    private void updatePet() {

        int row = TableFilter.selectedRow(table);

        if (row == -1) {

            message("Please select a pet first.");
            return;
        }

        if (!validInput()) return;

        Pet pet = pets.get(row);

        pet.setName(nameField.getText().trim());
        pet.setType(getAnimalType());

        pet.setAge(Integer.parseInt(
                ageField.getText().trim()));

        pet.setOwnerName(ownerField.getText().trim());
        pet.setContact(contactField.getText().trim());

        saveRecords();
        clearForm();

        message("Pet updated successfully!");
    }

    private void deletePet() {

        int row = TableFilter.selectedRow(table);

        if (row == -1) {

            message("Please select a pet first.");
            return;
        }

        Pet pet = pets.get(row);

        ArrayList<Appointment> appointments =
                FileStorage.load(
                        FileStorage.APPOINTMENT_FILE);

        for (Appointment appointment : appointments) {

            if (appointment.getPetId() == pet.getPetId()) {

                message(
                        "This pet has appointment records.\n"
                                + "Delete those appointments first.");

                return;
            }
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Delete this pet?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            pets.remove(row);

            saveRecords();
            clearForm();

            message("Pet deleted successfully!");
        }
    }

    private void selectPet() {

        int row = TableFilter.selectedRow(table);

        if (row < 0 || row >= pets.size()) return;

        Pet pet = pets.get(row);

        nameField.setText(pet.getName());

        ageField.setText(
                String.valueOf(pet.getAge()));

        ownerField.setText(pet.getOwnerName());
        contactField.setText(pet.getContact());

        switch (pet.getType()) {

            case CAT -> cat.setSelected(true);
            case DOG -> dog.setSelected(true);
            case BIRD -> bird.setSelected(true);
            case OTHER -> other.setSelected(true);
        }
    }

    private void clearForm() {

        table.clearSelection();

        nameField.setText("");
        ageField.setText("");
        ownerField.setText("");
        contactField.setText("");

        cat.setSelected(true);
    }

    private void saveRecords() {

        FileStorage.save(FileStorage.PET_FILE, pets);

        refreshTable();
    }

    private void refreshTable() {

        table.clearSelection();
        tableModel.setRowCount(0);

        for (Pet pet : pets) {

            tableModel.addRow(new Object[]{
                    pet.getPetId(),
                    pet.getName(),
                    pet.getType(),
                    pet.getAge(),
                    pet.getOwnerName(),
                    pet.getContact()
            });
        }
    }

    private void message(String text) {

        JOptionPane.showMessageDialog(this, text);
    }
}
