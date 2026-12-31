
package footballacademy.view;

import footballacademy.controller.PlayerController;
import footballacademy.model.Player;

import javax.swing.*;
import java.awt.*;

public class DashBoardPanel extends JPanel {

    private PlayerController controller;

    private CardLayout contentLayout;
    private JPanel contentPanel;

    private HomePanel homePanel;
    private PlayerListPanel playerListPanel;
    private PlayerFormPanel playerFormPanel;

    private Runnable logoutAction;

    private static final String HOME = "HOME";
    private static final String PLAYERS = "PLAYERS";
    private static final String FORM = "FORM";

    public DashBoardPanel() {

        controller = new PlayerController();

        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));
        add(createSidebar(), BorderLayout.WEST);

        contentLayout = new CardLayout();
        contentPanel = new JPanel(contentLayout);

        homePanel = new HomePanel(controller);

        homePanel.setOpenPlayersAction(this::showPlayers);

        playerListPanel = new PlayerListPanel(controller);

        playerFormPanel = new PlayerFormPanel(controller);

        playerListPanel.setAddAction(this::openAddPlayerForm);

        playerListPanel.setEditAction(this::openEditPlayerForm);

        playerFormPanel.setOnSaveAction(() -> {

            playerListPanel.refreshTable();
            homePanel.refreshData();

            showPlayers();
        });

        playerFormPanel.setOnCancelAction(this::showPlayers);

        contentPanel.add(homePanel, HOME);
        contentPanel.add(playerListPanel, PLAYERS);
        contentPanel.add(playerFormPanel, FORM);

        add(contentPanel, BorderLayout.CENTER);

        showHome();
    }

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(
                new Dimension(220, 0)
        );

        sidebar.setBackground(
                new Color(20, 35, 55)
        );

        sidebar.setLayout(
                new BoxLayout(sidebar, BoxLayout.Y_AXIS)
        );

        JLabel logo = new JLabel("LA MASIA");

        logo.setForeground(Color.WHITE);

        logo.setFont(
                new Font("Arial", Font.BOLD, 25)
        );

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("ACADEMY MANAGEMENT");

        subtitle.setForeground(Color.LIGHT_GRAY);

        subtitle.setFont(
                new Font("Arial", Font.PLAIN, 10)
        );

        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(Box.createVerticalStrut(30));
        sidebar.add(logo);
        sidebar.add(subtitle);

        sidebar.add(Box.createVerticalStrut(45));

        JButton dashboardButton =
                createSidebarButton("Dashboard");

        JButton playersButton =
                createSidebarButton("Manage Players");

        JButton logoutButton =
                createSidebarButton("Logout");

        dashboardButton.addActionListener(e -> showHome());

        playersButton.addActionListener(e -> showPlayers());

        logoutButton.addActionListener(e -> {

            if (logoutAction != null) {
                logoutAction.run();
            }
        });

        sidebar.add(dashboardButton);
        sidebar.add(playersButton);

        sidebar.add(Box.createVerticalGlue());

        sidebar.add(logoutButton);

        sidebar.add(Box.createVerticalStrut(25));

        return sidebar;
    }

    private JButton createSidebarButton(String text) {

        JButton button = new JButton(text);

        button.setMaximumSize(
                new Dimension(190, 45)
        );

        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setBackground(
                new Color(35, 55, 80)
        );

        button.setForeground(Color.WHITE);

        button.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    private void openAddPlayerForm() {

        playerFormPanel.clearFields();

        contentLayout.show(contentPanel, FORM);
    }

    // Open form for editing a player
    private void openEditPlayerForm(Player player) {

        if (player == null) {
            return;
        }

        playerFormPanel.loadPlayer(player);

        contentLayout.show(contentPanel, FORM);
    }

    private void showHome() {

        homePanel.refreshData();

        playerListPanel.refreshTable();

        contentLayout.show(contentPanel, HOME);
    }

    private void showPlayers() {

        playerListPanel.refreshTable();

        contentLayout.show(contentPanel, PLAYERS);
    }

    public void setLogoutAction(Runnable action) {

        this.logoutAction = action;
    }

    public PlayerController getController() {

        return controller;
    }
}
