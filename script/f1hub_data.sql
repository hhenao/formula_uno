-- ==========================================================
-- BASE DE DATOS: F1Hub (Datos de prueba)
-- ==========================================================
SET search_path TO f1hub;

-- ==========================================================
-- 1️⃣ USUARIOS
-- ==========================================================
INSERT INTO usuario (nombre, usuario, email, contrasena, rol, validado)
VALUES 
('Administrador General', 'admin', 'admin@f1hub.com', 'admin123', 'Administrador', TRUE),
('Carlos Méndez', 'cmendez', 'cmendez@f1hub.com', 'pass123', 'Responsable', TRUE),
('Laura Gómez', 'lgomez', 'lgomez@f1hub.com', 'pass123', 'Responsable', TRUE);

-- ==========================================================
-- 2️⃣ EQUIPOS
-- ==========================================================
INSERT INTO equipo (nombre, logo, twitter, id_responsable_principal)
VALUES 
('Ferrari', '/img/logos/ferrari.png', '@ScuderiaFerrari', 2),
('Mercedes', '/img/logos/mercedes.png', '@MercedesAMGF1', 3);

-- ==========================================================
-- 3️⃣ EQUIPO_RESPONSABLE
-- ==========================================================
INSERT INTO equipo_responsable (id_equipo, id_usuario)
VALUES 
(1, 2),
(2, 3);

-- ==========================================================
-- 4️⃣ PILOTOS
-- ==========================================================
INSERT INTO piloto (nombre, apellidos, siglas, dorsal, foto, pais, twitter, id_equipo)
VALUES
('Charles', 'Leclerc', 'LEC', 16, '/img/pilotos/leclerc.jpg', 'Mónaco', '@Charles_Leclerc', 1),
('Carlos', 'Sainz', 'SAI', 55, '/img/pilotos/sainz.jpg', 'España', '@Carlossainz55', 1),
('Lewis', 'Hamilton', 'HAM', 44, '/img/pilotos/hamilton.jpg', 'Reino Unido', '@LewisHamilton', 2),
('George', 'Russell', 'RUS', 63, '/img/pilotos/russell.jpg', 'Reino Unido', '@GeorgeRussell63', 2);

-- ==========================================================
-- 5️⃣ AUTOS
-- ==========================================================
INSERT INTO auto (nombre, codigo, ers_curva_lenta, ers_curva_media, ers_curva_rapida, consumo, id_equipo)
VALUES
('Ferrari SF-24', 'SF24', 0.06, 0.04, 0.02, 34.5, 1),
('Mercedes W15', 'W15', 0.05, 0.04, 0.03, 33.8, 2);

-- ==========================================================
-- 6️⃣ CIRCUITOS
-- ==========================================================
INSERT INTO circuito (nombre, ciudad, pais, imagen, numero_vueltas, longitud, curvas_lentas, curvas_medias, curvas_rapidas)
VALUES
('Monza', 'Monza', 'Italia', '/img/circuitos/monza.png', 53, 5793, 3, 7, 4),
('Silverstone', 'Towcester', 'Reino Unido', '/img/circuitos/silverstone.png', 52, 5891, 2, 8, 5),
('Spa-Francorchamps', 'Stavelot', 'Bélgica', '/img/circuitos/spa.png', 44, 7004, 4, 7, 6);

-- ==========================================================
-- 7️⃣ CALENDARIO
-- ==========================================================
INSERT INTO calendario (id_circuito, fecha)
VALUES
(1, '2025-06-01'),
(2, '2025-07-06'),
(3, '2025-08-31');

-- ==========================================================
-- 8️⃣ NOTICIAS
-- ==========================================================
INSERT INTO noticia (permalink, titulo, imagen, texto, id_admin)
VALUES
('ferrari-doblete-monza', 'Ferrari logra el doblete en Monza 2025', '/img/noticias/ferrari_monza.jpg',
 'Ferrari domina el Gran Premio de Monza con Leclerc y Sainz en las dos primeras posiciones.', 1),
('hamilton-nueva-era', 'Hamilton busca su octavo título en la nueva era híbrida', '/img/noticias/hamilton_2025.jpg',
 'Lewis Hamilton inicia la temporada con una victoria contundente en Bahréin, apuntando a su octavo campeonato.', 1);

-- ==========================================================
-- 9️⃣ VOTACIONES
-- ==========================================================
INSERT INTO votacion (permalink, titulo, descripcion, limite, id_admin)
VALUES
('piloto-del-dia-monza', 'Votación: Piloto del día - Monza 2025', 'Elige al mejor piloto del Gran Premio de Monza 2025', '2025-06-02 23:59:59', 1);

-- ==========================================================
-- 🔟 VOTACION_PILOTO
-- ==========================================================
INSERT INTO votacion_piloto (id_votacion, id_piloto)
VALUES
(1, 1),
(1, 2),
(1, 3),
(1, 4);

-- ==========================================================
-- 11️⃣ VOTOS
-- ==========================================================
INSERT INTO voto (nombre, email, id_piloto, id_votacion)
VALUES
('Ana Torres', 'ana.torres@mail.com', 2, 1),
('Juan Pérez', 'juan.perez@mail.com', 1, 1),
('Lucía Vega', 'lucia.vega@mail.com', 3, 1);
