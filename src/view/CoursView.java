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

import controller.CoursController;
import model.Cours;

public class CoursView extends JFrame {
    private CoursController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNomCours, txtCodeCours, txtIdClasse, txtIdEnseignant, txtRecherche;
    
    public CoursView() {
        controller = new CoursController();
        setTitle("Gestion des Matières");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // ===== PANEL FORMULAIRE =====
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Informations Matières"));
        
        txtNomCours = new JTextField();
        txtCodeCours = new JTextField();
        txtIdClasse = new JTextField();
        txtIdEnseignant = new JTextField();
        
        panelForm.add(new JLabel("Nom matière :"));
        panelForm.add(txtNomCours);
        panelForm.add(new JLabel("Code matière :"));
        panelForm.add(txtCodeCours);
        panelForm.add(new JLabel("ID classe :"));
        panelForm.add(txtIdClasse);
        panelForm.add(new JLabel("ID enseignant :"));
        panelForm.add(txtIdEnseignant);
        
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
                "ID", "Nom matière", "Code matière", "ID Classe", "ID Enseignant"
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
        btnAjouter.addActionListener((ActionEvent e) -> ajouterCours());
        btnModifier.addActionListener((ActionEvent e) -> modifierCours());
        btnSupprimer.addActionListener((ActionEvent e) -> supprimerCours());
        btnActualiser.addActionListener((ActionEvent e) -> chargerCours());
        btnRetour.addActionListener((ActionEvent e) -> retourAccueil());
        
        // Clic sur une ligne → remplir le formulaire
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtNomCours.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtCodeCours.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    txtIdClasse.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    txtIdEnseignant.setText(tableModel.getValueAt(selectedRow, 4).toString());
                }
            }
        });
        // Charger données au démarrage
        chargerCours();
    }
    
    private void ajouterCours() {
        try {
            if (txtNomCours.getText().isEmpty() || txtCodeCours.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nom du cours et Code du cours sont obligatoires !");
                return;
            }

            Cours crs = new Cours();
            crs.setNomCours(txtNomCours.getText());
            crs.setCodeCours(txtCodeCours.getText());
            crs.setIdClasse(Integer.parseInt(txtIdClasse.getText()));
            crs.setIdEnseignant(Integer.parseInt(txtIdEnseignant.getText()));

            if (controller.ajouterCours(crs)) {
                JOptionPane.showMessageDialog(this, "Cours ajouté avec succès !");
                chargerCours();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Données invalides : " + ex.getMessage());
        }
    }
    
    private void modifierCours() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                Cours crs = new Cours();
                crs.setIdCours(id);
                crs.setNomCours(txtNomCours.getText());
                crs.setCodeCours(txtCodeCours.getText());
                crs.setIdClasse(Integer.parseInt(txtIdClasse.getText()));
                crs.setIdEnseignant(Integer.parseInt(txtIdEnseignant.getText()));

                if (controller.modifierCours(crs)) {
                    JOptionPane.showMessageDialog(this, "Modification réussie !");
                    chargerCours();
                    viderFormulaire();
                } else {
                    JOptionPane.showMessageDialog(this, "Erreur lors de la modification.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez un cours à modifier !");
        }
    }
    
    private void supprimerCours() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            if (controller.supprimerCours(id)) {
                JOptionPane.showMessageDialog(this, "Cours supprimé !");
                chargerCours();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la suppression.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez un cours.");
        }
    }
    
    private void chargerCours() {
        tableModel.setRowCount(0);
        List<Cours> liste = controller.getTousLesCours();
        for (Cours e : liste) {
            tableModel.addRow(new Object[]{
                    e.getIdCours(), e.getNomCours(), e.getCodeCours(),e.getIdClasse(), e.getIdEnseignant()
            });
        }
    }
    
    private void viderFormulaire() {
        txtNomCours.setText("");
        txtCodeCours.setText("");
        txtIdEnseignant.setText("");
        txtIdClasse.setText("");
    }
    
    private void retourAccueil() {
        dispose();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CoursView().setVisible(true));
    }
}
