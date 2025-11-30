INSERT INTO department (id, name) VALUES (100, 'Desarrollo');
INSERT INTO department (id, name) VALUES (200, 'Recursos Humanos');

INSERT INTO employee (department_id, dni, login, name, password)
VALUES (100, '75654321S', 'john', 'John Doe', '1234');
INSERT INTO employee (department_id, dni, login, name, password)
VALUES (200, '75432100X', 'juan', 'Juan Pérez', 'abcd');
