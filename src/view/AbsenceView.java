package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;

import model.Absence;
import controller.AbsenceController;

public class AbsenceView extends JFrame {
    
    private AbsenceController controller;
    private JTextField txtDateAbsence, txtMotif, txtIdEtudiant, txtRecherche;
    private JTable table;
    private DefaultTableModel tableModel;
    
    public AbsenceView() {
        controller = new AbsenceController();
        setTitle("Gestion des Absences");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // ===== PANEL FORMULAIRE =====
        JPanel panelForm = new JPanel(new GridLayout(3, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Informations Absences"));
        
        txtDateAbsence = new JTextField();
        txtMotif = new JTextField();
        txtIdEtudiant = new JTextField();
        
        panelForm.add(new JLabel("Date d'Absence (yyyy-mm-dd) :"));
        panelForm.add(txtDateAbsence);
        panelForm.add(new JLabel("Motif d'Absence :"));
        panelForm.add(txtMotif);
        panelForm.add(new JLabel("ID Etudiant :"));
        panelForm.add(txtIdEtudiant);
        
        // ===== PANEL BOUTONS =====
        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");
        JButton btnActualiser = new JButton("Actualiser");
        JButton btnRetour = new JButton("Retour Acceuil");

        panelButtons.add(btnAjouter);
        panelButtons.add(btnModifier);
        panelButtons.add(btnSupprimer);
        panelButtons.add(btnActualiser);
        panelButtons.add(btnRetour);
        
        // ===== TABLEAU =====
        tableModel = new DefaultTableModel(new String[]{
                "ID", "Date Absence", "Motif", 
                "ID Etudiant"
        }, 0);
        table = new JTable(tableModel);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);
        JScrollPane scrollPane = new JScrollPane(table);
        
        // ===== PANEL RECHERCHE =====
        JPanel panelRecherche = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelRecherche.add(new JLabel("Rechercher :"));
        txtRecherche = new JTextField(20);
        panelRecherche.add(txtRecherche);
        txtRecherche.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrer(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrer(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrer(); }

            private void filtrer() {
                String texte = txtRecherche.getText();
                if (texte.trim().length() == 0) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texte));
                }
            }
        });
        
        // ===== ORGANISATION PRINCIPALE =====
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(panelRecherche, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(panelForm, BorderLayout.NORTH);
        add(panelButtons, BorderLayout.SOUTH);
        add(centerPanel, BorderLayout.CENTER);
        
        // ===== ACTIONS =====
        btnAjouter.addActionListener((ActionEvent e) -> ajouterAbsence());
        btnModifier.addActionListener((ActionEvent e) -> modifierAbsence());
        btnSupprimer.addActionListener((ActionEvent e) -> supprimerAbsence());
        btnActualiser.addActionListener((ActionEvent e) -> chargerAbsence());
        btnRetour.addActionListener((ActionEvent e) -> retourAccueil());
        
        // Clic sur une ligne → remplir le formulaire
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtDateAbsence.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtMotif.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    txtIdEtudiant.setText(tableModel.getValueAt(selectedRow, 3).toString());
                }
            }
        });
        
        // Charger données au démarrage
        chargerAbsence();
    }
    
    private void ajouterAbsence() {
        try {
            if (txtDateAbsence.getText().isEmpty() || txtMotif.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Date et motif d'absence sont obligatoires !");
                return;
            }

            Absence abs = new Absence();
            abs.setDateAbsence(java.sql.Date.valueOf(txtDateAbsence.getText()));
            abs.setMotif(txtMotif.getText());
            abs.setIdEtudiant(Integer.parseInt(txtIdEtudiant.getText()));

            if (controller.ajouterAbsence(abs)) {
                JOptionPane.showMessageDialog(this, "Absence ajouté avec succès !");
                chargerAbsence();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Données invalides : " + ex.getMessage());
        }
    }
    
    private void modifierAbsence() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                Absence abs = new Absence();
                abs.setIdAbsence(id);
                abs.setDateAbsence(java.sql.Date.valueOf(txtDateAbsence.getText()));
                abs.setMotif(txtMotif.getText());
                abs.setIdEtudiant(Integer.parseInt(txtIdEtudiant.getText()));

                if (controller.modifierAbsence(abs)) {
                    JOptionPane.showMessageDialog(this, "Modification réussie !");
                    chargerAbsence();
                    viderFormulaire();
                } else {
                    JOptionPane.showMessageDialog(this, "Erreur lors de la modification.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez une absence à modifier !");
        }
    }
    
    private void supprimerAbsence() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            if (controller.supprimerAbsence(id)) {
                JOptionPane.showMessageDialog(this, "Absence supprimé !");
                chargerAbsence();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la suppression.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez une absence.");
        }
    }
    
    private void chargerAbsence() {
        tableModel.setRowCount(0);
        List<Absence> liste = controller.getTousLesAbsences();
        for (Absence e : liste) {
            tableModel.addRow(new Object[]{
                    e.getIdAbsence(),
                    e.getDateAbsence(), e.getMotif(),
                    e.getIdEtudiant()
            });
        }
    }
    
    private void viderFormulaire() {
        txtDateAbsence.setText("");
        txtMotif.setText("");
        txtIdEtudiant.setText("");
    }
    
    private void retourAccueil() {
        dispose();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AbsenceView().setVisible(true));
    }
    
}
