package com.mahak.reservation;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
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

public class TrainSearchFrame extends JFrame {

    private JTextField trainNumberField;
    private JPanel resultCard;
    private JLabel statusLabel;
    private JLabel trainNameLabel;
    private JLabel trainNumberLabel;
    private JLabel sourceLabel;
    private JLabel destinationLabel;

    public TrainSearchFrame() {

        setTitle("RailConnect | Find Your Journey");
        setSize(850, 570);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Theme.BACKGROUND);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.ESPRESSO);
        header.setBorder(new EmptyBorder(22, 35, 22, 35));

        JLabel logo = new JLabel("RAILCONNECT");
        logo.setFont(new Font("Serif", Font.BOLD, 23));
        logo.setForeground(Theme.CARD);

        JLabel tagline = new JLabel("DISCOVER YOUR NEXT DESTINATION");
        tagline.setFont(new Font("Arial", Font.BOLD, 10));
        tagline.setForeground(Theme.SAND);

        header.add(logo, BorderLayout.WEST);
        header.add(tagline, BorderLayout.EAST);

        // CONTENT
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(new EmptyBorder(40, 65, 35, 65));

        JLabel eyebrow = new JLabel("EXPLORE THE RAILWAYS");
        eyebrow.setFont(new Font("Arial", Font.BOLD, 11));
        eyebrow.setForeground(Theme.TERRACOTTA);
        eyebrow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel heading = new JLabel("Find your journey.");
        heading.setFont(new Font("Serif", Font.BOLD, 35));
        heading.setForeground(Theme.ESPRESSO);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "Enter your train number to discover its route and details."
        );
        description.setFont(new Font("Arial", Font.PLAIN, 13));
        description.setForeground(Theme.MUTED);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(eyebrow);
        content.add(Box.createVerticalStrut(10));
        content.add(heading);
        content.add(Box.createVerticalStrut(8));
        content.add(description);
        content.add(Box.createVerticalStrut(28));

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(new BorderLayout(12, 10));
        searchPanel.setBackground(Theme.CARD);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1),
                new EmptyBorder(20, 22, 20, 22)
        ));
        searchPanel.setMaximumSize(new Dimension(720, 110));
        searchPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel fieldPanel = new JPanel();
        fieldPanel.setOpaque(false);
        fieldPanel.setLayout(new BoxLayout(
                fieldPanel, BoxLayout.Y_AXIS
        ));

        JLabel fieldLabel = new JLabel("TRAIN NUMBER");
        fieldLabel.setFont(new Font("Arial", Font.BOLD, 10));
        fieldLabel.setForeground(Theme.WALNUT);

        trainNumberField = new JTextField();
        trainNumberField.setFont(new Font("Arial", Font.PLAIN, 15));
        trainNumberField.setForeground(Theme.ESPRESSO);
        trainNumberField.setBackground(Theme.BACKGROUND);
        trainNumberField.setCaretColor(Theme.TERRACOTTA);
        trainNumberField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER),
                new EmptyBorder(10, 12, 10, 12)
        ));
        trainNumberField.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 42
        ));

        fieldPanel.add(fieldLabel);
        fieldPanel.add(Box.createVerticalStrut(8));
        fieldPanel.add(trainNumberField);

        JButton searchButton = new JButton("SEARCH  →");
        searchButton.setFont(new Font("Arial", Font.BOLD, 12));
        searchButton.setForeground(Theme.CARD);
        searchButton.setBackground(Theme.TERRACOTTA);
        searchButton.setFocusPainted(false);
        searchButton.setBorder(new EmptyBorder(12, 24, 12, 24));
        searchButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        searchPanel.add(fieldPanel, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        content.add(searchPanel);
        content.add(Box.createVerticalStrut(25));

        // RESULT HEADING
        JLabel resultHeading = new JLabel("JOURNEY DETAILS");
        resultHeading.setFont(new Font("Arial", Font.BOLD, 11));
        resultHeading.setForeground(Theme.WALNUT);
        resultHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(resultHeading);
        content.add(Box.createVerticalStrut(12));

        // RESULT CARD
        resultCard = new JPanel();
        resultCard.setLayout(new BoxLayout(
                resultCard, BoxLayout.Y_AXIS
        ));
        resultCard.setBackground(Theme.CARD);
        resultCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1),
                new EmptyBorder(20, 22, 20, 22)
        ));
        resultCard.setMaximumSize(new Dimension(720, 190));
        resultCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        statusLabel = new JLabel(
                "Your train details will appear here."
        );
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        statusLabel.setForeground(Theme.MUTED);

        trainNameLabel = createDetailLabel(22, true);
        trainNumberLabel = createDetailLabel(13, false);
        sourceLabel = createDetailLabel(14, false);
        destinationLabel = createDetailLabel(14, false);

        resultCard.add(statusLabel);
        resultCard.add(Box.createVerticalStrut(10));
        resultCard.add(trainNameLabel);
        resultCard.add(Box.createVerticalStrut(7));
        resultCard.add(trainNumberLabel);
        resultCard.add(Box.createVerticalStrut(12));
        resultCard.add(sourceLabel);
        resultCard.add(Box.createVerticalStrut(6));
        resultCard.add(destinationLabel);

        content.add(resultCard);
        content.add(Box.createVerticalGlue());

        // FOOTER
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Theme.BACKGROUND);
        footer.setBorder(new EmptyBorder(12, 65, 20, 65));

        JLabel footerText = new JLabel(
                "RAILCONNECT  •  TRAVEL WITH PURPOSE"
        );
        footerText.setFont(new Font("Arial", Font.PLAIN, 10));
        footerText.setForeground(Theme.MUTED);

        JButton closeButton = new JButton("CLOSE");
        closeButton.setFont(new Font("Arial", Font.BOLD, 10));
        closeButton.setForeground(Theme.ESPRESSO);
        closeButton.setBackground(Theme.SAND);
        closeButton.setFocusPainted(false);
        closeButton.setBorder(new EmptyBorder(9, 20, 9, 20));
        closeButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        footer.add(footerText, BorderLayout.WEST);
        footer.add(closeButton, BorderLayout.EAST);

        // ACTIONS
        searchButton.addActionListener(e -> searchTrain());

        trainNumberField.addActionListener(e -> searchTrain());

        closeButton.addActionListener(e -> dispose());

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);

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

    private void showInitialState() {

        trainNameLabel.setText("");
        trainNumberLabel.setText("");
        sourceLabel.setText("");
        destinationLabel.setText("");

        statusLabel.setText(
                "Your train details will appear here."
        );
    }

    private void searchTrain() {

        String number = trainNumberField.getText().trim();

        if (number.isEmpty()) {
            showMessage("Please enter a train number.");
            return;
        }

        try {
            int trainNumber = Integer.parseInt(number);

            if (trainNumber <= 0) {
                showMessage("Enter a valid positive train number.");
                return;
            }

            String sql =
                    "SELECT * FROM trains WHERE train_number = ?";

            try (Connection connection = DBConnection.getConnection();
                 PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, trainNumber);

                try (ResultSet result = statement.executeQuery()) {

                    if (result.next()) {

                        statusLabel.setText("✦  TRAIN FOUND");

                        trainNameLabel.setText(
                                result.getString("train_name")
                        );

                        trainNumberLabel.setText(
                                "TRAIN NO.  " +
                                result.getInt("train_number")
                        );

                        sourceLabel.setText(
                                "FROM     " +
                                result.getString("source")
                        );

                        destinationLabel.setText(
                                "TO          " +
                                result.getString("destination")
                        );

                    } else {

                        showInitialState();
                        statusLabel.setText(
                                "No train found for number " + number + "."
                        );
                    }
                }

            }

        } catch (NumberFormatException e) {

            showMessage("Train number must contain digits only.");

        } catch (Exception e) {

            showInitialState();
            statusLabel.setText("Unable to search trains right now.");
            e.printStackTrace();
        }
    }

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "RailConnect",
                JOptionPane.WARNING_MESSAGE
        );
    }
}