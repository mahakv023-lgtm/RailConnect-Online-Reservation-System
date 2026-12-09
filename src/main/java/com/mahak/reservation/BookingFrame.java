
package com.mahak.reservation;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class BookingFrame extends JFrame {

    private JTextField passengerField;
    private JTextField trainNumberField;
    private JComboBox<String> classBox;
    private JTextField dateField;

    public BookingFrame() {

        setTitle("RailConnect | Reserve Your Journey");
        setSize(900, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Theme.BACKGROUND);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.ESPRESSO);
        header.setBorder(new EmptyBorder(22, 45, 22, 45));

        JLabel logo = new JLabel("RAILCONNECT");
        logo.setFont(new Font("Serif", Font.BOLD, 25));
        logo.setForeground(Theme.CARD);

        JLabel tagline = new JLabel("A JOURNEY WORTH REMEMBERING");
        tagline.setFont(new Font("Arial", Font.BOLD, 10));
        tagline.setForeground(Theme.SAND);

        header.add(logo, BorderLayout.WEST);
        header.add(tagline, BorderLayout.EAST);

        // CONTENT
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(new EmptyBorder(35, 75, 25, 75));

        JLabel eyebrow = new JLabel("YOUR NEXT CHAPTER");
        eyebrow.setFont(new Font("Arial", Font.BOLD, 11));
        eyebrow.setForeground(Theme.TERRACOTTA);
        eyebrow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel heading = new JLabel("Reserve your journey.");
        heading.setFont(new Font("Serif", Font.BOLD, 37));
        heading.setForeground(Theme.ESPRESSO);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Every memorable journey begins with a reservation."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Theme.MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(eyebrow);
        content.add(Box.createVerticalStrut(9));
        content.add(heading);
        content.add(Box.createVerticalStrut(9));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(30));

        // FORM CARD
        JPanel formCard = new JPanel(new GridBagLayout());
        formCard.setBackground(Theme.CARD);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1),
                new EmptyBorder(30, 35, 30, 35)
        ));
        formCard.setMaximumSize(new Dimension(750, 290));
        formCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(14, 14, 14, 14);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        passengerField = createTextField();
        trainNumberField = createTextField();
        dateField = createTextField();

        dateField.setText(LocalDate.now().plusDays(1).toString());

        classBox = new JComboBox<>(new String[]{
                "Sleeper",
                "AC 3 Tier",
                "AC 2 Tier",
                "AC First Class"
        });

        classBox.setFont(new Font("Arial", Font.PLAIN, 14));
        classBox.setForeground(Theme.ESPRESSO);
        classBox.setBackground(Theme.BACKGROUND);
        classBox.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER),
                new EmptyBorder(8, 10, 8, 10)
        ));

        addFormField(formCard, gbc,
                "PASSENGER NAME", passengerField, 0, 0);

        addFormField(formCard, gbc,
                "TRAIN NUMBER", trainNumberField, 1, 0);

        addFormField(formCard, gbc,
                "TRAVEL CLASS", classBox, 0, 1);

        addFormField(formCard, gbc,
                "JOURNEY DATE (YYYY-MM-DD)", dateField, 1, 1);

        content.add(formCard);
        content.add(Box.createVerticalStrut(25));

        // BOOK BUTTON
        JButton bookButton = new JButton("CONFIRM RESERVATION   →");
        styleButton(bookButton, Theme.TERRACOTTA, Theme.CARD);
        bookButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        bookButton.setPreferredSize(new Dimension(250, 48));
        bookButton.setMaximumSize(new Dimension(270, 48));

        content.add(bookButton);
        content.add(Box.createVerticalGlue());

        // FOOTER
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Theme.BACKGROUND);
        footer.setBorder(new EmptyBorder(12, 75, 22, 75));

        JLabel footerText = new JLabel(
                "RAILCONNECT   •   TRAVEL WITH PURPOSE"
        );
        footerText.setFont(new Font("Arial", Font.PLAIN, 10));
        footerText.setForeground(Theme.MUTED);

        JButton closeButton = new JButton("CLOSE");
        styleButton(closeButton, Theme.SAND, Theme.ESPRESSO);

        footer.add(footerText, BorderLayout.WEST);
        footer.add(closeButton, BorderLayout.EAST);

        // ACTIONS
        bookButton.addActionListener(e -> bookTicket());
        closeButton.addActionListener(e -> dispose());

        main.add(header, BorderLayout.NORTH);
        main.add(content, BorderLayout.CENTER);
        main.add(footer, BorderLayout.SOUTH);

        add(main);
    }

    private JTextField createTextField() {

        JTextField field = new JTextField(18);

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setForeground(Theme.ESPRESSO);
        field.setBackground(Theme.BACKGROUND);
        field.setCaretColor(Theme.TERRACOTTA);
        field.setPreferredSize(new Dimension(250, 43));

        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1),
                new EmptyBorder(10, 12, 10, 12)
        ));

        return field;
    }

    private void styleButton(
            JButton button, Color background, Color foreground) {

        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(14, 23, 14, 23));
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
    }

    private void addFormField(
            JPanel panel,
            GridBagConstraints gbc,
            String label,
            JComponent field,
            int column,
            int row) {

        JPanel fieldPanel = new JPanel();
        fieldPanel.setOpaque(false);
        fieldPanel.setLayout(new BoxLayout(
                fieldPanel, BoxLayout.Y_AXIS
        ));

        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("Arial", Font.BOLD, 10));
        fieldLabel.setForeground(Theme.WALNUT);

        fieldPanel.add(fieldLabel);
        fieldPanel.add(Box.createVerticalStrut(11));
        fieldPanel.add(field);

        gbc.gridx = column;
        gbc.gridy = row;
        gbc.weightx = 1;

        panel.add(fieldPanel, gbc);
    }

    private void bookTicket() {

        String passengerName = passengerField.getText().trim();
        String trainNumber = trainNumberField.getText().trim();
        String classType = (String) classBox.getSelectedItem();
        String journeyDate = dateField.getText().trim();

        if (passengerName.isEmpty() || trainNumber.isEmpty()
                || journeyDate.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please fill all fields!"
            );
            return;
        }

        try {

            int number = Integer.parseInt(trainNumber);

            if (number <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Enter a valid train number!"
                );
                return;
            }

            LocalDate date = LocalDate.parse(journeyDate);

            if (!date.isAfter(LocalDate.now())) {
                JOptionPane.showMessageDialog(
                        this,
                        "Journey date must be in the future!"
                );
                return;
            }

            String pnr = ReservationService.bookTicket(
                    passengerName,
                    number,
                    classType,
                    journeyDate
            );

            if (pnr != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "TICKET BOOKED SUCCESSFULLY!\n\n" +
                        "Passenger: " + passengerName +
                        "\nPNR Number: " + pnr,
                        "Booking Confirmed",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Booking failed! Please check the train number."
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid train number!"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid date! Use YYYY-MM-DD format."
            );
        }
    }
}
