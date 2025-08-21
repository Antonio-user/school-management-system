CREATE DATABASE IF NOT EXISTS school_db;

USE school_db;

-- Table users ---
CREATE TABLE users (
    id_user INT AUTO_INCREMENT PRIMARY KEY, 
    username VARCHAR(50) UNIQUE NOT NULL, 
    password VARCHAR(255) NOT NULL, 
    role ENUM('Directeur(trice)', 'Enseignant(e)', 'Etudiant(e)', 'Surveillant(e)') DEFAULT 'Directeur(trice)'
);

-- Table classe --
CREATE TABLE classes (
    id_classe INT AUTO_INCREMENT PRIMARY KEY,
    nom_classe VARCHAR(50) NOT NULL,
    niveau VARCHAR(50) NOT NULL
);

-- Table étudiants --
CREATE TABLE etudiants (
    id_etudiant INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    date_naissance DATE NOT NULL,
    sexe ENUM('M', 'F') NOT NULL,
    adresse VARCHAR(150) NOT NULL,
    telephone VARCHAR(20),
    email VARCHAR(100) UNIQUE,
    photo LONGBLOB,
    id_classe INT,
    FOREIGN KEY (id_classe) REFERENCES classes(id_classe) ON DELETE SET NULL
);

-- Table enseignants --
CREATE TABLE enseignants (
    id_enseignant INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    specialite VARCHAR(100),
    telephone VARCHAR(20) NOT NULL,
    email VARCHAR(100) UNIQUE
);

-- Table cours --
CREATE TABLE cours (
    id_cours INT AUTO_INCREMENT PRIMARY KEY,
    nom_cours VARCHAR(100) NOT NULL,
    code_cours VARCHAR(20) UNIQUE NOT NULL,
    id_classe INT,
    id_enseignant INT,
    FOREIGN KEY (id_classe) REFERENCES classes(id_classe) ON DELETE CASCADE,
    FOREIGN KEY (id_enseignant) REFERENCES enseignants(id_enseignant) ON DELETE SET NULL
);

-- Tables note --
CREATE TABLE notes (
    id_note INT AUTO_INCREMENT PRIMARY KEY,
    id_etudiant INT,
    id_cours INT,
    periode VARCHAR(20),
    note DECIMAL(5,2),
    FOREIGN KEY (id_etudiant) REFERENCES etudiants(id_etudiant) ON DELETE CASCADE,
    FOREIGN KEY (id_cours) REFERENCES cours(id_cours) ON DELETE CASCADE
);

-- Table absences --
CREATE TABLE absences (
    id_absence INT AUTO_INCREMENT PRIMARY KEY,
    id_etudiant INT,
    date_absence DATE,
    motif VARCHAR(150),
    FOREIGN KEY (id_etudiant) REFERENCES etudiants(id_etudiant) ON DELETE CASCADE
);

-- Table paiements --
CREATE TABLE paiements (
    id_paiement INT AUTO_INCREMENT PRIMARY KEY,
    id_etudiant INT,
    date_paiement DATE,
    montant DECIMAL(10,2),
    type_frais VARCHAR(50),
    FOREIGN KEY (id_etudiant) REFERENCES etudiants(id_etudiant) ON DELETE CASCADE
);