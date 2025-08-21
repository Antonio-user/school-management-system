package view;

import controller.EtudiantController;
import model.Etudiant;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;

public class EtudiantView extends JFrame {

    private EtudiantController controller;
    private JTextField txtNom, txtPrenom, txtDateNaissance, txtSexe, txtAdresse, txtTelephone, txtEmail, txtIdClasse, txtRecherche;
    private JTable table;
    private DefaultTableModel tableModel;

    public EtudiantView() {
        controller = new EtudiantController();
        setTitle("Gestion des Étudiants");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ===== PANEL FORMULAIRE =====
        JPanel panelForm = new JPanel(new GridLayout(8, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Informations Étudiant"));

        txtNom = new JTextField();
        txtPrenom = new JTextField();
        txtDateNaissance = new JTextField();
        txtSexe = new JTextField();
        txtAdresse = new JTextField();
        txtTelephone = new JTextField();
        txtEmail = new JTextField();
        txtIdClasse = new JTextField();

        panelForm.add(new JLabel("Nom :"));
        panelForm.add(txtNom);
        panelForm.add(new JLabel("Prénom :"));
        panelForm.add(txtPrenom);
        panelForm.add(new JLabel("Date Naissance (yyyy-mm-dd) :"));
        panelForm.add(txtDateNaissance);
        panelForm.add(new JLabel("Sexe (M/F) :"));
        panelForm.add(txtSexe);
        panelForm.add(new JLabel("Adresse :"));
        panelForm.add(txtAdresse);
        panelForm.add(new JLabel("Téléphone :"));
        panelForm.add(txtTelephone);
        panelForm.add(new JLabel("Email :"));
        panelForm.add(txtEmail);
        panelForm.add(new JLabel("ID Classe :"));
        panelForm.add(txtIdClasse);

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
                "ID", "Nom", "Prénom", "Naissance", "Sexe",
                "Adresse", "Téléphone", "Email", "ID Classe"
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
        btnAjouter.addActionListener((ActionEvent e) -> ajouterEtudiant());
        btnModifier.addActionListener((ActionEvent e) -> modifierEtudiant());
        btnSupprimer.addActionListener((ActionEvent e) -> supprimerEtudiant());
        btnActualiser.addActionListener((ActionEvent e) -> chargerEtudiants());
        btnRetour.addActionListener((ActionEvent e) -> retourAccueil());

        // Clic sur une ligne → remplir le formulaire
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtNom.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtPrenom.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    txtDateNaissance.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    txtSexe.setText(tableModel.getValueAt(selectedRow, 4).toString());
                    txtAdresse.setText(tableModel.getValueAt(selectedRow, 5).toString());
                    txtTelephone.setText(tableModel.getValueAt(selectedRow, 6).toString());
                    txtEmail.setText(tableModel.getValueAt(selectedRow, 7).toString());
                    txtIdClasse.setText(tableModel.getValueAt(selectedRow, 8).toString());
                }
            }
        });

        // Charger données au démarrage
        chargerEtudiants();
    }

    private void ajouterEtudiant() {
        try {
            if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nom et prénom sont obligatoires !");
                return;
            }

            Etudiant etu = new Etudiant();
            etu.setNom(txtNom.getText());
            etu.setPrenom(txtPrenom.getText());
            etu.setDateNaissance(java.sql.Date.valueOf(txtDateNaissance.getText()));
            etu.setSexe(txtSexe.getText().charAt(0));
            etu.setAdresse(txtAdresse.getText());
            etu.setTelephone(txtTelephone.getText());
            etu.setEmail(txtEmail.getText());
            etu.setIdClasse(Integer.parseInt(txtIdClasse.getText()));

            if (controller.ajouterEtudiant(etu)) {
                JOptionPane.showMessageDialog(this, "Étudiant ajouté avec succès !");
                chargerEtudiants();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Données invalides : " + ex.getMessage());
        }
    }

    private void modifierEtudiant() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                Etudiant etu = new Etudiant();
                etu.setIdEtudiant(id);
                etu.setNom(txtNom.getText());
                etu.setPrenom(txtPrenom.getText());
                etu.setDateNaissance(java.sql.Date.valueOf(txtDateNaissance.getText()));
                etu.setSexe(txtSexe.getText().charAt(0));
                etu.setAdresse(txtAdresse.getText());
                etu.setTelephone(txtTelephone.getText());
                etu.setEmail(txtEmail.getText());
                etu.setIdClasse(Integer.parseInt(txtIdClasse.getText()));

                if (controller.modifierEtudiant(etu)) {
                    JOptionPane.showMessageDialog(this, "Modification réussie !");
                    chargerEtudiants();
                    viderFormulaire();
                } else {
                    JOptionPane.showMessageDialog(this, "Erreur lors de la modification.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez un étudiant à modifier !");
        }
    }

    private void supprimerEtudiant() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            if (controller.supprimerEtudiant(id)) {
                JOptionPane.showMessageDialog(this, "Étudiant supprimé !");
                chargerEtudiants();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la suppression.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez un étudiant.");
        }
    }

    private void chargerEtudiants() {
        tableModel.setRowCount(0);
        List<Etudiant> liste = controller.getTousLesEtudiants();
        for (Etudiant e : liste) {
            tableModel.addRow(new Object[]{
                    e.getIdEtudiant(), e.getNom(), e.getPrenom(),
                    e.getDateNaissance(), e.getSexe(), e.getAdresse(),
                    e.getTelephone(), e.getEmail(), e.getIdClasse()
            });
        }
    }

    private void viderFormulaire() {
        txtNom.setText("");
        txtPrenom.setText("");
        txtDateNaissance.setText("");
        txtSexe.setText("");
        txtAdresse.setText("");
        txtTelephone.setText("");
        txtEmail.setText("");
        txtIdClasse.setText("");
    }
    
    private void retourAccueil() {
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EtudiantView().setVisible(true));
    }
}
