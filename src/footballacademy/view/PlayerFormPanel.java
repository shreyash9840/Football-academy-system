
package footballacademy.view;

import footballacademy.controller.PlayerController;
import footballacademy.model.Category;
import footballacademy.model.Player;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PlayerFormPanel extends JPanel {

    private PlayerController controller;

    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField contactField;

    private JComboBox<String> genderComboBox;
    private JComboBox<Category> categoryComboBox;

    private JButton saveButton;
    private JButton updateButton;

    private Runnable onSaveAction;
    private Runnable onCancelAction;

    public PlayerFormPanel(PlayerController controller) {

        this.controller = controller;

        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));

        setBorder(
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );

        add(createFormPanel(), BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {

        JPanel formPanel = new JPanel(new GridBagLayout());

        formPanel.setBackground(Color.WHITE);

        formPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 230)
                        ),
                        BorderFactory.createEmptyBorder(
                                25, 30, 25, 30
                        )
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("Player Registration Form");

        heading.setFont(
                new Font("Arial", Font.BOLD, 23)
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        formPanel.add(heading, gbc);

        gbc.gridwidth = 1;

        idField = new JTextField(20);
        addFormRow(formPanel, gbc, "Player ID:", idField, 1);

        nameField = new JTextField(20);
        addFormRow(formPanel, gbc, "Player Name:", nameField, 2);

        ageField = new JTextField(20);
        addFormRow(formPanel, gbc, "Age:", ageField, 3);

        genderComboBox = new JComboBox<>(
                new String[]{
                        "Select Gender",
                        "Male",
                        "Female",
                        "Other"
                }
        );

        addFormRow(formPanel, gbc, "Gender:", genderComboBox, 4);

        contactField = new JTextField(20);
        addFormRow(formPanel, gbc, "Contact Number:", contactField, 5);

        categoryComboBox = new JComboBox<>();

        categoryComboBox.addItem(
                new Category(0, "Not Assigned", "")
        );

        addFormRow(formPanel, gbc, "Category:", categoryComboBox, 6);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 5)
        );

        buttonPanel.setBackground(Color.WHITE);

        saveButton = new JButton("Save Player");
        updateButton = new JButton("Update Player");

        JButton clearButton = new JButton("Clear");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(e -> savePlayer());

        updateButton.addActionListener(e -> updatePlayer());

        clearButton.addActionListener(e -> clearFields());

        cancelButton.addActionListener(e -> {

            if (onCancelAction != null) {
                onCancelAction.run();
            }
        });

        buttonPanel.add(saveButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;

        formPanel.add(buttonPanel, gbc);

        setUpdateMode(false);

        return formPanel;
    }

    private void addFormRow(
            JPanel panel,
            GridBagConstraints gbc,
            String labelText,
            JComponent component,
            int row
    ) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;

        JLabel label = new JLabel(labelText);

        label.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(component, gbc);
    }

    private void savePlayer() {

        try {

            int playerId = Integer.parseInt(
                    idField.getText().trim()
            );

            String playerName = nameField.getText().trim();

            int age = Integer.parseInt(
                    ageField.getText().trim()
            );

            String gender =
                    (String) genderComboBox.getSelectedItem();

            String contact = contactField.getText().trim();

            Category category =
                    (Category) categoryComboBox.getSelectedItem();

            if (gender == null ||
                    gender.equals("Select Gender")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a gender."
                );

                return;
            }

            if (playerName.isEmpty() || contact.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please complete all required fields."
                );

                return;
            }

            Player player = new Player(
                    playerId,
                    playerName,
                    age,
                    gender,
                    contact,
                    category
            );

            if (controller.addPlayer(player)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Player added successfully!"
                );

                clearFields();

                if (onSaveAction != null) {
                    onSaveAction.run();
                }

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to add player. Check the details and ensure the ID is unique."
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Player ID and Age must be valid numbers."
            );
        }
    }

    private void updatePlayer() {

        try {

            int playerId = Integer.parseInt(
                    idField.getText().trim()
            );

            String playerName = nameField.getText().trim();

            int age = Integer.parseInt(
                    ageField.getText().trim()
            );

            String gender =
                    (String) genderComboBox.getSelectedItem();

            String contact = contactField.getText().trim();

            Category category =
                    (Category) categoryComboBox.getSelectedItem();

            if (gender == null ||
                    gender.equals("Select Gender")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a gender."
                );

                return;
            }

            if (playerName.isEmpty() || contact.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please complete all required fields."
                );

                return;
            }

            Player updatedPlayer = new Player(
                    playerId,
                    playerName,
                    age,
                    gender,
                    contact,
                    category
            );

            if (controller.updatePlayer(
                    playerId,
                    updatedPlayer
            )) {

                JOptionPane.showMessageDialog(
                        this,
                        "Player updated successfully!"
                );

                clearFields();

                if (onSaveAction != null) {
                    onSaveAction.run();
                }

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to update player. Please check the details."
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Player ID and Age must be valid numbers."
            );
        }
    }

    public void loadPlayer(Player player) {

        if (player == null) {
            return;
        }

        idField.setText(
                String.valueOf(player.getPlayerId())
        );

        nameField.setText(player.getPlayerName());

        ageField.setText(
                String.valueOf(player.getAge())
        );

        genderComboBox.setSelectedItem(
                player.getGender()
        );

        contactField.setText(
                player.getContactNumber()
        );

        if (player.getCategory() != null) {

            categoryComboBox.setSelectedItem(
                    player.getCategory()
            );

        } else {

            categoryComboBox.setSelectedIndex(0);
        }

        setUpdateMode(true);
    }

    private void setUpdateMode(boolean mode) {

        saveButton.setVisible(!mode);

        updateButton.setVisible(mode);

        idField.setEditable(!mode);
    }

    public void clearFields() {

        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        contactField.setText("");

        genderComboBox.setSelectedIndex(0);

        categoryComboBox.setSelectedIndex(0);

        setUpdateMode(false);
    }

    public void setCategories(List<Category> categories) {

        categoryComboBox.removeAllItems();

        categoryComboBox.addItem(
                new Category(0, "Not Assigned", "")
        );

        if (categories != null) {

            for (Category category : categories) {

                if (category != null) {
                    categoryComboBox.addItem(category);
                }
            }
        }
    }

    public void setOnSaveAction(Runnable action) {

        this.onSaveAction = action;
    }

    public void setOnCancelAction(Runnable action) {

        this.onCancelAction = action;
    }
}
