
package com.pawcare.ui;

import com.pawcare.model.*;
import com.pawcare.storage.FileStorage;
import com.pawcare.util.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;

public class DashboardPanel extends JPanel {

    private final ArrayList<Pet> pets =
            FileStorage.load(FileStorage.PET_FILE);

    private final ArrayList<Veterinarian> vets =
            FileStorage.load(FileStorage.VET_FILE);

    private final ArrayList<Appointment> appointments =
            FileStorage.load(FileStorage.APPOINTMENT_FILE);

    private final Color GOLD = new Color(190, 153, 87);
    private final Color RED = new Color(190, 115, 115);

    public DashboardPanel(
            Runnable openPets,
            Runnable openVets,
            Runnable openAppointments) {

        setLayout(new BorderLayout());

        JPanel body = new JPanel();

        body.setLayout(
                new BoxLayout(body, BoxLayout.Y_AXIS));

        body.setBorder(
                new EmptyBorder(25, 30, 25, 30));

        // Greeting
        JLabel greeting = new JLabel(getGreeting() + "!");

        greeting.setFont(
                new Font("Georgia", Font.BOLD, 32));

        greeting.setForeground(Theme.FOREST);

        JLabel date = new JLabel(
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern(
                                "EEEE, dd MMMM yyyy")));

        date.setForeground(Theme.MUTED);

        body.add(greeting);
        body.add(Box.createVerticalStrut(5));
        body.add(date);
        body.add(Box.createVerticalStrut(20));

        // Welcome banner
        JPanel banner = createBanner();

        body.add(banner);
        body.add(Box.createVerticalStrut(20));

        // Statistics
        JPanel stats = new JPanel(
                new GridLayout(1, 4, 12, 0));

        stats.setAlignmentX(Component.LEFT_ALIGNMENT);

        stats.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 130));

        stats.add(statCard(
                "Registered Pets",
                pets.size(), "paw"));

        stats.add(statCard(
                "Veterinarians",
                vets.size(), "vet"));

        stats.add(statCard(
                "Today's Visits",
                todayCount(), "calendar"));

        stats.add(statCard(
                "Completed Visits",
                countStatus(AppointmentStatus.COMPLETED),
                "check"));

        body.add(stats);
        body.add(Box.createVerticalStrut(20));

        // Overview and upcoming appointments
        JPanel overview = new JPanel(
                new GridLayout(1, 2, 15, 0));

        overview.setAlignmentX(Component.LEFT_ALIGNMENT);

        overview.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 230));

        overview.add(createChart());
        overview.add(createUpcoming());

        body.add(overview);
        body.add(Box.createVerticalStrut(20));

        // Daily care tip
        body.add(createTip());
        body.add(Box.createVerticalStrut(20));

        // Quick actions
        JLabel quickTitle = new JLabel("Quick Actions");

        quickTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 18));

        body.add(quickTitle);
        body.add(Box.createVerticalStrut(10));

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 0));

        actions.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton petButton = Theme.button("Manage Pets");

        petButton.setIcon(
                IconUtil.create("paw", Color.WHITE, 18));

        petButton.addActionListener(e -> openPets.run());

        JButton vetButton = Theme.button("Manage Vets");

        vetButton.setIcon(
                IconUtil.create("vet", Color.WHITE, 18));

        vetButton.addActionListener(e -> openVets.run());

        JButton appointmentButton =
                Theme.button("Appointments");

        appointmentButton.setIcon(
                IconUtil.create("calendar", Color.WHITE, 18));

        appointmentButton.addActionListener(
                e -> openAppointments.run());

        actions.add(petButton);
        actions.add(vetButton);
        actions.add(appointmentButton);

        body.add(actions);
        body.add(Box.createVerticalGlue());

        JScrollPane scroll = new JScrollPane(body);

        scroll.setBorder(null);

        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);
    }

    // Greeting based on local time
    private String getGreeting() {

        int hour = LocalTime.now().getHour();

        if (hour < 12) return "Good morning";

        if (hour < 18) return "Good afternoon";

        return "Good evening";
    }

    // Convert Date to LocalDate
    private LocalDate localDate(Date date) {

        return date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }

    // Count today's non-cancelled visits
    private int todayCount() {

        int count = 0;

        for (Appointment appointment : appointments) {

            if (localDate(appointment.getDate())
                    .equals(LocalDate.now())
                    && appointment.getStatus()
                    != AppointmentStatus.CANCELLED) {

                count++;
            }
        }

        return count;
    }

    // Count appointments by status
    private int countStatus(AppointmentStatus status) {

        int count = 0;

        for (Appointment appointment : appointments) {

            if (appointment.getStatus() == status) {
                count++;
            }
        }

        return count;
    }

    // Welcome banner
    private JPanel createBanner() {

        JPanel banner = new JPanel(
                new BorderLayout(15, 0));

        banner.setBackground(Theme.SOFT_SAGE);

        banner.setBorder(
                new EmptyBorder(20, 22, 20, 22));

        banner.setAlignmentX(Component.LEFT_ALIGNMENT);

        banner.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 110));

        JPanel words = new JPanel();

        words.setOpaque(false);

        words.setLayout(
                new BoxLayout(words, BoxLayout.Y_AXIS));

        JLabel title =
                new JLabel("Happy paws, healthy lives.");

        title.setFont(
                new Font("Georgia", Font.BOLD, 24));

        title.setForeground(Theme.FOREST);

        JLabel subtitle =
                new JLabel("Your clinic, organized with love.");

        subtitle.setForeground(Theme.FOREST);

        words.add(title);
        words.add(Box.createVerticalStrut(8));
        words.add(subtitle);

        JLabel paw = new JLabel(
                IconUtil.create("paw", Theme.SAGE, 65));

        banner.add(words, BorderLayout.CENTER);
        banner.add(paw, BorderLayout.EAST);

        return banner;
    }

    // Statistics card
    private JPanel statCard(
            String title, int value, String icon) {

        JPanel card = new JPanel();

        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBackground(Theme.WHITE);

        card.setBorder(
                new EmptyBorder(15, 15, 15, 15));

        JLabel symbol = new JLabel(
                IconUtil.create(icon, Theme.SAGE, 25));

        JLabel number =
                new JLabel(String.valueOf(value));

        number.setFont(
                new Font("Georgia", Font.BOLD, 30));

        number.setForeground(Theme.FOREST);

        JLabel label = new JLabel(title);

        label.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        label.setForeground(Theme.MUTED);

        card.add(symbol);
        card.add(Box.createVerticalStrut(8));
        card.add(number);
        card.add(Box.createVerticalStrut(5));
        card.add(label);

        return card;
    }

    // Reusable white card
    private JPanel whiteCard(String heading) {

        JPanel card = new JPanel();

        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBackground(Theme.WHITE);

        card.setBorder(
                new EmptyBorder(18, 18, 18, 18));

        JLabel title = new JLabel(heading);

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 17));

        title.setForeground(Theme.FOREST);

        card.add(title);
        card.add(Box.createVerticalStrut(15));

        return card;
    }

    // Appointment overview chart
    private JPanel createChart() {

        JPanel chart = whiteCard("Appointment Overview");

        chart.add(chartRow(
                "Scheduled",
                countStatus(AppointmentStatus.SCHEDULED),
                GOLD));

        chart.add(Box.createVerticalStrut(10));

        chart.add(chartRow(
                "Completed",
                countStatus(AppointmentStatus.COMPLETED),
                Theme.SAGE));

        chart.add(Box.createVerticalStrut(10));

        chart.add(chartRow(
                "Cancelled",
                countStatus(AppointmentStatus.CANCELLED),
                RED));

        return chart;
    }

    private JPanel chartRow(
            String label, int value, Color color) {

        JPanel row = new JPanel(
                new BorderLayout(10, 0));

        row.setOpaque(false);

        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel name = new JLabel(label);

        name.setPreferredSize(new Dimension(75, 20));

        JProgressBar bar = new JProgressBar(
                0, Math.max(1, appointments.size()));

        bar.setValue(value);
        bar.setForeground(color);
        bar.setBackground(Theme.SOFT_SAGE);

        bar.setPreferredSize(new Dimension(100, 10));

        JLabel count = new JLabel(String.valueOf(value));

        row.add(name, BorderLayout.WEST);
        row.add(bar, BorderLayout.CENTER);
        row.add(count, BorderLayout.EAST);

        row.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 25));

        return row;
    }

    // Upcoming appointments
    private JPanel createUpcoming() {

        JPanel card = whiteCard("Upcoming Appointments");

        ArrayList<Appointment> upcoming =
                new ArrayList<>();

        for (Appointment appointment : appointments) {

            if (appointment.getStatus()
                    == AppointmentStatus.SCHEDULED

                    && !localDate(appointment.getDate())
                    .isBefore(LocalDate.now())) {

                upcoming.add(appointment);
            }
        }

        upcoming.sort(
                (a, b) -> a.getDate().compareTo(b.getDate()));

        if (upcoming.isEmpty()) {

            JLabel empty =
                    new JLabel("No upcoming appointments.");

            empty.setForeground(Theme.MUTED);

            card.add(empty);

        } else {

            for (int i = 0;
                 i < Math.min(3, upcoming.size()); i++) {

                Appointment appointment = upcoming.get(i);

                JLabel name = new JLabel(
                        getPetName(appointment.getPetId())
                                + " - "
                                + appointment.getReason());

                name.setFont(
                        new Font("Segoe UI", Font.BOLD, 13));

                JLabel details = new JLabel(
                        localDate(appointment.getDate())
                                .format(DateTimeFormatter
                                        .ofPattern("dd MMM yyyy"))
                                + " | "
                                + getVetName(
                                appointment.getVetId()));

                details.setForeground(Theme.MUTED);

                card.add(name);
                card.add(details);
                card.add(Box.createVerticalStrut(12));
            }
        }

        return card;
    }

    private String getPetName(int id) {

        for (Pet pet : pets) {

            if (pet.getPetId() == id) {
                return pet.getName();
            }
        }

        return "Unknown Pet";
    }

    private String getVetName(int id) {

        for (Veterinarian vet : vets) {

            if (vet.getVetId() == id) {
                return vet.getName();
            }
        }

        return "Unknown Vet";
    }

    // Random care tip
    private JPanel createTip() {

        JPanel card = new JPanel(
                new BorderLayout(15, 0));

        card.setBackground(new Color(245, 238, 226));

        card.setBorder(
                new EmptyBorder(18, 20, 18, 20));

        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 110));

        JLabel icon = new JLabel(
                IconUtil.create("tip", GOLD, 35));

        JPanel words = new JPanel();

        words.setOpaque(false);

        words.setLayout(
                new BoxLayout(words, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("DAILY PAW TIP");

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 12));

        heading.setForeground(new Color(141, 116, 80));

        JTextArea tip = new JTextArea(CareTips.randomTip());

        tip.setLineWrap(true);
        tip.setWrapStyleWord(true);
        tip.setEditable(false);
        tip.setFocusable(false);
        tip.setOpaque(false);
        tip.setForeground(Theme.TEXT);
        tip.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        words.add(heading);
        words.add(Box.createVerticalStrut(5));
        words.add(tip);

        card.add(icon, BorderLayout.WEST);
        card.add(words, BorderLayout.CENTER);

        return card;
    }
}
