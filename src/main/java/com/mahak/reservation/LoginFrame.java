
package com.mahak.reservation;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.Arrays;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("RailConnect | Your Journey Begins");
        setSize(1000, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // FULL BACKGROUND IMAGE
        BackgroundPanel mainPanel = new BackgroundPanel();
        mainPanel.setLayout(new GridLayout(1, 2));

        // LEFT BRANDING SECTION
        JPanel brandPanel = new JPanel();
        brandPanel.setOpaque(false);
        brandPanel.setLayout(new BoxLayout(
                brandPanel, BoxLayout.Y_AXIS
        ));
        brandPanel.setBorder(
                new EmptyBorder(65, 45, 45, 30)
        );

        JLabel brandName = new JLabel("RAILCONNECT");
        brandName.setFont(new Font("Serif", Font.BOLD, 34));
        brandName.setForeground(Theme.CARD);

        JLabel smallLine = new JLabel(
                "✦  TRAVEL WITH PURPOSE"
        );
        smallLine.setFont(new Font("Arial", Font.BOLD, 11));
        smallLine.setForeground(Theme.SAND);

        JLabel heroTitle = new JLabel(
                "<html>EVERY JOURNEY<br>HAS A STORY.</html>"
        );
        heroTitle.setFont(new Font("Serif", Font.BOLD, 35));
        heroTitle.setForeground(Theme.CARD);

        JLabel description = new JLabel(
                "<html>Discover new destinations.<br>" +
                "Find your route.<br>" +
                "Make every journey memorable.</html>"
        );
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(Theme.CARD);

        JLabel footer = new JLabel(
                "ALL ABOARD FOR NEW ADVENTURES"
        );
        footer.setFont(new Font("Arial", Font.BOLD, 11));
        footer.setForeground(Theme.SAND);

        brandPanel.add(brandName);
        brandPanel.add(Box.createVerticalStrut(12));
        brandPanel.add(smallLine);
        brandPanel.add(Box.createVerticalStrut(55));
        brandPanel.add(heroTitle);
        brandPanel.add(Box.createVerticalStrut(20));
        brandPanel.add(description);
        brandPanel.add(Box.createVerticalGlue());
        brandPanel.add(footer);

        // RIGHT LOGIN SECTION WITH TRANSLUCENT PANEL
        JPanel formPanel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(new Color(247, 241, 232, 238));

                g2.fillRoundRect(
                        12, 25,
                        getWidth() - 24,
                        getHeight() - 50,
                        28, 28
                );

                g2.setColor(new Color(96, 70, 56, 120));

                g2.drawRoundRect(
                        12, 25,
                        getWidth() - 24,
                        getHeight() - 50,
                        28, 28
                );

                g2.dispose();
            }
        };

        formPanel.setOpaque(false);
        formPanel.setLayout(new BoxLayout(
                formPanel, BoxLayout.Y_AXIS
        ));
        formPanel.setBorder(
                new EmptyBorder(95, 45, 65, 55)
        );

        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setFont(new Font("Serif", Font.BOLD, 34));
        welcome.setForeground(Theme.ESPRESSO);
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Sign in to continue your journey."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Theme.WALNUT);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel usernameLabel = new JLabel("USERNAME");
        styleLabel(usernameLabel);

        usernameField = new JTextField();
        styleField(usernameField);

        JLabel passwordLabel = new JLabel("PASSWORD");
        styleLabel(passwordLabel);

        passwordField = new JPasswordField();
        styleField(passwordField);

        JButton loginButton = new JButton("SIGN IN   →");
        styleButton(loginButton, Theme.TERRACOTTA, Theme.CARD);

        JButton registerButton = new JButton(
                "CREATE A NEW ACCOUNT"
        );
        styleButton(
                registerButton,
                Theme.WALNUT,
                Theme.CARD
        );

        JLabel orLabel = new JLabel(
                "────────────  OR  ────────────"
        );
        orLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        orLabel.setForeground(Theme.SAND);
        orLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        formPanel.add(welcome);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(subtitle);
        formPanel.add(Box.createVerticalStrut(38));

        formPanel.add(usernameLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(usernameField);
        formPanel.add(Box.createVerticalStrut(22));

        formPanel.add(passwordLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(passwordField);
        formPanel.add(Box.createVerticalStrut(28));

        formPanel.add(loginButton);
        formPanel.add(Box.createVerticalStrut(18));
        formPanel.add(orLabel);
        formPanel.add(Box.createVerticalStrut(18));
        formPanel.add(registerButton);

        // BUTTON ACTIONS
        loginButton.addActionListener(e -> login());
        registerButton.addActionListener(e -> register());

        passwordField.addActionListener(e -> login());

        mainPanel.add(brandPanel);
        mainPanel.add(formPanel);

        add(mainPanel);
    }

    // BACKGROUND IMAGE PANEL
    private class BackgroundPanel extends JPanel {

        private BufferedImage backgroundImage;

        public BackgroundPanel() {

            try {

                var imageURL = getClass().getResource(
                        "/images/railconnect-login.png"
                );

                if (imageURL == null) {
                    throw new IllegalStateException(
                            "Image not found in resources/images/"
                    );
                }

                backgroundImage = ImageIO.read(imageURL);

            } catch (Exception e) {

                System.out.println(
                        "Background image could not be loaded."
                );

                e.printStackTrace();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            int width = getWidth();
            int height = getHeight();

            g2.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BILINEAR
            );

            if (backgroundImage != null) {

                double scale = Math.max(
                        (double) width / backgroundImage.getWidth(),
                        (double) height / backgroundImage.getHeight()
                );

                int imageWidth =
                        (int) (backgroundImage.getWidth() * scale);

                int imageHeight =
                        (int) (backgroundImage.getHeight() * scale);

                int x = (width - imageWidth) / 2;
                int y = (height - imageHeight) / 2;

                g2.drawImage(
                        backgroundImage,
                        x, y, imageWidth, imageHeight,
                        this
                );

            } else {

                g2.setColor(Theme.ESPRESSO);
                g2.fillRect(0, 0, width, height);
            }

            // ESPRESSO GRADIENT OVERLAY
            g2.setPaint(new GradientPaint(
                    0, 0,
                    new Color(35, 22, 18, 110),
                    width, 0,
                    new Color(35, 22, 18, 220)
            ));

            g2.fillRect(0, 0, width, height);

            g2.dispose();
        }
    }

    // LABEL STYLING
    private void styleLabel(JLabel label) {

        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(Theme.WALNUT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // TEXT FIELD STYLING
    private void styleField(JTextField field) {

    field.setFont(new Font("Arial", Font.PLAIN, 15));

    field.setForeground(Theme.ESPRESSO);
    field.setBackground(new Color(255, 253, 249));

    field.setCaretColor(Theme.ESPRESSO);

    field.setOpaque(true);

    field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1),
            new EmptyBorder(11, 12, 11, 12)
    ));

    field.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 45)
    );

    field.setAlignmentX(Component.LEFT_ALIGNMENT);
}

    // BUTTON STYLING
    private void styleButton(
            JButton button,
            Color background,
            Color foreground) {

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(14, 15, 14, 15));

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 48
        ));

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // LOGIN FUNCTION
    private void login() {

        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();

        if (username.isEmpty() || password.length == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password!"
            );

            Arrays.fill(password, '\0');
            return;
        }

        boolean success = UserService.loginUser(
                username, password
        );

        Arrays.fill(password, '\0');

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Welcome to RailConnect, " + username + "!"
            );

            new DashboardFrame(username).setVisible(true);
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password!"
            );
        }
    }

    // REGISTRATION FUNCTION
    private void register() {

        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();

        if (username.isEmpty() || password.length == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password!"
            );

            Arrays.fill(password, '\0');
            return;
        }

        if (password.length < 6) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password must contain at least 6 characters!"
            );

            Arrays.fill(password, '\0');
            return;
        }

        boolean success = UserService.registerUser(
                username, password
        );

        Arrays.fill(password, '\0');

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Account created successfully! Please login."
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration failed! Username may already exist."
            );
        }
    }
}
