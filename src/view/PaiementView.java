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

import controller.PaiementController;
import model.Paiement;

public class PaiementView extends JFrame {
    
    private PaiementController controller;
    private JTextField txtDatePaiement, txtMontant, txtTypeFrais, txtIdEtudiant, txtRecherche;
    private JTable table;
    private DefaultTableModel tableModel;
    
    public PaiementView() {
        controller = new PaiementController();
        setTitle("Gestion des Paiements");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // ===== PANEL FORMULAIRE =====
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Informations Paiements"));
        
        txtDatePaiement = new JTextField();
        txtMontant = new JTextField();
        txtTypeFrais = new JTextField();
        txtIdEtudiant = new JTextField();
        
        panelForm.add(new JLabel("Date de paiement (yyyy-mm-dd) :"));
        panelForm.add(txtDatePaiement);
        panelForm.add(new JLabel("Montant de paiement :"));
        panelForm.add(txtMontant);
        panelForm.add(new JLabel("Type de frais :"));
        panelForm.add(txtTypeFrais);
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
                "ID", "Date Paiement", "Montant", 
                "Type Frais", "ID Etudiant"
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
        btnAjouter.addActionListener((ActionEvent e) -> ajouterPaiement());
        btnModifier.addActionListener((ActionEvent e) -> modifierPaiement());
        btnSupprimer.addActionListener((ActionEvent e) -> supprimerPaiement());
        btnActualiser.addActionListener((ActionEvent e) -> chargerPaiement());
        btnRetour.addActionListener((ActionEvent e) -> retourAccueil());
        
        // Clic sur une ligne → remplir le formulaire
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtDatePaiement.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtMontant.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    txtTypeFrais.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    txtIdEtudiant.setText(tableModel.getValueAt(selectedRow, 4).toString());
                }
            }
        });
        
        // Charger données au démarrage
        chargerPaiement();
    }
    
    private void ajouterPaiement() {
        try {
            if (txtDatePaiement.getText().isEmpty() || txtMontant.getText().isEmpty() || txtTypeFrais.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Date, montant et le type de paiement sont obligatoires !");
                return;
            }

            Paiement pmt = new Paiement();
            pmt.setDatePaiement(java.sql.Date.valueOf(txtDatePaiement.getText()));
            pmt.setMontant(Double.parseDouble(txtMontant.getText()));
            pmt.setTypeFrais(txtTypeFrais.getText());
            pmt.setIdEtudiant(Integer.parseInt(txtIdEtudiant.getText()));

            if (controller.ajouterPaiement(pmt)) {
                JOptionPane.showMessageDialog(this, "Paiement ajouté avec succès !");
                chargerPaiement();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Données invalides : " + ex.getMessage());
        }
    }
    
    private void modifierPaiement() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                Paiement pmt = new Paiement();
                pmt.setIdPaiement(id);
                pmt.setDatePaiement(java.sql.Date.valueOf(txtDatePaiement.getText()));
                pmt.setMontant(Double.parseDouble(txtMontant.getText()));
                pmt.setTypeFrais(txtTypeFrais.getText());
                pmt.setIdEtudiant(Integer.parseInt(txtIdEtudiant.getText()));

                if (controller.modifierPaiement(pmt)) {
                    JOptionPane.showMessageDialog(this, "Modification réussie !");
                    chargerPaiement();
                    viderFormulaire();
                } else {
                    JOptionPane.showMessageDialog(this, "Erreur lors de la modification.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez un paiement à modifier !");
        }
    }
    
    private void supprimerPaiement() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            if (controller.supprimerPaiement(id)) {
                JOptionPane.showMessageDialog(this, "Paiement supprimé !");
                chargerPaiement();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la suppression.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez un paiement.");
        }
    }
    
    private void chargerPaiement() {
        tableModel.setRowCount(0);
        List<Paiement> liste = controller.getTousLesPaiements();
        for (Paiement e : liste) {
            tableModel.addRow(new Object[]{
                    e.getIdPaiement(),
                    e.getDatePaiement(), e.getMontant(),
                    e.getTypeFrais(), e.getIdEtudiant()
            });
        }
    }
    
    private void viderFormulaire() {
        txtDatePaiement.setText("");
        txtMontant.setText("");
        txtTypeFrais.setText("");
        txtIdEtudiant.setText("");
    }
    
    private void retourAccueil() {
        dispose();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PaiementView().setVisible(true));
    }
    
}
