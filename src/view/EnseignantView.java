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

import controller.EnseignantController;
import model.Enseignant;

public class EnseignantView extends JFrame {
    private EnseignantController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNom, txtPrenom, txtSpecialite, txtTelephone, txtEmail, txtRecherche;
    
    public EnseignantView() {
        controller = new EnseignantController();
        setTitle("Gestion des Enseignants");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // ===== PANEL FORMULAIRE =====
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Informations Enseignant"));
        
        txtNom = new JTextField();
        txtPrenom = new JTextField();
        txtSpecialite = new JTextField();
        txtTelephone = new JTextField();
        txtEmail = new JTextField();
        
        panelForm.add(new JLabel("Nom :"));
        panelForm.add(txtNom);
        panelForm.add(new JLabel("Prénom :"));
        panelForm.add(txtPrenom);
        panelForm.add(new JLabel("Spécialité : "));
        panelForm.add(txtSpecialite);
        panelForm.add(new JLabel("Téléphone : "));
        panelForm.add(txtTelephone);
        panelForm.add(new JLabel("Email : "));
        panelForm.add(txtEmail);
        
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
                "ID", "Nom", "Prénom", "Spécialité", "Téléphone", "Email"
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
        btnAjouter.addActionListener((ActionEvent e) -> ajouterEnseignant());
        btnModifier.addActionListener((ActionEvent e) -> modifierEnseignant());
        btnSupprimer.addActionListener((ActionEvent e) -> supprimerEnseignant());
        btnActualiser.addActionListener((ActionEvent e) -> chargerEnseignants());
        btnRetour.addActionListener((ActionEvent e) -> retourAccueil());
        
        // Clic sur une ligne → remplir le formulaire
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtNom.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtPrenom.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    txtSpecialite.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    txtTelephone.setText(tableModel.getValueAt(selectedRow, 4).toString());
                    txtEmail.setText(tableModel.getValueAt(selectedRow, 5).toString());
                }
            }
        });
        
        // Charger données au démarrage
        chargerEnseignants();
    }
    
    private void ajouterEnseignant() {
        try {
            if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nom et prénom sont obligatoires !");
                return;
            }

            Enseignant ens = new Enseignant();
            ens.setNom(txtNom.getText());
            ens.setPrenom(txtPrenom.getText());
            ens.setSpecialite(txtSpecialite.getText());
            ens.setTelephone(txtTelephone.getText());
            ens.setEmail(txtEmail.getText());

            if (controller.ajouterEnseignant(ens)) {
                JOptionPane.showMessageDialog(this, "Enseignant ajouté avec succès !");
                chargerEnseignants();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Données invalides : " + ex.getMessage());
        }
    }
    
    private void modifierEnseignant() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                Enseignant ens = new Enseignant();
                ens.setIdEnseignant(id);
                ens.setNom(txtNom.getText());
                ens.setPrenom(txtPrenom.getText());
                ens.setSpecialite(txtSpecialite.getText());
                ens.setTelephone(txtTelephone.getText());
                ens.setEmail(txtEmail.getText());

                if (controller.modifierEnseignant(ens)) {
                    JOptionPane.showMessageDialog(this, "Modification réussie !");
                    chargerEnseignants();
                    viderFormulaire();
                } else {
                    JOptionPane.showMessageDialog(this, "Erreur lors de la modification.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez un enseignant à modifier !");
        }
    }
    
    private void supprimerEnseignant() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            if (controller.supprimerEnseignant(id)) {
                JOptionPane.showMessageDialog(this, "Enseignant supprimé !");
                chargerEnseignants();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la suppression.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez un enseignant.");
        }
    }
    
    private void chargerEnseignants() {
        tableModel.setRowCount(0);
        List<Enseignant> liste = controller.getTousLesEnseignants();
        for (Enseignant e : liste) {
            tableModel.addRow(new Object[]{
                    e.getIdEnseignant(), e.getNom(), e.getPrenom(),
                    e.getSpecialite(),
                    e.getTelephone(), e.getEmail()
            });
        }
    }
    
    private void viderFormulaire() {
        txtNom.setText("");
        txtPrenom.setText("");
        txtSpecialite.setText("");
        txtTelephone.setText("");
        txtEmail.setText("");
    }
    
    private void retourAccueil() {
        dispose();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EnseignantView().setVisible(true));
    }
}
