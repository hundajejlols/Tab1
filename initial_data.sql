CREATE TABLE users (
                       id INT PRIMARY KEY,
                       imie VARCHAR(50) NOT NULL
);

CREATE TABLE flowers (
                         id INT PRIMARY KEY,
                         nazwa VARCHAR(100) NOT NULL,
                         user_id INT,
                         CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);

INSERT INTO users (id, imie) VALUES
                                 (1, 'Jan'),
                                 (2, 'Anna');

INSERT INTO flowers (id, nazwa, user_id) VALUES
                                             (1, 'Róża', 1),
                                             (2, 'Tulipan', 1),
                                             (3, 'Storczyk', 2),
                                             (4, 'Monstera', 2),
                                             (5, 'Bez', NULL);