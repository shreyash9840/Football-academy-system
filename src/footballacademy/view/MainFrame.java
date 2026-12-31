
package footballacademy.view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private LoginPanel loginPanel;
    private DashBoardPanel dashBoardPanel;

    private static final String LOGIN_SCREEN = "LOGIN";
    private static final String DASHBOARD_SCREEN = "DASHBOARD";

    public MainFrame() {

        setTitle("Football Academy Management System");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        loginPanel = new LoginPanel();


        dashBoardPanel = new DashBoardPanel();

        mainPanel.add(loginPanel, LOGIN_SCREEN);
        mainPanel.add(DASHBOARD_SCREEN, dashBoardPanel);
        
        dashBoardPanel.setLogoutAction(this::logout);
        loginPanel.setLoginAction(e -> login());

        add(mainPanel);

        cardLayout.show(mainPanel, LOGIN_SCREEN);
    }

    private void login() {

        String username = loginPanel.getUsername();
        String password = loginPanel.getPassword();

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your username and password.",
                    "Login Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Welcome to La Masia Academy, " + username + "!",
                "Login Successful",
                JOptionPane.INFORMATION_MESSAGE
        );

        cardLayout.show(mainPanel, DASHBOARD_SCREEN);
    }

    public void logout() {

        loginPanel.clearFields();

        cardLayout.show(mainPanel, LOGIN_SCREEN);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e) {
                System.out.println(
                        "Could not set system look and feel."
                );
            }

            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}

