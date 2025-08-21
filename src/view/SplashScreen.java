package view;

import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {
    
    public SplashScreen() {
        
        setUndecorated(true);
        setSize(500, 300);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(30, 144, 255));
        
        // Titre principal
        JLabel title = new JLabel("School Management System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        
        // Barre de progression
        JProgressBar progressBar = new JProgressBar();
        progressBar.setForeground(new Color(0, 255, 100));
        progressBar.setBackground(Color.WHITE);
        progressBar.setStringPainted(true);
        
        setLayout(new BorderLayout());
        add(title, BorderLayout.CENTER);
        add(progressBar, BorderLayout.SOUTH);
        
        // Thread pour simuler un chargement
        new Thread(() -> {
            try {
                for (int i = 0; i <= 100; i++) {
                    progressBar.setValue(i);
                    Thread.sleep(50); // Durée du chargement
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
            
            // Quand chargement est terminé - ouvrir LoginView
            dispose();
            new LoginView().setVisible(true);
        }).start();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SplashScreen().setVisible(true));
    }
    
}
