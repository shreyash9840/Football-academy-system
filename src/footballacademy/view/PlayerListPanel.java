
package footballacademy.view;

import footballacademy.controller.PlayerController;
import footballacademy.model.Player;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class PlayerListPanel extends JPanel {

    private PlayerController controller;

    private JTable playerTable;
    private DefaultTableModel tableModel;

    private JTextField searchField;

    // Actions provided by the dashboard
    private Consumer<Player> editAction;
    private Runnable addAction;

    public PlayerListPanel(PlayerController controller) {

        this.controller = controller;

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));

        setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // Heading
        JLabel heading = new JLabel("Player Management");

        heading.setFont(
                new Font("Arial", Font.BOLD, 25)
        );

        add(heading, BorderLayout.NORTH);

        // Create player table
        createPlayerTable();

        // Create action buttons
        add(createButtonPanel(), BorderLayout.SOUTH);

        // Load existing players
        refreshTable();
    }

    // Create player table
    private void createPlayerTable() {

        String[] columns = {
                "Player ID",
                "Player Name",
                "Age",
                "Gender",
                "Contact Number",
                "Category"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        playerTable = new JTable(tableModel);

        playerTable.setRowHeight(30);

        playerTable.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        playerTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        playerTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(playerTable);

        add(scrollPane, BorderLayout.CENTER);
    }

    // Create buttons and search field
    private JPanel createButtonPanel() {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        panel.setBackground(new Color(245, 247, 250));

        JButton addButton = new JButton("Add Player");
        JButton editButton = new JButton("Edit Player");
        JButton deleteButton = new JButton("Delete Player");
        JButton searchButton = new JButton("Search by ID");
        JButton refreshButton = new JButton("Refresh");
        JButton showAllButton = new JButton("Show All");

        searchField = new JTextField(8);

        addButton.addActionListener(e -> {

            if (addAction != null) {
                addAction.run();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Add Player action has not been connected."
                );
            }
        });

        editButton.addActionListener(e -> editSelectedPlayer());

        deleteButton.addActionListener(e -> deleteSelectedPlayer());

        searchButton.addActionListener(e -> searchPlayer());

        refreshButton.addActionListener(e -> refreshTable());

        showAllButton.addActionListener(e -> refreshTable());

        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(new JLabel("Player ID:"));
        panel.add(searchField);
        panel.add(searchButton);
        panel.add(refreshButton);
        panel.add(showAllButton);

        return panel;
    }

    // Get selected player
    private Player getSelectedPlayer() {

        int selectedRow = playerTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a player first."
            );

            return null;
        }

        int playerId = Integer.parseInt(
                tableModel.getValueAt(selectedRow, 0).toString()
        );

        return controller.searchPlayer(playerId);
    }

    // Edit selected player
    private void editSelectedPlayer() {

        Player player = getSelectedPlayer();

        if (player == null) {
            return;
        }

        if (editAction != null) {
            editAction.accept(player);
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Edit Player action has not been connected."
            );
        }
    }

    // Delete selected player
    private void deleteSelectedPlayer() {

        Player player = getSelectedPlayer();

        if (player == null) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete "
                        + player.getPlayerName() + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            boolean deleted = controller.deletePlayer(
                    player.getPlayerId()
            );

            if (deleted) {

                JOptionPane.showMessageDialog(
                        this,
                        "Player deleted successfully."
                );

                refreshTable();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to delete player."
                );
            }
        }
    }

    // Search player by ID
    private void searchPlayer() {

        String input = searchField.getText().trim();

        if (input.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a Player ID."
            );

            return;
        }

        try {

            int playerId = Integer.parseInt(input);

            Player player = controller.searchPlayer(playerId);

            tableModel.setRowCount(0);

            if (player != null) {

                addPlayerToTable(player);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Player not found."
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid numeric Player ID."
            );
        }
    }

    public void refreshTable() {

        tableModel.setRowCount(0);

        List<Player> players = controller.getAllPlayers();

        for (Player player : players) {
            addPlayerToTable(player);
        }
    }

    private void addPlayerToTable(Player player) {

        String categoryName = "Not Assigned";

        if (player.getCategory() != null) {

            categoryName = player.getCategory()
                    .getCategoryName();
        }

        Object[] row = {
                player.getPlayerId(),
                player.getPlayerName(),
                player.getAge(),
                player.getGender(),
                player.getContactNumber(),
                categoryName
        };

        tableModel.addRow(row);
    }

    public void setAddAction(Runnable action) {
        this.addAction = action;
    }

    public void setEditAction(Consumer<Player> action) {
        this.editAction = action;
    }

    public JTable getPlayerTable() {
        return playerTable;
    }
}

