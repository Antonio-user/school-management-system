package view;

import model.User;
import model.dao.UserDAO;
import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    
    public LoginView() {
        setTitle("Login - Système de Gestion Scolaire");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblUser = new JLabel("Nom d'utilisateur : ");
        JLabel lblPass = new JLabel("Mot de passe : ");
        
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        
        JButton btnLogin = new JButton("Se Connecter");
        JButton btnRegister = new JButton("Créer un compte");
        
        panel.add(lblUser);
        panel.add(txtUsername);
        panel.add(lblPass);
        panel.add(txtPassword);
        panel.add(btnLogin);
        panel.add(btnRegister);
        
        add(panel);
        
        // Actions Login
        btnLogin.addActionListener(e -> {
            String username = txtUsername.getText();
            String password = new String(txtPassword.getPassword());
            
            UserDAO userDAO = new UserDAO();
            User user = userDAO.login(username, password);
            
            if (user != null) {
                JOptionPane.showMessageDialog(this, "Bienvenue " + user.getUsername() + " (" + 
                        user.getRole() + " )");
                new MainMenu().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Identifiants incorrects !");
            }
        });
        
        // Action Register
        btnRegister.addActionListener(e -> {
            new RegisterView().setVisible(true);
            
        });
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
    
}
