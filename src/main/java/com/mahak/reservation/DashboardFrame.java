
package com.mahak.reservation;

import java.awt.BorderLayout;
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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class DashboardFrame extends JFrame {

    private final String username;

    public DashboardFrame(String username) {
        this.username = username;

        setTitle("RailConnect | Dashboard");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(900, 650));

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Theme.BACKGROUND);

        // TOP NAVIGATION
        JPanel nav = new JPanel(new BorderLayout());
        nav.setBackground(Theme.ESPRESSO);
        nav.setBorder(new EmptyBorder(18, 35, 18, 35));

        JLabel logo = new JLabel("RAILCONNECT");
        logo.setFont(new Font("Serif", Font.BOLD, 25));
        logo.setForeground(Theme.CARD);

        JLabel user = new JLabel(
                "WELCOME, " + username.toUpperCase()
        );
        user.setFont(new Font("Arial", Font.BOLD, 11));
        user.setForeground(Theme.SAND);

        nav.add(logo, BorderLayout.WEST);
        nav.add(user, BorderLayout.EAST);

        // MAIN CONTENT
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(new EmptyBorder(25, 35, 15, 35));

        // SCENIC HERO BANNER
        HeroPanel hero = new HeroPanel();
        hero.setLayout(new BorderLayout());
        hero.setPreferredSize(new Dimension(900, 215));
        hero.setMaximumSize(new Dimension(1200, 215));
        hero.setMinimumSize(new Dimension(800, 190));

        JPanel heroText = new JPanel();
        heroText.setOpaque(false);
        heroText.setLayout(new BoxLayout(
                heroText, BoxLayout.Y_AXIS
        ));
        heroText.setBorder(new EmptyBorder(35, 35, 25, 25));

        JLabel eyebrow = new JLabel("YOUR TRAVEL SPACE");
        eyebrow.setFont(new Font("Arial", Font.BOLD, 11));
        eyebrow.setForeground(Theme.SAND);

        JLabel heading = new JLabel(
                "<html>Where will your next<br>journey take you?</html>"
        );
        heading.setFont(new Font("Serif", Font.BOLD, 34));
        heading.setForeground(Color.WHITE);

        JLabel description = new JLabel(
                "Discover routes. Plan journeys. Create memories."
        );
        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setForeground(Theme.CARD);

        heroText.add(eyebrow);
        heroText.add(Box.createVerticalStrut(12));
        heroText.add(heading);
        heroText.add(Box.createVerticalStrut(10));
        heroText.add(description);

        hero.add(heroText, BorderLayout.CENTER);

        // SECTION HEADING
        JLabel sectionTitle = new JLabel("EXPLORE RAILCONNECT");
        sectionTitle.setFont(new Font("Arial", Font.BOLD, 12));
        sectionTitle.setForeground(Theme.WALNUT);
        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // FEATURE CARDS
        JPanel cards = new JPanel(new GridLayout(2, 2, 18, 16));
        cards.setBackground(Theme.BACKGROUND);
        cards.setAlignmentX(Component.LEFT_ALIGNMENT);
        cards.setMaximumSize(new Dimension(1200, 225));
        cards.setPreferredSize(new Dimension(900, 225));

        JButton search = createCard(
                "01", "Search Trains",
                "Explore available train routes",
                Theme.TERRACOTTA, Color.WHITE
        );

        JButton book = createCard(
                "02", "Book a Ticket",
                "Reserve your next journey",
                Theme.WALNUT, Color.WHITE
        );

        JButton view = createCard(
                "03", "View Reservation",
                "Find your ticket using PNR",
                Theme.SAND, Theme.ESPRESSO
        );

        JButton cancel = createCard(
                "04", "Cancel Ticket",
                "Manage an existing reservation",
                Theme.ESPRESSO, Theme.CARD
        );

        cards.add(search);
        cards.add(book);
        cards.add(view);
        cards.add(cancel);

        content.add(hero);
        content.add(Box.createVerticalStrut(25));
        content.add(sectionTitle);
        content.add(Box.createVerticalStrut(14));
        content.add(cards);
        content.add(Box.createVerticalGlue());

        // FOOTER
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Theme.BACKGROUND);
        footer.setBorder(new EmptyBorder(12, 35, 20, 35));

        JLabel footerText = new JLabel(
                "A MORE THOUGHTFUL WAY TO TRAVEL."
        );
        footerText.setFont(new Font("Arial", Font.PLAIN, 10));
        footerText.setForeground(Theme.MUTED);

        JButton logout = new JButton("LOG OUT  ↗");
        logout.setFont(new Font("Arial", Font.BOLD, 11));
        logout.setForeground(Theme.TERRACOTTA);
        logout.setBackground(Theme.BACKGROUND);
        logout.setFocusPainted(false);
        logout.setBorder(new EmptyBorder(10, 18, 10, 18));
        logout.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        logout.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                logout.setForeground(Theme.ESPRESSO);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                logout.setForeground(Theme.TERRACOTTA);
            }
        });

        footer.add(footerText, BorderLayout.WEST);
        footer.add(logout, BorderLayout.EAST);

        // BUTTON ACTIONS - ORIGINAL FUNCTIONALITY PRESERVED
        search.addActionListener(e ->
                new TrainSearchFrame().setVisible(true));

        book.addActionListener(e ->
                new BookingFrame().setVisible(true));

        view.addActionListener(e ->
                new ReservationViewFrame().setVisible(true));

        cancel.addActionListener(e ->
                new CancellationFrame().setVisible(true));

        logout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        main.add(nav, BorderLayout.NORTH);
        main.add(content, BorderLayout.CENTER);
        main.add(footer, BorderLayout.SOUTH);

        add(main);
    }

    // CUSTOM FEATURE CARD BUTTON
    private JButton createCard(
            String number,
            String title,
            String subtitle,
            Color background,
            Color foreground) {

        JButton card = new JButton();

        card.setLayout(new BorderLayout(8, 8));
        card.setBackground(background);
        card.setOpaque(false);
        card.setContentAreaFilled(false);
        card.setBorderPainted(false);
        card.setFocusPainted(false);
        card.setBorder(new EmptyBorder(18, 20, 18, 20));
        card.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        JLabel numberLabel = new JLabel(number);
        numberLabel.setFont(new Font("Arial", Font.BOLD, 12));
        numberLabel.setForeground(foreground);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 20));
        titleLabel.setForeground(foreground);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitleLabel.setForeground(foreground);

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(
                textPanel, BoxLayout.Y_AXIS
        ));

        textPanel.add(numberLabel);
        textPanel.add(Box.createVerticalStrut(10));
        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(subtitleLabel);

        JLabel arrow = new JLabel("↗");
        arrow.setFont(new Font("Arial", Font.BOLD, 22));
        arrow.setForeground(foreground);

        card.add(textPanel, BorderLayout.CENTER);
        card.add(arrow, BorderLayout.EAST);

        // HOVER EFFECT
        card.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                card.putClientProperty("hover", true);
                card.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.putClientProperty("hover", false);
                card.repaint();
            }
        });

        // CUSTOM ROUNDED CARD PAINTING
        card.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {

                JButton button = (JButton) c;
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                boolean hover = Boolean.TRUE.equals(
                        button.getClientProperty("hover")
                );

                Color base = button.getBackground();

                if (hover) {
                    base = brighten(base, 1.08f);
                }

                g2.setColor(base);
                g2.fillRoundRect(
                        0, 0,
                        button.getWidth(),
                        button.getHeight(),
                        22, 22
                );

                g2.dispose();

                super.paint(g, c);
            }
        });

        return card;
    }

    // LIGHTEN COLOUR ON HOVER
    private Color brighten(Color color, float factor) {
        return new Color(
                Math.min(255, (int) (color.getRed() * factor)),
                Math.min(255, (int) (color.getGreen() * factor)),
                Math.min(255, (int) (color.getBlue() * factor))
        );
    }

    // SCENIC IMAGE BANNER
    private class HeroPanel extends JPanel {

        private BufferedImage backgroundImage;

        public HeroPanel() {
            try {
                var imageURL = getClass().getResource(
                        "/images/railconnect-login.png"
                );

                if (imageURL != null) {
                    backgroundImage = ImageIO.read(imageURL);
                } else {
                    System.out.println(
                            "Dashboard banner image not found."
                    );
                }

            } catch (IOException e) {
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
                g2.setColor(Theme.WALNUT);
                g2.fillRect(0, 0, width, height);
            }

            // DARK OVERLAY FOR READABLE TEXT
            g2.setPaint(new GradientPaint(
                    0, 0,
                    new Color(35, 22, 18, 165),
                    width, 0,
                    new Color(35, 22, 18, 85)
            ));

            g2.fillRect(0, 0, width, height);

            g2.dispose();
        }
    }
}
