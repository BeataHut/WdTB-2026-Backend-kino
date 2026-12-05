-- Dane startowe aplikacji. Tabele tworzy Hibernate z encji, a ten plik Spring Boot uruchamia zaraz potem.
-- LAB 01: dopiszcie tu konta wszystkich osób z zespołu (reguła R1.03).
-- LAB 02: dopiszcie dane do swoich tabel (kolejność: najpierw tabele, na które wskazują klucze obce).
insert into user_account (email, display_name, role, created_at) values
    ('wrx81689@student.wroclaw.merito.pl',   'Beata',   'USER',    current_timestamp),
    ('wrx81700@student.wroclaw.merito.pl',  'Jakub',  'USER',    current_timestamp),
    ('imie.nazwisko@student.merito.pl', 'imie', USER,current_timestamp),
    ('firma@example.com',       'Firma', 'PARTNER', current_timestamp),
    ('admin@example.com',       'Admin', 'ADMIN',   current_timestamp);
-- dopisanie przykładowego konta (wymóg dla LAB 1 - projekt jest dwuosobowy
-- LAB 01: Wasze konta (zmieńcie na swoje dane, rola USER)
-- insert into user_account (email, display_name, role, created_at) values
--     ('imie.nazwisko@student.merito.pl', 'Imię', 'USER', current_timestamp);

-- Movies
INSERT INTO movie (title, genre, duration, release_year, director)
VALUES
    ('The Matrix', 'Sci-Fi', 136, 1999, 'Lana Wachowski'),
    ('Shrek', 'Animation', 90, 2001, 'Andrew Adamson'),
    ('Inception', 'Sci-Fi', 148, 2010, 'Christopher Nolan');

-- Screenings
INSERT INTO screening (start_time, hall_number, available_seats, ticket_price, language, movie_id)
VALUES
    ('2026-11-01 16:00:00', 1, 100, 29.99, 'English', 1),
    ('2026-11-01 18:30:00', 2, 80, 34.50, 'Polish', 2),
    ('2026-11-02 20:00:00', 1, 60, 32.00, 'English', 3);

-- Reservations
INSERT INTO reservation (customer_name, customer_email, number_of_tickets, reservation_date, payment_method)
VALUES
    ('Anna Kowalska', 'anna@example.com', 2, '2026-10-24 10:00:00', 'Card'),
    ('John Smith', 'john@example.com', 3, '2026-10-24 11:30:00', 'Cash'),
    ('Emma Brown', 'emma@example.com', 1, '2026-10-24 12:15:00', 'Card');

INSERT INTO customer (first_name, last_name, email, phone_number, registration_date)
VALUES
    ('Anna', 'Kowalska', 'anna.kowalska@example.com', '501123456', '2026-10-01'),
    ('Jan', 'Nowak', 'jan.nowak@example.com', '502234567', '2026-10-05'),
    ('Maria', 'Wiśniewska', 'maria.wisniewska@example.com', '503345678', '2026-10-10');