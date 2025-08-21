package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu extends JFrame {
    
    public MainMenu() {
        setTitle("Système de Gestion Scolaire - Menu Principal");
        setSize(600,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3, 15, 15));
        
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Boutons
        JButton btnDashboard = new JButton("Tableau de bord");
        JButton btnEtudiants = new JButton("Gestion d'Etudiants");
        JButton btnEnseignants = new JButton("Gestion d'Enseignants");
        JButton btnClasses = new JButton("Gestion de Classes");
        JButton btnCours = new JButton("Gestion de Cours");
        JButton btnNotes = new JButton("Gestion de Notes");
        JButton btnAbsences = new JButton("Gestion d'Absences");
        JButton btnPaiements = new JButton("Gestion de Paiements");
        JButton btnQuitter = new JButton("Quitter");
        
        // Ajout Boutons
        panel.add(btnDashboard);
        panel.add(btnEtudiants);
        panel.add(btnEnseignants);
        panel.add(btnClasses);
        panel.add(btnCours);
        panel.add(btnNotes);
        panel.add(btnAbsences);
        panel.add(btnPaiements);
        panel.add(btnQuitter);
        
        add(panel, BorderLayout.CENTER);
        
        // Actions des Boutons
        btnEtudiants.addActionListener(e -> {
            new EtudiantView().setVisible(true);
        });
        
        btnEnseignants.addActionListener(e -> {
            new EnseignantView().setVisible(true);
        });
        
        btnClasses.addActionListener(e -> {
            new ClasseView().setVisible(true);
        });
        
        btnCours.addActionListener(e -> {
            new CoursView().setVisible(true);
        });
        
        btnPaiements.addActionListener(e -> {
            new PaiementView().setVisible(true);
        });
        
        btnAbsences.addActionListener(e -> {
            new AbsenceView().setVisible(true);
        });
        
        btnNotes.addActionListener(e -> {
            new NoteView().setVisible(true);
        });
        
        btnQuitter.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Voulez-vous vraiment quitter ?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_NO_OPTION) {
                System.exit(0);
            }
        });
        
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}
