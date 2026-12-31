
package footballacademy.view;

import footballacademy.controller.PlayerController;
import footballacademy.model.Player;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class HomePanel extends JPanel {

    private PlayerController controller;

    private JLabel totalPlayersLabel;
    private JLabel recentPlayersLabel;
    private JTextArea recentPlayersArea;

    private Runnable openPlayersAction;

    private final Color BACKGROUND =
            new Color(245, 247, 250);

    private final Color DARK_BLUE =
            new Color(24, 39, 66);

    private final Color ACCENT_BLUE =
            new Color(42, 91, 160);

    public HomePanel(PlayerController controller) {

        this.controller = controller;

        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND);

        setBorder(
                new EmptyBorder(30, 35, 30, 35)
        );

        // Add header
        add(createHeader(), BorderLayout.NORTH);

        // Add main content
        add(createMainContent(), BorderLayout.CENTER);

        // Load player information
        refreshData();
    }

    // ================= HEADER =================

    private JPanel createHeader() {

        JPanel headerPanel = new JPanel();

        headerPanel.setLayout(
                new BoxLayout(
                        headerPanel,
                        BoxLayout.Y_AXIS
                )
        );

        headerPanel.setBackground(BACKGROUND);

        JLabel titleLabel = new JLabel(
                "Welcome to La Masia Academy"
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        titleLabel.setForeground(DARK_BLUE);

        JLabel subtitleLabel = new JLabel(
                "Football Academy Management Dashboard"
        );

        subtitleLabel.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        subtitleLabel.setForeground(Color.GRAY);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitleLabel);

        return headerPanel;
    }

    // ================= MAIN CONTENT =================

    private JPanel createMainContent() {

        JPanel mainContent = new JPanel(
                new BorderLayout(15, 20)
        );

        mainContent.setBackground(BACKGROUND);

        // Statistics section
        JPanel statisticsPanel = new JPanel(
                new GridLayout(1, 2, 20, 20)
        );

        statisticsPanel.setBackground(BACKGROUND);

        totalPlayersLabel = new JLabel("0");

        recentPlayersLabel = new JLabel("0");

        statisticsPanel.add(
                createStatisticCard(
                        "Total Registered Players",
                        totalPlayersLabel,
                        new Color(45, 105, 180)
                )
        );

        statisticsPanel.add(
                createStatisticCard(
                        "Recently Added Players",
                        recentPlayersLabel,
                        new Color(40, 145, 110)
                )
        );

        mainContent.add(
                statisticsPanel,
                BorderLayout.NORTH
        );

        // Recent players section
        JPanel recentPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        recentPanel.setBackground(Color.WHITE);

        recentPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 230)
                        ),
                        new EmptyBorder(18, 18, 18, 18)
                )
        );

        JLabel recentTitle = new JLabel(
                "Recently Registered Players"
        );

        recentTitle.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        recentPlayersArea = new JTextArea();

        recentPlayersArea.setEditable(false);

        recentPlayersArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        recentPlayersArea.setBackground(Color.WHITE);

        recentPlayersArea.setLineWrap(true);

        recentPlayersArea.setWrapStyleWord(true);

        recentPanel.add(
                recentTitle,
                BorderLayout.NORTH
        );

        recentPanel.add(
                new JScrollPane(recentPlayersArea),
                BorderLayout.CENTER
        );

        mainContent.add(
                recentPanel,
                BorderLayout.CENTER
        );

        // Quick action section
        JPanel actionPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 10)
        );

        actionPanel.setBackground(BACKGROUND);

        JButton managePlayersButton = new JButton(
                "Manage Players"
        );

        managePlayersButton.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        managePlayersButton.setBackground(ACCENT_BLUE);

        managePlayersButton.setForeground(Color.WHITE);

        managePlayersButton.setFocusPainted(false);

        managePlayersButton.addActionListener(e -> {

            if (openPlayersAction != null) {
                openPlayersAction.run();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Player management navigation is not connected."
                );
            }
        });

        actionPanel.add(managePlayersButton);

        mainContent.add(
                actionPanel,
                BorderLayout.SOUTH
        );

        return mainContent;
    }

    // ================= STATISTIC CARD =================

    private JPanel createStatisticCard(
            String title,
            JLabel valueLabel,
            Color accentColor
    ) {

        JPanel card = new JPanel();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 230)
                        ),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        titleLabel.setForeground(Color.GRAY);

        valueLabel.setFont(
                new Font("Arial", Font.BOLD, 32)
        );

        valueLabel.setForeground(accentColor);

        card.add(titleLabel);

        card.add(Box.createVerticalStrut(15));

        card.add(valueLabel);

        return card;
    }

    // ================= REFRESH DATA =================

    public void refreshData() {

        // Update total players
        totalPlayersLabel.setText(
                String.valueOf(
                        controller.getTotalPlayers()
                )
        );

        // Get recent players from Queue
        List<Player> recentPlayers =
                controller.getRecentPlayers();

        recentPlayersLabel.setText(
                String.valueOf(recentPlayers.size())
        );

        recentPlayersArea.setText("");

        if (recentPlayers.isEmpty()) {

            recentPlayersArea.setText(
                    "No players have been registered yet."
            );

        } else {

            for (Player player : recentPlayers) {

                recentPlayersArea.append(
                        "Player ID: "
                        + player.getPlayerId()
                        + "\nPlayer Name: "
                        + player.getPlayerName()
                        + "\nAge: "
                        + player.getAge()
                        + "\n"
                        + "------------------------------"
                        + "\n"
                );
            }
        }
    }

    // ================= NAVIGATION =================

    public void setOpenPlayersAction(Runnable action) {

        this.openPlayersAction = action;
    }
}

