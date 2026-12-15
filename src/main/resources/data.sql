INSERT INTO trainer (name, city)
VALUES ('Lucy', 'Pallet Town');
INSERT INTO trainer (name, city)
VALUES ('Matthew', 'Cerulean City');
INSERT INTO trainer (name, city)
VALUES ('Sarah', 'Pewter City');
INSERT INTO trainer (name, city)
VALUES ('Hugo', 'Celadon City');

INSERT INTO pokemon (species, nickname, level, capture_date, trainer_id)
VALUES ('pikachu', 'Spark', 25, '2026-09-15', 1);
INSERT INTO pokemon (species, nickname, level, capture_date, trainer_id)
VALUES ('bulbasaur', NULL, 12, '2026-09-20', 1);
INSERT INTO pokemon (species, nickname, level, capture_date, trainer_id)
VALUES ('charmander', 'Ember', 18, '2026-10-02', 1);
INSERT INTO pokemon (species, nickname, level, capture_date, trainer_id)
VALUES ('squirtle', 'Bubbles', 22, '2026-09-18', 2);
INSERT INTO pokemon (species, nickname, level, capture_date, trainer_id)
VALUES ('psyduck', NULL, 15, '2026-10-10', 2);
INSERT INTO pokemon (species, nickname, level, capture_date, trainer_id)
VALUES ('geodude', 'Rock', 20, '2026-09-25', 3);
INSERT INTO pokemon (species, nickname, level, capture_date, trainer_id)
VALUES ('onix', NULL, 30, '2026-11-03', 3);

INSERT INTO role (name) VALUES ('ADMIN');
INSERT INTO role (name) VALUES ('USER');

-- Password for all users: 1234 (encrypted with BCrypt)
INSERT INTO app_user (username, password, active) VALUES ('admin', '$2a$10$yDIgCIVCfk9/PHoHmNNEDeYDSXql0VTJFjktLD2y9sfoeIf8OWDj.', TRUE);
INSERT INTO app_user (username, password, active) VALUES ('lucia', '$2a$10$0xgT51Zd9YLkfscuYXNzzOOPCVK5sXr/jxCyAYUswWUsbm/jdnAnO', TRUE);
INSERT INTO app_user (username, password, active) VALUES ('mateo', '$2a$10$uVbra4G9YqE3ps2olcsqNeqnE7UsVDONcKVFuJg.z7RXD6butbt6i', TRUE);
INSERT INTO app_user (username, password, active) VALUES ('hugo', '$2a$10$pvV5FaKUBTFlq7LAJDr4d.E/Glf5hriGEJfgoBQf1LxcmBkr1dgLS', FALSE);

-- admin has both roles; the rest, only USER
INSERT INTO user_role (user_id, role_id) VALUES (1, 1);
INSERT INTO user_role (user_id, role_id) VALUES (1, 2);
INSERT INTO user_role (user_id, role_id) VALUES (2, 2);
INSERT INTO user_role (user_id, role_id) VALUES (3, 2);
INSERT INTO user_role (user_id, role_id) VALUES (4, 2);