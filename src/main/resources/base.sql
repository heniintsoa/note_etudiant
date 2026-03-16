-- Création de la base de données
CREATE DATABASE notes_db;

-- Connexion à la base de données
\c notes_db;

-- Table Etudiant
CREATE TABLE etudiant (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

INSERT INTO etudiant (name) VALUES 
    ('Candidat1'),
    ('Candidat2'),
    ('Candidat3');

-- Table Professeur
CREATE TABLE professeur (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

INSERT INTO professeur (name) VALUES 
    ('Correcteur1'),
    ('Correcteur2'),
    ('Correcteur3');

-- Table Matiere
CREATE TABLE matiere (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

INSERT INTO matiere (name) VALUES 
    ('JAVA'),
    ('PHP'),
    ('PYTHON');

-- Table Resolution (avec contrainte CHECK pour les valeurs autorisées)
CREATE TABLE resolution (
    id SERIAL PRIMARY KEY,
    ref VARCHAR(10) NOT NULL CHECK (ref IN ('Petit', 'Grand', 'Moyenne'))
);

-- Insertion des données de référence
INSERT INTO resolution (ref) VALUES 
    ('Petit'),
    ('Grand'),
    ('Moyenne');

-- Table Comparateur (avec contrainte CHECK pour les valeurs autorisées)
CREATE TABLE comparateur (
    id SERIAL PRIMARY KEY,
    ref VARCHAR(2) NOT NULL CHECK (ref IN ('<', '>', '<=', '>='))
);

INSERT INTO comparateur (ref) VALUES 
    ('<'),  -- inférieur à
    ('>'),  -- supérieur à
    ('<='),  -- inférieur ou égal à
    ('>=');  -- supérieur ou égal à

-- Table Notes
CREATE TABLE notes (
    id SERIAL PRIMARY KEY,
    etudiant_id INT NOT NULL,
    professeur_id INT NOT NULL,
    matiere_id INT NOT NULL,
    valeur DECIMAL(5,2) NOT NULL CHECK (valeur >= 0 AND valeur <= 20),
    FOREIGN KEY (etudiant_id) REFERENCES etudiant(id) ON DELETE CASCADE,
    FOREIGN KEY (professeur_id) REFERENCES professeur(id) ON DELETE CASCADE,
    FOREIGN KEY (matiere_id) REFERENCES matiere(id) ON DELETE CASCADE
);

-- Exemples de notes
INSERT INTO notes (matiere_id, etudiant_id, professeur_id, valeur) VALUES 
    (1, 1, 1, 15.0),
    (1, 1, 2, 10.0),
    (1, 1, 3, 12.0),
    (1, 2, 1, 9.0),
    (1, 2, 2, 8.0),
    (1, 2, 3, 11.0),

    (2, 1, 1, 10.0),
    (2, 1, 2, 10.0),
    (2, 2, 1, 13.0),
    (2, 2, 2, 11.0);
    -- (3, 3, 1, 14.5),
    -- (3, 3, 2, 13.0);

-- Table Parametre
CREATE TABLE parametre (
    id SERIAL PRIMARY KEY,
    matiere_id INT NOT NULL, -- Une seule configuration par matière
    comparateur_id INT NOT NULL,
    resolution_id INT NOT NULL,
    seuil DECIMAL(5,2) NOT NULL CHECK (seuil >= 0 AND seuil <= 20),
    FOREIGN KEY (matiere_id) REFERENCES matiere(id) ON DELETE CASCADE,
    FOREIGN KEY (comparateur_id) REFERENCES comparateur(id) ON DELETE CASCADE,
    FOREIGN KEY (resolution_id) REFERENCES resolution(id) ON DELETE CASCADE
);

-- Création des index pour améliorer les performances
CREATE INDEX idx_notes_etudiant ON notes(etudiant_id);
CREATE INDEX idx_notes_professeur ON notes(professeur_id);
CREATE INDEX idx_notes_matiere ON notes(matiere_id);
CREATE INDEX idx_parametre_matiere ON parametre(matiere_id);

-- Configuration des paramètres pour chaque matière
INSERT INTO parametre (matiere_id, comparateur_id, resolution_id, seuil) VALUES 
    (1, 1, 1, 7.0), 
    (1, 4, 3, 7.0),  
    (2, 3, 1, 2.0),
    (2, 2, 2, 2.0);
    
    -- ('<'),  -- inférieur à
    -- ('>'),  -- supérieur à
    -- ('<='),  -- inférieur ou égal à
    -- ('>=');  -- supérieur ou égal à

    -- ('Petit'),
    -- ('Grand'),
    -- ('Moyenne');

-- 1. Voir toutes les notes avec les détails
SELECT 
    e.name AS etudiant,
    p.name AS professeur,
    m.name AS matiere,
    n.valeur
FROM notes n
JOIN etudiant e ON n.etudiant_id = e.id
JOIN professeur p ON n.professeur_id = p.id
JOIN matiere m ON n.matiere_id = m.id;

-- 2. Voir la configuration des paramètres par matière
SELECT 
    m.name AS matiere,
    c.ref AS comparateur,
    r.ref AS resolution,
    p.seuil
FROM parametre p
JOIN matiere m ON p.matiere_id = m.id
JOIN comparateur c ON p.comparateur_id = c.id
JOIN resolution r ON p.resolution_id = r.id;

-- 3. Moyenne des notes par étudiant
SELECT 
    e.name AS etudiant,
    ROUND(AVG(n.valeur), 2) AS moyenne
FROM notes n
JOIN etudiant e ON n.etudiant_id = e.id
GROUP BY e.id, e.name
ORDER BY moyenne DESC;

-- 4. Notes par matière avec professeur
SELECT 
    m.name AS matiere,
    p.name AS professeur,
    COUNT(n.id) AS nombre_notes,
    ROUND(AVG(n.valeur), 2) AS moyenne
FROM notes n
JOIN matiere m ON n.matiere_id = m.id
JOIN professeur p ON n.professeur_id = p.id
GROUP BY m.name, p.name
ORDER BY m.name;