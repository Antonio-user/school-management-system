package view;

import model.User;
import model.dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class RegisterView extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cbRole;
    
    public RegisterView() {
        setTitle("Créer un compte");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblUser = new JLabel("Nom d'utilisateur : ");
        JLabel lblPass = new JLabel("Mot de passe : ");
        JLabel lblRole = new JLabel("Rôle : ");
        
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        cbRole = new JComboBox<>(new String[]
        {"Directeur(trice)", "Enseignant(e)", "Etudiant(e)", "Surveillant(e)"});
        
        JButton btnRegister = new JButton("S'inscrire");
        JButton btnLogin = new JButton("Se Connecter");
        
        panel.add(lblUser);
        panel.add(txtUsername);
        panel.add(lblPass);
        panel.add(txtPassword);
        panel.add(lblRole);
        panel.add(cbRole);
        panel.add(new JLabel());
        panel.add(btnRegister);
        panel.add(btnLogin);
        
        add(panel);
        
        // Action Register
        btnRegister.addActionListener(e -> {
            String username = txtUsername.getText();
            String password = new String(txtPassword.getPassword());
            String role = cbRole.getSelectedItem().toString();
            
            User user = new User(0, username, password, role);
            UserDAO userDAO = new UserDAO();
            
            if (userDAO.register(user)) {
                JOptionPane.showMessageDialog(this, "Compte Créé avec succès !");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la création du compte.");
            }
        });
        
        // Action Login
        btnLogin.addActionListener(e -> {
            new LoginView().setVisible(true);
            dispose();
        });
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegisterView().setVisible(true));
    }
    
}
