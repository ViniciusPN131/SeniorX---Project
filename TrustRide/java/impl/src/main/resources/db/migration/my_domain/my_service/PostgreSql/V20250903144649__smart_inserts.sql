-- ========================
-- Usuários
-- ========================
insert into app_user (id, name, email, password, ext) values
(gen_random_uuid(), 'Alice', 'alice@example.com', '123', '{}'),
(gen_random_uuid(), 'Bob', 'bob@example.com', '123', '{}'),
(gen_random_uuid(), 'Carol', 'carol@example.com', '123', '{}'),
(gen_random_uuid(), 'David', 'david@example.com', '123', '{}'),
(gen_random_uuid(), 'Eve', 'eve@example.com', '123', '{}'),
(gen_random_uuid(), 'Frank', 'frank@example.com', '123', '{}');

-- ========================
-- Endereços
-- ========================
insert into address (id, street, number, neighborhood, city, state, country, zip_code, ext) values
(gen_random_uuid(), 'Rua A', 100, 'Centro', 'CidadeX', 'SC', 'Brasil', '11111-000', '{}'),
(gen_random_uuid(), 'Rua B', 200, 'Bela Vista', 'CidadeY', 'SC', 'Brasil', '22222-000', '{}'),
(gen_random_uuid(), 'Rua C', 300, 'Industrial', 'CidadeZ', 'SC', 'Brasil', '33333-000', '{}'),
(gen_random_uuid(), 'Rua D', 400, 'Centro', 'CidadeX', 'SC', 'Brasil', '44444-000', '{}'),
(gen_random_uuid(), 'Rua E', 500, 'Jardins', 'CidadeY', 'SC', 'Brasil', '55555-000', '{}'),
(gen_random_uuid(), 'Rua F', 600, 'Planalto', 'CidadeZ', 'SC', 'Brasil', '66666-000', '{}');

-- ========================
-- Grupos
-- ========================
insert into ride_group (id, name, destination, admin, ext) values
(gen_random_uuid(), 'Grupo 1', (select id from address limit 1), (select id from app_user limit 1), '{}'),
(gen_random_uuid(), 'Grupo 2', (select id from address offset 1 limit 1), (select id from app_user offset 1 limit 1), '{}'),
(gen_random_uuid(), 'Grupo 3', (select id from address offset 2 limit 1), (select id from app_user offset 2 limit 1), '{}');

-- ========================
-- Rotas (2 por grupo)
-- ========================
insert into route (id, ride_group, driver, origin, direction, total_seats, created_at, ext) values
(gen_random_uuid(), (select id from ride_group limit 1), (select id from app_user limit 1), (select id from address limit 1), 'TO_DESTINATION', 4, now(), '{}'),
(gen_random_uuid(), (select id from ride_group limit 1), (select id from app_user offset 1 limit 1), (select id from address offset 1 limit 1), 'FROM_DESTINATION', 4, now(), '{}'),
(gen_random_uuid(), (select id from ride_group offset 1 limit 1), (select id from app_user offset 2 limit 1), (select id from address offset 2 limit 1), 'TO_DESTINATION', 4, now(), '{}'),
(gen_random_uuid(), (select id from ride_group offset 1 limit 1), (select id from app_user offset 3 limit 1), (select id from address offset 3 limit 1), 'FROM_DESTINATION', 4, now(), '{}'),
(gen_random_uuid(), (select id from ride_group offset 2 limit 1), (select id from app_user offset 4 limit 1), (select id from address offset 4 limit 1), 'TO_DESTINATION', 4, now(), '{}'),
(gen_random_uuid(), (select id from ride_group offset 2 limit 1), (select id from app_user offset 5 limit 1), (select id from address offset 5 limit 1), 'FROM_DESTINATION', 4, now(), '{}');

-- ========================
-- Horários das rotas
-- ========================
insert into route_schedule (id, route, day_of_week, departure_time, ext) values
(gen_random_uuid(), (select id from route limit 1), 'MONDAY', '08:00:00', '{}'),
(gen_random_uuid(), (select id from route limit 1), 'WEDNESDAY', '17:30:00', '{}'),
(gen_random_uuid(), (select id from route offset 1 limit 1), 'MONDAY', '18:00:00', '{}'),
(gen_random_uuid(), (select id from route offset 1 limit 1), 'FRIDAY', '18:15:00', '{}'),
(gen_random_uuid(), (select id from route offset 2 limit 1), 'TUESDAY', '07:45:00', '{}'),
(gen_random_uuid(), (select id from route offset 2 limit 1), 'THURSDAY', '07:45:00', '{}'),
(gen_random_uuid(), (select id from route offset 3 limit 1), 'TUESDAY', '18:30:00', '{}'),
(gen_random_uuid(), (select id from route offset 3 limit 1), 'THURSDAY', '18:30:00', '{}'),
(gen_random_uuid(), (select id from route offset 4 limit 1), 'WEDNESDAY', '07:30:00', '{}'),
(gen_random_uuid(), (select id from route offset 4 limit 1), 'FRIDAY', '07:30:00', '{}'),
(gen_random_uuid(), (select id from route offset 5 limit 1), 'WEDNESDAY', '18:45:00', '{}'),
(gen_random_uuid(), (select id from route offset 5 limit 1), 'FRIDAY', '18:45:00', '{}');

-- ========================
-- Reservas
-- ========================
insert into reservation (id, route_schedule, passenger, status, pickup_point, ext) values
(gen_random_uuid(), (select id from route_schedule limit 1), (select id from app_user offset 2 limit 1), 'CONFIRMED', (select id from address offset 2 limit 1), '{}'),
(gen_random_uuid(), (select id from route_schedule limit 1), (select id from app_user offset 3 limit 1), 'CONFIRMED', (select id from address offset 3 limit 1), '{}'),
(gen_random_uuid(), (select id from route_schedule offset 1 limit 1), (select id from app_user offset 4 limit 1), 'CONFIRMED', (select id from address offset 4 limit 1), '{}'),
(gen_random_uuid(), (select id from route_schedule offset 1 limit 1), (select id from app_user offset 5 limit 1), 'CONFIRMED', (select id from address offset 5 limit 1), '{}');

-- ========================
-- Validações
-- ========================
-- Motoristas
insert into validation (id, app_user, validation, document_code, status, validation_date, ext) values
(gen_random_uuid(), (select driver from route limit 1), 'CNH', '84536219040', 'APPROVED', now(), '{}'),
(gen_random_uuid(), (select driver from route offset 1 limit 1), 'CNH', '66391847002', 'APPROVED', now(), '{}'),
(gen_random_uuid(), (select driver from route offset 2 limit 1), 'CNH', '95174382014', 'APPROVED', now(), '{}');

-- Passageiros
insert into validation (id, app_user, validation, document_code, status, validation_date, ext) values
(gen_random_uuid(), (select passenger from reservation limit 1), 'CPF', '123.456.789-09', 'APPROVED', now(), '{}'),
(gen_random_uuid(), (select passenger from reservation offset 1 limit 1), 'CPF', '987.654.321-00', 'APPROVED', now(), '{}');
