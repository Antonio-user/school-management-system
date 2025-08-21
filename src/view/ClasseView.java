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

import model.Classe;
import controller.ClasseController;

public class ClasseView extends JFrame {
    
    private ClasseController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNomClasse, txtNiveau, txtRecherche;
    
    public ClasseView() {
        controller = new ClasseController();
        setTitle("Gestion des Classes");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // ===== PANEL FORMULAIRE =====
        JPanel panelForm = new JPanel(new GridLayout(2, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Informations Classes"));
        
        txtNomClasse = new JTextField();
        txtNiveau = new JTextField();
        
        panelForm.add(new JLabel("Nom Classe :"));
        panelForm.add(txtNomClasse);
        panelForm.add(new JLabel("Niveau :"));
        panelForm.add(txtNiveau);
        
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
                "ID", "Nom Classe", "Niveau"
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
        btnAjouter.addActionListener((ActionEvent e) -> ajouterClasse());
        btnModifier.addActionListener((ActionEvent e) -> modifierClasse());
        btnSupprimer.addActionListener((ActionEvent e) -> supprimerClasse());
        btnActualiser.addActionListener((ActionEvent e) -> chargerClasse());
        btnRetour.addActionListener((ActionEvent e) -> retourAccueil());
        
        // Clic sur une ligne → remplir le formulaire
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtNomClasse.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtNiveau.setText(tableModel.getValueAt(selectedRow, 2).toString());
                }
            }
        });
        
        // Charger données au démarrage
        chargerClasse();
    }
    
    private void ajouterClasse() {
        try {
            if (txtNomClasse.getText().isEmpty() || txtNiveau.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nom et niveau sont obligatoires !");
                return;
            }

            Classe classes = new Classe();
            classes.setNomClasse(txtNomClasse.getText());
            classes.setNiveau(txtNiveau.getText());

            if (controller.ajouterClasse(classes)) {
                JOptionPane.showMessageDialog(this, "Classe ajoutée avec succès !");
                chargerClasse();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Données invalides : " + ex.getMessage());
        }
    }
    
    private void modifierClasse() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                Classe classes = new Classe();
                classes.setIdClasse(id);
                classes.setNomClasse(txtNomClasse.getText());
                classes.setNiveau(txtNiveau.getText());

                if (controller.modifierClasse(classes)) {
                    JOptionPane.showMessageDialog(this, "Modification réussie !");
                    chargerClasse();
                    viderFormulaire();
                } else {
                    JOptionPane.showMessageDialog(this, "Erreur lors de la modification.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez une classe à modifier !");
        }
    }
    
    private void supprimerClasse() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            if (controller.supprimerClasse(id)) {
                JOptionPane.showMessageDialog(this, "Classe supprimée !");
                chargerClasse();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la suppression.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez une classe.");
        }
    }
    
    private void chargerClasse() {
        tableModel.setRowCount(0);
        List<Classe> liste = controller.getTousLesClasses();
        for (Classe e : liste) {
            tableModel.addRow(new Object[]{
                    e.getIdClasse(), e.getNomClasse(), e.getNiveau()
            });
        }
    }
    
    private void viderFormulaire() {
        txtNomClasse.setText("");
        txtNiveau.setText("");
    }
    
    private void retourAccueil() {
        dispose();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClasseView().setVisible(true));
    }
    
}
