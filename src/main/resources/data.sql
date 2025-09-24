INSERT INTO sections (id, name) VALUES (1,'2A'), (2,'2B'), (3,'1A');

INSERT INTO students (id, first_name, last_name, section_id) VALUES
                                                                 (1,'Alice','Dupont',1),
                                                                 (2,'Bob','Martin',2);

INSERT INTO parents (id, first_name, last_name, email, student_id) VALUES
    (1,'Jean','Dupont','jean.dupont@example.com',1);

INSERT INTO travels (id, title, description, price, start_date, end_date, section_id) VALUES
                                                                                          (1,'Sortie Musée','Visite du musée local',100.00,'2025-04-15','2025-04-15',1),
                                                                                          (2,'Voyage Ski','Séjour ski',350.00,'2025-02-10','2025-02-17',2);

INSERT INTO users (id, username, display_name, role, linked_student_id, linked_parent_id) VALUES
                                                                                              (1,'alice','Alice Dupont','STUDENT',1,NULL),
                                                                                              (2,'prof1','Mme LeProf','PROF',NULL,NULL),
                                                                                              (3,'admin','Administrateur','ADMIN',NULL,NULL),
                                                                                              (4,'jeandup','Jean Dupont','PARENT',NULL,1);
