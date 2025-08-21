USE school_db;

-- insertion données Classes --
INSERT INTO classes (nom_classe, niveau) VALUES ('Terminale A', 'Terminale'), ('Première S', 'Première'), ('Seconde C', 'Seconde');

-- insertion données ensignants --
INSERT INTO enseignants (nom, prenom, specialiste, telephone, email) VALUES ('Rakoto', 'Jean', 'Mathématiques', '0321234567', 'jean.rakoto@example.com'), ('Andria', 'Marie', 'Physique', '0349876543', 'marie.andria@example.com');

-- insertion données cours --
INSERT INTO cours (nom_cours, code_cours, id_classe, id_enseignant) VALUES ('Mathématiques', 'MAT101', 1, 1), ('Physique', 'PHY102', 1, 2);

-- insertion données etudiants --
INSERT INTO etudiants (nom, prenom, date_naissance, sexe, adresse, telephone, email, id_classe) VALUES ('Randria', 'Paul', '2004-05-12', 'M', 'Antananarivo', '0331122334', 'paul.randria@example.com', 1), ('Rakotobe', 'Sarah', '2005-03-08', 'F', 'Fianarantsoa', '0329988776', 'sarah.rakotobe@example.com', 1);

-- insertion données notes --
INSERT INTO notes (id_etudiant, id_cours, periode, note) VALUES (1, 1, 'Trimestre 1', 15.50), (1, 2, 'Trimestre 1', 14.00), (2, 1, 'Trimestre 1', 12.75);

-- insertion données absences --
INSERT INTO absences (id_etudiant, date_absence, motif) VALUES (1, '2024-01-10', 'Maladie'), (2, '2024-04-02', 'Voyage');

-- insertion données paiement --
INSERT INTO paiements (id_etudiant, date_paiement, montant, type_frais) VALUES (1, '2024-03-10', 150000, 'Inscription'), (2, '2024-01-15', 150000, 'Inscription');