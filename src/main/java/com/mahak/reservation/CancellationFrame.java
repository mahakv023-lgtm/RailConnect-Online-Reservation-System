
package com.mahak.reservation;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;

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

public class CancellationFrame extends JFrame {

    private JTextField pnrField;

    public CancellationFrame() {

        setTitle("RailConnect | Cancel Reservation");
        setSize(900, 620);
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

        JLabel tagline = new JLabel("YOUR JOURNEY, YOUR CHOICE");
        tagline.setFont(new Font("Arial", Font.BOLD, 10));
        tagline.setForeground(Theme.SAND);

        header.add(logo, BorderLayout.WEST);
        header.add(tagline, BorderLayout.EAST);

        // CONTENT
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(new EmptyBorder(45, 75, 30, 75));

        JLabel eyebrow = new JLabel("RESERVATION MANAGEMENT");
        eyebrow.setFont(new Font("Arial", Font.BOLD, 11));
        eyebrow.setForeground(Theme.TERRACOTTA);
        eyebrow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel heading = new JLabel("Plans changed?");
        heading.setFont(new Font("Serif", Font.BOLD, 38));
        heading.setForeground(Theme.ESPRESSO);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Manage your reservation with just your booking reference."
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

        // CANCELLATION CARD
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Theme.CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1),
                new EmptyBorder(30, 35, 30, 35)
        ));
        card.setMaximumSize(new Dimension(750, 260));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel fieldLabel = new JLabel("YOUR BOOKING REFERENCE");
        fieldLabel.setFont(new Font("Arial", Font.BOLD, 11));
        fieldLabel.setForeground(Theme.WALNUT);

        pnrField = new JTextField();
        pnrField.setFont(new Font("Arial", Font.PLAIN, 15));
        pnrField.setForeground(Theme.ESPRESSO);
        pnrField.setBackground(Theme.BACKGROUND);
        pnrField.setCaretColor(Theme.TERRACOTTA);
        pnrField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1),
                new EmptyBorder(12, 14, 12, 14)
        ));
        pnrField.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 46
        ));

        JLabel hint = new JLabel(
                "Enter the PNR number you received after booking your ticket."
        );
        hint.setFont(new Font("Arial", Font.PLAIN, 11));
        hint.setForeground(Theme.MUTED);

        card.add(fieldLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(pnrField);
        card.add(Box.createVerticalStrut(12));
        card.add(hint);

        content.add(card);
        content.add(Box.createVerticalStrut(20));

        // WARNING PANEL
        JPanel warningPanel = new JPanel(new BorderLayout(12, 0));
        warningPanel.setBackground(new Color(248, 235, 222));
        warningPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(226, 194, 169), 1),
                new EmptyBorder(14, 18, 14, 18)
        ));
        warningPanel.setMaximumSize(new Dimension(750, 65));
        warningPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel warningTitle = new JLabel("PLEASE NOTE");
        warningTitle.setFont(new Font("Arial", Font.BOLD, 10));
        warningTitle.setForeground(Theme.TERRACOTTA);

        JLabel warningText = new JLabel(
                "Cancellation permanently removes this reservation."
        );
        warningText.setFont(new Font("Arial", Font.PLAIN, 11));
        warningText.setForeground(Theme.WALNUT);

        JPanel warningContent = new JPanel();
        warningContent.setOpaque(false);
        warningContent.setLayout(new BoxLayout(
                warningContent, BoxLayout.Y_AXIS
        ));
        warningContent.add(warningTitle);
        warningContent.add(Box.createVerticalStrut(4));
        warningContent.add(warningText);

        warningPanel.add(warningContent, BorderLayout.CENTER);

        content.add(warningPanel);
        content.add(Box.createVerticalStrut(22));

        // CANCEL BUTTON
        JButton cancelButton = new JButton("CANCEL RESERVATION   →");
        styleButton(cancelButton, Theme.TERRACOTTA, Theme.CARD);
        cancelButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        cancelButton.setMaximumSize(new Dimension(280, 48));

        content.add(cancelButton);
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
        cancelButton.addActionListener(e -> cancelTicket());
        closeButton.addActionListener(e -> dispose());

        main.add(header, BorderLayout.NORTH);
        main.add(content, BorderLayout.CENTER);
        main.add(footer, BorderLayout.SOUTH);

        add(main);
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

    private void cancelTicket() {

        String pnr = pnrField.getText().trim().toUpperCase();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please enter your PNR!"
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel this ticket?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM reservations WHERE pnr = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, pnr);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Your ticket has been cancelled successfully!",
                        "Cancellation Complete",
                        JOptionPane.INFORMATION_MESSAGE
                );
                dispose();

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid PNR! No reservation found."
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this, "Cancellation failed!"
            );
            e.printStackTrace();
        }
    }
}
