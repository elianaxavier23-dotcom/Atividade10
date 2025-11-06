INSERT INTO curso (id, nome) VALUES (1, 'Ciência da Computação'), (2, 'Matemática');

INSERT INTO professor (id, nome) VALUES (1, 'Ana Silva'), (2, 'João Souza');

INSERT INTO estudante (id, nome, matricula) VALUES
(1,'Aluno 1','M001'),(2,'Aluno 2','M002'),(3,'Aluno 3','M003'),(4,'Aluno 4','M004'),
(5,'Aluno 5','M005'),(6,'Aluno 6','M006'),(7,'Aluno 7','M007'),(8,'Aluno 8','M008'),
(9,'Aluno 9','M009'),(10,'Aluno 10','M010');

INSERT INTO turma (id, nome, curso_id, professor_id) VALUES (1,'Turma A',1,1),(2,'Turma B',2,2);

INSERT INTO turma_estudante (turma_id, estudante_id)
VALUES (1,1),(1,2),(1,3),(1,4),(1,5),(2,6),(2,7),(2,8),(2,9),(2,10);

-- Users
INSERT INTO users (id, username, password) VALUES
(1, 'admin', '$2b$12$i5zVTfOj8WOs0LmxlLNmr.ALl89TJTcpPiwfFrVJAcsuaQQh4Jd5G'),
(2, 'user', '$2b$12$i5zVTfOj8WOs0LmxlLNmr.ALl89TJTcpPiwfFrVJAcsuaQQh4Jd5G');

INSERT INTO user_roles (user_id, role) VALUES (1,'ROLE_ADMIN'),(2,'ROLE_USER');
