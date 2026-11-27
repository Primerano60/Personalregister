CREATE DATABASE personalregister;

CREATE USER 'labbuser'@'localhost'
    IDENTIFIED BY 'BYT-TILL-EGET-LÖSENORD';

GRANT CREATE, SELECT, INSERT, UPDATE, DELETE, REFERENCES ON personalregister.* TO 'labbuser'@'localhost';

USE personalregister;

CREATE TABLE avdelning
(
    id         INT AUTO_INCREMENT PRIMARY KEY,
    namn       VARCHAR(100) NOT NULL,
    kontorsort VARCHAR(100) NOT NULL
);

CREATE TABLE anstalld
(
    id                INT AUTO_INCREMENT PRIMARY KEY,
    fornamn           VARCHAR(100) NOT NULL,
    efternamn         VARCHAR(100) NOT NULL,
    epost             VARCHAR(100) NOT NULL UNIQUE,
    anstallningsdatum DATE         NOT NULL,
    avdelning_id      INT          NOT NULL,
    FOREIGN KEY (avdelning_id) REFERENCES avdelning (id)
);

CREATE TABLE passerkort
(
    id                    INT AUTO_INCREMENT PRIMARY KEY,
    kortnummer            VARCHAR(50) NOT NULL UNIQUE,
    utfardandedatum       DATE        NOT NULL,
    sista_giltighetsdatum DATE        NOT NULL,
    anstalld_id           INT         NOT NULL UNIQUE,
    FOREIGN KEY (anstalld_id) REFERENCES anstalld (id)
);

INSERT INTO avdelning (namn, kontorsort)
VALUES ('IT', 'Stockholm'),
       ('HR', 'Göteborg'),
       ('Ekonomi', 'Malmö');

INSERT INTO anstalld (fornamn, efternamn, epost, anstallningsdatum, avdelning_id)
VALUES ('Anna', 'Lind', 'anna@test.com', '2024-01-15', 1),
       ('Erik', 'Sten', 'erik@test.com', '2024-03-04', 1),
       ('Sara', 'Gård', 'sara@test.com', '2024-05-20', 2);

INSERT INTO passerkort (kortnummer, utfardandedatum, sista_giltighetsdatum, anstalld_id)
VALUES ('0123', '2024-01-05', '2027-01-15', 1);

SELECT anstalld.fornamn, anstalld.efternamn, avdelning.namn
FROM anstalld
         INNER JOIN avdelning ON anstalld.avdelning_id = avdelning.id;

SELECT avdelning.namn, anstalld.fornamn, anstalld.efternamn
FROM avdelning
         LEFT JOIN anstalld ON avdelning.id = anstalld.avdelning_id;






