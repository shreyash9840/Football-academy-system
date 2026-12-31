
package footballacademy.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;

public class LoginPanel extends JPanel {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox rememberMeCheckBox;
    private JButton loginButton;

    private ActionListener loginAction;

    private static final String LOGO_PATH =
            "resources/images/logo.png";

    private static final String ACADEMY_IMAGE_PATH =
            "resources/images/academy.jpg";

    public LoginPanel() {

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(
                new BoxLayout(mainPanel, BoxLayout.Y_AXIS)
        );
        mainPanel.setBackground(Color.WHITE);

        JLabel logoLabel = new JLabel();
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        ImageIcon logoIcon = loadImage(LOGO_PATH, 65, 65);

        if (logoIcon != null) {
            logoLabel.setIcon(logoIcon);
        } else {
            logoLabel.setText("⚽");
            logoLabel.setFont(
                    new Font("Arial", Font.PLAIN, 45)
            );
        }

        JLabel academyName = new JLabel("MES QUE UN CLUB");
        academyName.setFont(
                new Font("Arial", Font.BOLD, 14)
        );
        academyName.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcomeLabel = new JLabel(
                "Welcome to La Masia Academy"
        );
        welcomeLabel.setFont(
                new Font("Arial", Font.PLAIN, 20)
        );
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel loginTitle = new JLabel("Login");
        loginTitle.setFont(
                new Font("Arial", Font.BOLD, 30)
        );
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = new JTextField();
        usernameField.setMaximumSize(
                new Dimension(320, 35)
        );
        usernameField.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        passwordField = new JPasswordField();
        passwordField.setMaximumSize(
                new Dimension(320, 35)
        );
        passwordField.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        loginButton = new JButton("Login");
        loginButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );
        loginButton.setPreferredSize(
                new Dimension(120, 38)
        );
        loginButton.setMaximumSize(
                new Dimension(120, 38)
        );
        loginButton.setBackground(
                new Color(35, 65, 110)
        );
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        rememberMeCheckBox = new JCheckBox(
                "Keep me logged in for 1 year"
        );
        rememberMeCheckBox.setBackground(Color.WHITE);
        rememberMeCheckBox.setFont(
                new Font("Arial", Font.PLAIN, 12)
        );
        rememberMeCheckBox.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel academyImageLabel = new JLabel();
        academyImageLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        ImageIcon academyIcon = loadImage(
                ACADEMY_IMAGE_PATH, 370, 190
        );

        if (academyIcon != null) {
            academyImageLabel.setIcon(academyIcon);
        } else {
            academyImageLabel.setText(
                    "Academy image not found"
            );
            academyImageLabel.setPreferredSize(
                    new Dimension(370, 190)
            );
            academyImageLabel.setHorizontalAlignment(
                    SwingConstants.CENTER
            );
            academyImageLabel.setBorder(
                    BorderFactory.createLineBorder(Color.GRAY)
            );
        }

        mainPanel.add(logoLabel);
        mainPanel.add(Box.createVerticalStrut(5));

        mainPanel.add(academyName);
        mainPanel.add(Box.createVerticalStrut(15));

        mainPanel.add(welcomeLabel);
        mainPanel.add(Box.createVerticalStrut(12));

        mainPanel.add(loginTitle);
        mainPanel.add(Box.createVerticalStrut(20));

        mainPanel.add(usernameLabel);
        mainPanel.add(Box.createVerticalStrut(5));

        mainPanel.add(usernameField);
        mainPanel.add(Box.createVerticalStrut(12));

        mainPanel.add(passwordLabel);
        mainPanel.add(Box.createVerticalStrut(5));

        mainPanel.add(passwordField);
        mainPanel.add(Box.createVerticalStrut(15));

        mainPanel.add(loginButton);
        mainPanel.add(Box.createVerticalStrut(10));

        mainPanel.add(rememberMeCheckBox);
        mainPanel.add(Box.createVerticalStrut(15));

        mainPanel.add(academyImageLabel);

        JPanel centerPanel = new JPanel(
                new GridBagLayout()
        );
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(mainPanel);

        add(centerPanel, BorderLayout.CENTER);

        loginButton.addActionListener(e -> handleLogin());

        passwordField.addActionListener(
                e -> handleLogin()
        );
    }

    private ImageIcon loadImage(
            String path, int width, int height) {

        File imageFile = new File(path);

        if (!imageFile.exists()) {
            System.out.println(
                    "Image not found: " + path
            );
            return null;
        }

        ImageIcon originalIcon = new ImageIcon(path);

        Image resizedImage = originalIcon.getImage()
                .getScaledInstance(
                        width,
                        height,
                        Image.SCALE_SMOOTH
                );

        return new ImageIcon(resizedImage);
    }

    private void handleLogin() {

        String username = usernameField.getText().trim();

        String password = new String(
                passwordField.getPassword()
        );

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both username and password.",
                    "Login Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (loginAction != null) {

            loginAction.actionPerformed(
                    new java.awt.event.ActionEvent(
                            this,
                            java.awt.event.ActionEvent.ACTION_PERFORMED,
                            "login"
                    )
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Login action has not been connected yet."
            );
        }
    }

    public void setLoginAction(ActionListener action) {
        this.loginAction = action;
    }

    public String getUsername() {
        return usernameField.getText().trim();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public boolean isRememberMeSelected() {
        return rememberMeCheckBox.isSelected();
    }

    public void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        rememberMeCheckBox.setSelected(false);
    }
}
