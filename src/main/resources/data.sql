DELETE FROM USER_ROLE;
DELETE FROM USERS;

DELETE FROM restaurant;
DELETE FROM menu;
DELETE FROM voice;


insert into USERS (name, email, password)
values ('User', 'user@yandex.ru', '{noop}password'),
       ('Admin', 'admin@gmail.com', '{noop}admin'),
       ('Guest', 'guest@gmail.com', '{noop}guest');

insert into USER_ROLE (role, user_id)
values ('USER', 1),
       ('ADMIN', 2),
       ('USER', 3);

insert into restaurant (name)
values
('Ресторан 1'),
('Ресторан 2'),
('Ресторан 3'),
('Ресторан 4'),
('Ресторан 5');

INSERT INTO menu (name, price, date, restaurant_id)
VALUES
    ('Салат Техас', 350, '2025-08-15', 2),
    ('Стейк Огайо', 500, '2025-08-15', 2),
    ('Суп Минисота', 400, '2025-08-15', 2);

INSERT INTO voice (user_id, date_time, restau_id)
VALUES
    (1, '2025-08-14 10:00:00', 2),
    (1, '2025-08-17 12:00:00', 2),
    (1, '2025-08-15 10:00:00', 2);