
package com.mahak.reservation;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class ReservationViewFrame extends JFrame {

    private JTextField pnrField;

    private JLabel statusLabel;
    private JLabel pnrLabel;
    private JLabel passengerLabel;
    private JLabel trainLabel;
    private JLabel trainNumberLabel;
    private JLabel sourceLabel;
    private JLabel destinationLabel;
    private JLabel classLabel;
    private JLabel dateLabel;

    public ReservationViewFrame() {

        setTitle("RailConnect | Your Reservation");
        setSize(900, 700);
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

        JLabel tagline = new JLabel("YOUR JOURNEY, YOUR STORY");
        tagline.setFont(new Font("Arial", Font.BOLD, 10));
        tagline.setForeground(Theme.SAND);

        header.add(logo, BorderLayout.WEST);
        header.add(tagline, BorderLayout.EAST);

        // CONTENT
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(new EmptyBorder(32, 75, 25, 75));

        JLabel eyebrow = new JLabel("TRAVEL DOCUMENTS");
        eyebrow.setFont(new Font("Arial", Font.BOLD, 11));
        eyebrow.setForeground(Theme.TERRACOTTA);
        eyebrow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel heading = new JLabel("Your journey, in detail.");
        heading.setFont(new Font("Serif", Font.BOLD, 36));
        heading.setForeground(Theme.ESPRESSO);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Your reservation details, all in one place."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Theme.MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(eyebrow);
        content.add(Box.createVerticalStrut(8));
        content.add(heading);
        content.add(Box.createVerticalStrut(8));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(25));

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(new BorderLayout(15, 10));
        searchPanel.setBackground(Theme.CARD);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1),
                new EmptyBorder(18, 22, 18, 22)
        ));
        searchPanel.setMaximumSize(new Dimension(750, 105));
        searchPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel fieldPanel = new JPanel();
        fieldPanel.setOpaque(false);
        fieldPanel.setLayout(new BoxLayout(
                fieldPanel, BoxLayout.Y_AXIS
        ));

        JLabel fieldHeading = new JLabel("BOOKING REFERENCE / PNR");
        fieldHeading.setFont(new Font("Arial", Font.BOLD, 10));
        fieldHeading.setForeground(Theme.WALNUT);

        pnrField = new JTextField();
        pnrField.setFont(new Font("Arial", Font.PLAIN, 14));
        pnrField.setForeground(Theme.ESPRESSO);
        pnrField.setBackground(Theme.BACKGROUND);
        pnrField.setCaretColor(Theme.TERRACOTTA);
        pnrField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER),
                new EmptyBorder(10, 12, 10, 12)
        ));
        pnrField.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 42
        ));

        fieldPanel.add(fieldHeading);
        fieldPanel.add(Box.createVerticalStrut(8));
        fieldPanel.add(pnrField);

        JButton searchButton = new JButton("FIND TICKET  →");
        styleButton(searchButton, Theme.TERRACOTTA, Theme.CARD);
        searchButton.setPreferredSize(new Dimension(155, 45));

        searchPanel.add(fieldPanel, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        content.add(searchPanel);
        content.add(Box.createVerticalStrut(22));

        // TICKET CARD
        JPanel ticket = new JPanel();
        ticket.setLayout(new BoxLayout(ticket, BoxLayout.Y_AXIS));
        ticket.setBackground(Theme.CARD);
        ticket.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1),
                new EmptyBorder(23, 28, 23, 28)
        ));
        ticket.setMaximumSize(new Dimension(750, 300));
        ticket.setAlignmentX(Component.LEFT_ALIGNMENT);

        // TICKET HEADER
        JPanel ticketHeader = new JPanel(new BorderLayout());
        ticketHeader.setOpaque(false);

        JLabel ticketTitle = new JLabel("RAILCONNECT  /  E-TICKET");
        ticketTitle.setFont(new Font("Arial", Font.BOLD, 11));
        ticketTitle.setForeground(Theme.WALNUT);

        statusLabel = new JLabel("AWAITING SEARCH");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 10));
        statusLabel.setForeground(Theme.MUTED);

        ticketHeader.add(ticketTitle, BorderLayout.WEST);
        ticketHeader.add(statusLabel, BorderLayout.EAST);

        ticket.add(ticketHeader);
        ticket.add(Box.createVerticalStrut(15));

        // SEPARATOR
        JPanel separator = new JPanel();
        separator.setBackground(Theme.BORDER);
        separator.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 1
        ));
        separator.setPreferredSize(new Dimension(1, 1));

        ticket.add(separator);
        ticket.add(Box.createVerticalStrut(16));

        // TICKET DETAILS
        pnrLabel = createDetailLabel(22, true);
        passengerLabel = createDetailLabel(12, false);
        trainLabel = createDetailLabel(20, true);
        trainNumberLabel = createDetailLabel(12, false);
        sourceLabel = createDetailLabel(15, true);
        destinationLabel = createDetailLabel(15, true);
        classLabel = createDetailLabel(12, false);
        dateLabel = createDetailLabel(12, false);

        ticket.add(pnrLabel);
        ticket.add(Box.createVerticalStrut(7));
        ticket.add(passengerLabel);
        ticket.add(Box.createVerticalStrut(15));
        ticket.add(trainLabel);
        ticket.add(Box.createVerticalStrut(5));
        ticket.add(trainNumberLabel);
        ticket.add(Box.createVerticalStrut(14));
        ticket.add(sourceLabel);
        ticket.add(Box.createVerticalStrut(7));
        ticket.add(destinationLabel);
        ticket.add(Box.createVerticalStrut(15));

        JPanel bottomDetails = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 25, 0)
        );
        bottomDetails.setOpaque(false);
        bottomDetails.add(classLabel);
        bottomDetails.add(dateLabel);

        ticket.add(bottomDetails);

        content.add(ticket);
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
        searchButton.addActionListener(e -> findReservation());
        pnrField.addActionListener(e -> findReservation());
        closeButton.addActionListener(e -> dispose());

        main.add(header, BorderLayout.NORTH);
        main.add(content, BorderLayout.CENTER);
        main.add(footer, BorderLayout.SOUTH);

        add(main);

        showInitialState();
    }

    private JLabel createDetailLabel(int size, boolean bold) {

        JLabel label = new JLabel("");
        label.setFont(new Font(
                bold ? "Serif" : "Arial",
                bold ? Font.BOLD : Font.PLAIN,
                size
        ));
        label.setForeground(Theme.ESPRESSO);

        return label;
    }

    private void styleButton(
            JButton button, Color background, Color foreground) {

        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(13, 22, 13, 22));
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
    }

    private void showInitialState() {

        statusLabel.setText("AWAITING SEARCH");

        pnrLabel.setText("PNR: —");
        passengerLabel.setText("");
        trainLabel.setText("Your ticket details will appear here.");
        trainNumberLabel.setText("");
        sourceLabel.setText("");
        destinationLabel.setText("");
        classLabel.setText("");
        dateLabel.setText("");
    }

    private void findReservation() {

        String pnr = pnrField.getText().trim().toUpperCase();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please enter your PNR!"
            );
            return;
        }

        String sql =
                "SELECT * FROM reservations WHERE pnr = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, pnr);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    statusLabel.setText("✦  BOOKING FOUND");

                    pnrLabel.setText(
                            "PNR: " + result.getString("pnr")
                    );

                    passengerLabel.setText(
                            "PASSENGER  •  " +
                            result.getString("passenger_name")
                    );

                    trainLabel.setText(
                            result.getString("train_name")
                    );

                    trainNumberLabel.setText(
                            "TRAIN NO.  " +
                            result.getInt("train_number")
                    );

                    sourceLabel.setText(
                            "FROM  •  " + result.getString("source")
                    );

                    destinationLabel.setText(
                            "TO  •  " + result.getString("destination")
                    );

                    classLabel.setText(
                            "CLASS  •  " + result.getString("class_type")
                    );

                    dateLabel.setText(
                            "JOURNEY DATE  •  " +
                            result.getString("journey_date")
                    );

                } else {

                    showInitialState();

                    statusLabel.setText("NOT FOUND");
                    trainLabel.setText(
                            "No reservation found for this PNR."
                    );
                }
            }

        } catch (Exception e) {

            showInitialState();
            statusLabel.setText("SEARCH ERROR");
            trainLabel.setText(
                    "Unable to retrieve reservation."
            );
            e.printStackTrace();
        }
    }
}
