INSERT INTO categorias (id, nombre, descripcion) VALUES (1, 'Alimentación', 'Gastos relacionados con comida y mercado');
INSERT INTO categorias (id, nombre, descripcion) VALUES (2, 'Transporte', 'Gastos de transporte público, gasolina o movilidad');
INSERT INTO categorias (id, nombre, descripcion) VALUES (3, 'Salario', 'Ingresos laborales o profesionales');
INSERT INTO categorias (id, nombre, descripcion) VALUES (4, 'Educación', 'Cursos, libros y formación');
INSERT INTO categorias (id, nombre, descripcion) VALUES (5, 'Entretenimiento', 'Ocio, salidas y diversión');

INSERT INTO movimientos (id, descripcion, monto, tipo, fecha, categoria_id) VALUES (1, 'Pago de salario mensual', 1800000, 'INGRESO', '2026-05-01', 3);
INSERT INTO movimientos (id, descripcion, monto, tipo, fecha, categoria_id) VALUES (2, 'Mercado semanal', 180000, 'GASTO', '2026-05-03', 1);
INSERT INTO movimientos (id, descripcion, monto, tipo, fecha, categoria_id) VALUES (3, 'Transporte urbano', 45000, 'GASTO', '2026-05-05', 2);
