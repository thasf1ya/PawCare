
package com.pawcare.ui;

import com.pawcare.model.*;
import com.pawcare.storage.FileStorage;
import com.pawcare.util.Theme;
import com.pawcare.util.TableFilter;
import com.pawcare.util.StatusRenderer;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

public class AppointmentPanel extends JPanel {

    private final ArrayList<Appointment> appointments =
            FileStorage.load(FileStorage.APPOINTMENT_FILE);

    private final ArrayList<Pet> pets =
            FileStorage.load(FileStorage.PET_FILE);

    private final ArrayList<Veterinarian> vets =
            FileStorage.load(FileStorage.VET_FILE);

    private final JComboBox<Pet> petBox =
            new JComboBox<>();

    private final JComboBox<Veterinarian> vetBox =
            new JComboBox<>();

    private final JDateChooser dateChooser =
            new JDateChooser();

    private final JTextField reasonField =
            new JTextField();

    private final JRadioButton scheduled =
            new JRadioButton("Scheduled");

    private final JRadioButton completed =
            new JRadioButton("Completed");

    private final JRadioButton cancelled =
            new JRadioButton("Cancelled");

    private final ButtonGroup statusGroup =
            new ButtonGroup();

    private final SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd MMM yyyy");

    private final DefaultTableModel tableModel =
            new DefaultTableModel(
                    new String[]{
                            "ID", "Pet", "Veterinarian",
                            "Date", "Reason", "Status"
                    }, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private final JTable table = new JTable(tableModel);

    public AppointmentPanel() {

        setLayout(new BorderLayout(0, 20));

        setBorder(
                new EmptyBorder(25, 30, 25, 30));

        JPanel top =
                new JPanel(new BorderLayout(0, 15));

        JLabel heading =
                new JLabel("Appointment Management");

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
                        selectAppointment();
                    }
                });

        JPanel tablePanel =
                new JPanel(new BorderLayout(0, 10));

        JLabel tableTitle =
                new JLabel("Appointment Records");

        tableTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 18));

        // Search and status filtering
        JPanel tableTop =
                new JPanel(new BorderLayout(0, 10));

        tableTop.add(tableTitle, BorderLayout.NORTH);

        tableTop.add(
                TableFilter.create(
                        table,
                        "Search appointments...",
                        new String[]{
                                "All Statuses",
                                "SCHEDULED",
                                "COMPLETED",
                                "CANCELLED"
                        },
                        5
                ),
                BorderLayout.CENTER
        );

        tablePanel.add(tableTop, BorderLayout.NORTH);

        // Color-coded status column
        table.getColumnModel()
                .getColumn(5)
                .setCellRenderer(new StatusRenderer());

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

        for (Pet pet : pets) {
            petBox.addItem(pet);
        }

        for (Veterinarian vet : vets) {
            vetBox.addItem(vet);
        }

        dateChooser.setDateFormatString("dd MMM yyyy");

        dateChooser.setDate(new Date());

        JPanel fields =
                new JPanel(new GridLayout(2, 2, 15, 12));

        fields.setOpaque(false);

        fields.add(field("Select Pet", petBox));

        fields.add(field(
                "Select Veterinarian", vetBox));

        fields.add(field(
                "Appointment Date", dateChooser));

        fields.add(field(
                "Reason for Visit", reasonField));

        form.add(fields, BorderLayout.NORTH);

        JPanel statusPanel =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        statusPanel.setOpaque(false);

        statusGroup.add(scheduled);
        statusGroup.add(completed);
        statusGroup.add(cancelled);

        scheduled.setSelected(true);

        statusPanel.add(new JLabel("Status:"));

        for (JRadioButton radio :
                new JRadioButton[]{
                        scheduled, completed, cancelled
                }) {

            radio.setOpaque(false);
            statusPanel.add(radio);
        }

        form.add(statusPanel, BorderLayout.CENTER);

        JPanel buttons =
                new JPanel(new FlowLayout(
                        FlowLayout.LEFT, 10, 0));

        buttons.setOpaque(false);

        JButton add =
                Theme.button("Add Appointment");

        JButton update = Theme.button("Update");
        JButton delete = Theme.button("Delete");
        JButton clear = Theme.button("Clear");

        delete.setBackground(new Color(170, 75, 75));

        clear.setBackground(Theme.SOFT_SAGE);
        clear.setForeground(Theme.FOREST);

        add.addActionListener(e -> addAppointment());

        update.addActionListener(
                e -> updateAppointment());

        delete.addActionListener(
                e -> deleteAppointment());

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

    private AppointmentStatus getStatus() {

        if (completed.isSelected()) {
            return AppointmentStatus.COMPLETED;
        }

        if (cancelled.isSelected()) {
            return AppointmentStatus.CANCELLED;
        }

        return AppointmentStatus.SCHEDULED;
    }

    private int nextId() {

        int max = 0;

        for (Appointment appointment : appointments) {

            max = Math.max(
                    max, appointment.getAppointmentId());
        }

        return max + 1;
    }

    private boolean validInput() {

        if (petBox.getSelectedItem() == null) {

            message("Please register and select a pet.");
            return false;
        }

        if (vetBox.getSelectedItem() == null) {

            message("Please register and select a veterinarian.");
            return false;
        }

        if (dateChooser.getDate() == null) {

            message("Please select a date.");
            return false;
        }

        if (reasonField.getText().trim().isEmpty()) {

            message("Please enter the reason for visit.");
            return false;
        }

        return true;
    }

    private void addAppointment() {

        if (!validInput()) return;

        Pet pet = (Pet) petBox.getSelectedItem();

        Veterinarian vet =
                (Veterinarian) vetBox.getSelectedItem();

        Appointment appointment = new Appointment(
                nextId(),
                pet.getPetId(),
                vet.getVetId(),
                dateChooser.getDate(),
                reasonField.getText().trim(),
                getStatus()
        );

        appointments.add(appointment);

        saveRecords();
        clearForm();

        message("Appointment added successfully!");
    }

    private void updateAppointment() {

        int row = TableFilter.selectedRow(table);

        if (row == -1) {

            message("Please select an appointment first.");
            return;
        }

        if (!validInput()) return;

        Appointment appointment = appointments.get(row);

        Pet pet = (Pet) petBox.getSelectedItem();

        Veterinarian vet =
                (Veterinarian) vetBox.getSelectedItem();

        appointment.setPetId(pet.getPetId());
        appointment.setVetId(vet.getVetId());
        appointment.setDate(dateChooser.getDate());

        appointment.setReason(
                reasonField.getText().trim());

        appointment.setStatus(getStatus());

        saveRecords();
        clearForm();

        message("Appointment updated successfully!");
    }

    private void deleteAppointment() {

        int row = TableFilter.selectedRow(table);

        if (row == -1) {

            message("Please select an appointment first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Delete this appointment?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            appointments.remove(row);

            saveRecords();
            clearForm();

            message("Appointment deleted successfully!");
        }
    }

    private void selectAppointment() {

        int row = TableFilter.selectedRow(table);

        if (row < 0 || row >= appointments.size()) return;

        Appointment appointment = appointments.get(row);

        petBox.setSelectedIndex(-1);
        vetBox.setSelectedIndex(-1);

        for (Pet pet : pets) {

            if (pet.getPetId() == appointment.getPetId()) {

                petBox.setSelectedItem(pet);
                break;
            }
        }

        for (Veterinarian vet : vets) {

            if (vet.getVetId() == appointment.getVetId()) {

                vetBox.setSelectedItem(vet);
                break;
            }
        }

        dateChooser.setDate(appointment.getDate());

        reasonField.setText(appointment.getReason());

        switch (appointment.getStatus()) {

            case SCHEDULED -> scheduled.setSelected(true);

            case COMPLETED -> completed.setSelected(true);

            case CANCELLED -> cancelled.setSelected(true);
        }
    }

    private String getPetName(int id) {

        for (Pet pet : pets) {

            if (pet.getPetId() == id) {
                return pet.getName();
            }
        }

        return "Unknown";
    }

    private String getVetName(int id) {

        for (Veterinarian vet : vets) {

            if (vet.getVetId() == id) {
                return vet.getName();
            }
        }

        return "Unknown";
    }

    private void clearForm() {

        table.clearSelection();

        if (petBox.getItemCount() > 0) {
            petBox.setSelectedIndex(0);
        }

        if (vetBox.getItemCount() > 0) {
            vetBox.setSelectedIndex(0);
        }

        dateChooser.setDate(new Date());

        reasonField.setText("");

        scheduled.setSelected(true);
    }

    private void saveRecords() {

        FileStorage.save(
                FileStorage.APPOINTMENT_FILE,
                appointments
        );

        refreshTable();
    }

    private void refreshTable() {

        table.clearSelection();
        tableModel.setRowCount(0);

        for (Appointment appointment : appointments) {

            tableModel.addRow(new Object[]{
                    appointment.getAppointmentId(),

                    getPetName(appointment.getPetId()),

                    getVetName(appointment.getVetId()),

                    dateFormat.format(appointment.getDate()),

                    appointment.getReason(),

                    appointment.getStatus()
            });
        }
    }

    private void message(String text) {

        JOptionPane.showMessageDialog(this, text);
    }
}
