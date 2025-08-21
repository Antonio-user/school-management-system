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

import model.Note;
import controller.NoteController;

public class NoteView extends JFrame {
    
    private NoteController controller;
    private JTextField txtPeriode, txtNote, txtIdCours, txtIdEtudiant, txtRecherche;
    private JTable table;
    private DefaultTableModel tableModel;
    
    public NoteView() {
        controller = new NoteController();
        setTitle("Gestion des Notes");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // ===== PANEL FORMULAIRE =====
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Informations Notes"));
        
        txtPeriode = new JTextField();
        txtNote = new JTextField();
        txtIdCours = new JTextField();
        txtIdEtudiant = new JTextField();
        
        panelForm.add(new JLabel("Période d'examen :"));
        panelForm.add(txtPeriode);
        panelForm.add(new JLabel("Note d'examen :"));
        panelForm.add(txtNote);
        panelForm.add(new JLabel("ID Etudiant :"));
        panelForm.add(txtIdEtudiant);
        panelForm.add(new JLabel("ID Cours :"));
        panelForm.add(txtIdCours);
        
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
                "ID", "Période d'examen", "Note", 
                "ID Etudiant", "ID Cours"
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
        btnAjouter.addActionListener((ActionEvent e) -> ajouterNote());
        btnModifier.addActionListener((ActionEvent e) -> modifierNote());
        btnSupprimer.addActionListener((ActionEvent e) -> supprimerNote());
        btnActualiser.addActionListener((ActionEvent e) -> chargerNote());
        btnRetour.addActionListener((ActionEvent e) -> retourAccueil());
        
        // Clic sur une ligne → remplir le formulaire
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtPeriode.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtNote.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    txtIdEtudiant.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    txtIdCours.setText(tableModel.getValueAt(selectedRow, 4).toString());
                }
            }
        });
        
        // Charger données au démarrage
        chargerNote();
    }
    
    private void ajouterNote() {
        try {
            if (txtPeriode.getText().isEmpty() || txtNote.getText().isEmpty() || txtIdEtudiant.getText().isEmpty()
                     || txtIdCours.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Période, Note, ID Cours et Etudiant sont obligatoires !");
                return;
            }

            Note notes = new Note();
            notes.setPeriode(txtPeriode.getText());
            notes.setNote(Double.parseDouble(txtNote.getText()));
            notes.setIdEtudiant(Integer.parseInt(txtIdEtudiant.getText()));
            notes.setIdCours(Integer.parseInt(txtIdCours.getText()));

            if (controller.ajouterNote(notes)) {
                JOptionPane.showMessageDialog(this, "Note ajouté avec succès !");
                chargerNote();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Données invalides : " + ex.getMessage());
        }
    }
    
    private void modifierNote() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                Note notes = new Note();
                notes.setIdNote(id);
                notes.setPeriode(txtPeriode.getText());
                notes.setNote(Double.parseDouble(txtNote.getText()));
                notes.setIdEtudiant(Integer.parseInt(txtIdEtudiant.getText()));
                notes.setIdCours(Integer.parseInt(txtIdCours.getText()));

                if (controller.modifierNote(notes)) {
                    JOptionPane.showMessageDialog(this, "Modification réussie !");
                    chargerNote();
                    viderFormulaire();
                } else {
                    JOptionPane.showMessageDialog(this, "Erreur lors de la modification.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez une note à modifier !");
        }
    }
    
    private void supprimerNote() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            if (controller.supprimerNote(id)) {
                JOptionPane.showMessageDialog(this, "Note supprimé !");
                chargerNote();
                viderFormulaire();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la suppression.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez une note.");
        }
    }
    
    private void chargerNote() {
        tableModel.setRowCount(0);
        List<Note> liste = controller.getTousLesNotes();
        for (Note e : liste) {
            tableModel.addRow(new Object[]{
                    e.getIdNote(),
                    e.getPeriode(), e.getNote(),
                    e.getIdEtudiant(), e.getIdCours()
            });
        }
    }
    
    private void viderFormulaire() {
        txtNote.setText("");
        txtPeriode.setText("");
        txtIdCours.setText("");
        txtIdEtudiant.setText("");
    }
    
    private void retourAccueil() {
        dispose();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NoteView().setVisible(true));
    }
    
}
