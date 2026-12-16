create database medical;
use medical;

create table patient (
    id INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
    nom VARCHAR(30) NOT NULL,
    prenom VARCHAR(10),
    naissance_date date NOT NULL,
    naissance_lieu VARCHAR(50) NOT NULL,
    genre enum('F', 'M') NOT NULL,
    contact int,
    cin int,
    adresse VARCHAR(50) NOT NULL
);

select id from patient where nom = "k jn jh" and prenom = "j kjnk" and naissance_date = "2026-11-20" and naissance_lieu = "bbrtr" and genre = "M" and contact = 8765 and cin = 98765 and adresse = "kdjgnie"


create table medecin (
    id INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
    nom VARCHAR(30) NOT NULL,
    prenom VARCHAR(10),
    naissance_date date NOT NULL,
    naissance_lieu VARCHAR(50) NOT NULL,
    genre enum('F', 'M') NOT NULL
);

create table specialites (
    id INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
    libelle VARCHAR(30) NOT NULL
);

create table medecin_specialite (
    id INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
    id_medecin INT NOT NULL,
    id_specialite INT NOT NULL,
    FOREIGN KEY (id_medecin) REFERENCES medecin(id),
    FOREIGN KEY (id_specialite) REFERENCES specialites(id)
);

INSERT INTO specialites (libelle) VALUES
('Médecine générale'),
('Cardiologie'),
('Pédiatrie'),
('Gynécologie'),
('Dermatologie'),
('Ophtalmologie'),
('ORL'),
('Neurologie'),
('Orthopédie'),
('Radiologie'),
('Psychiatrie'),
('Urologie'),
('Gastro-entérologie'),
('Pneumologie'),
('Endocrinologie'),
('Dentisterie');

select s.id, s.libelle
from specialites s
join medecin_specialite ms on ms.id_specialite = s.id;

select m.id, m.nom, m.prenom, m.genre, s.libelle
from medecin m
join medecin_specialite ms on m.id = ms.id_medecin
join specialites s on s.id = ms.id_specialite
where m.nom = 'son' and ms.id_specialite in(1 , 2);

create table etablissement_medical(
    id INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(50) NOT NULL
);

create table consultations(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_medecin INT,
    id_patient INT,
    id_etablissement INT,
    date date,
    poids double,
    temperature decimal(5, 2),
    tension_systol decimal(5, 2),
    tension_actol decimal(5, 2),
    bat_coeur INT,
    diagnostic TEXT,
    symptome TEXT,
    FOREIGN KEY (id_medecin) REFERENCES medecin(id),
    FOREIGN KEY (id_patient) REFERENCES patient(id),
    FOREIGN KEY (id_etablissement) REFERENCES etablissement_medical(id)
);

INSERT INTO etablissement_medical (libelle) VALUES
('Hôpital Joseph Ravoahangy Andrianavalona'),
('Centre Hospitalier Universitaire de Toamasina'),
('Clinique Les Orchidées'),
('Centre de Santé de Base Analakely'),
('Polyclinique d''Ilafy');


INSERT INTO patient (nom, prenom, naissance_date, naissance_lieu, genre, contact, cin, adresse) VALUES
('Randria',   'Hery',   '1990-05-14', 'Antananarivo', 'M', 341234567, 123456789, 'Analakely'),
('Rabe',      'Lalao',  '1985-09-30', 'Mahajanga',    'F', 331234568, 123456790, 'Ankadifotsy'),
('Razafy',    'Tojo',   '2001-01-18', 'Toliara',      'M', 321234569, 123456791, 'Ivandry'),
('Ravelo',    'Mialy',  '1968-12-05', 'Antsirabe',    'F', 341234570, 123456792, 'Tanjombato'),
('Andrianja', 'Fano',   '2015-06-22', 'Antananarivo', 'M', NULL,      NULL,      'Ambohimanarina');

INSERT INTO consultations
(id_medecin, id_patient, id_etablissement, date, poids, temperature, tension_systol, tension_actol, bat_coeur, diagnostic, symptome) VALUES
(1, 8, 1, '2026-11-03', 72.5, 36.60, 120.0, 80.0, 72, 'Hypertension légère', 'Maux de tête, vertiges'),
(1, 9, 1, '2026-11-05', 58.0, 38.20, 110.0, 70.0, 88, 'Grippe saisonnière',   'Fièvre, courbatures, toux'),
(2, 10, 3, '2026-11-10', 80.3, 36.80, 125.0, 82.0, 76, 'Gastrite',            'Douleurs abdominales, nausées'),
(2, 11, 2, '2026-11-12', 65.2, 37.00, 140.0, 90.0, 80, 'Hypertension',        'Fatigue, essoufflement'),
(3, 12, 4, '2026-11-18', 24.5, 39.00, 100.0, 60.0, 98, 'Angine',              'Mal de gorge, fièvre élevée'),
(3, 8, 5, '2026-11-25', 71.8, 36.50, 118.0, 78.0, 70, 'Contrôle, RAS',       NULL),
(1, 10, 1, '2026-12-01', 79.9, 36.70, 122.0, 81.0, 74, 'Suivi gastrite',      'Amélioration, douleurs rares'),
(2, 11, 3, '2026-12-04', 57.5, 36.90, 108.0, 68.0, 78, 'Guérison grippe',     NULL);

INSERT INTO medecin (nom, prenom, naissance_date, naissance_lieu, genre) VALUES
('Rakotomalala',   'Jean',     '1975-03-12', 'Antananarivo', 'M'),
('Randrianarisoa', 'Hery',     '1982-07-25', 'Fianarantsoa', 'M'),
('Rasoanaivo',     'Fara',     '1988-11-04', 'Toamasina',    'F'),
('Razafindrakoto', 'Lalao',    '1979-01-30', 'Mahajanga',    'F'),
('Rabemananjara',  'Mamy',     '1985-05-18', 'Antsirabe',    'M'),
('Ravelonjatovo',  'Voahangy', '1990-09-09', 'Toliara',      'F'),
('Ramanantsoa',    'Andry',    '1972-12-21', 'Antsiranana',  'M'),
('Rakotondrabe',   'Nirina',   '1987-04-02', 'Ambositra',    'F'),
('Randriamihaja',  'Haingo',   '1993-06-14', 'Morondava',    'F'),
('Andriamanana',   'Tojo',     '1980-08-27', 'Taolagnaro',   'M');