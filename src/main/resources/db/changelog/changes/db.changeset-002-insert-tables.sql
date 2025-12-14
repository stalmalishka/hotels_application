INSERT INTO arrival_times (id, check_in, check_out) VALUES
                                                       ('11111111-1111-1111-1111-111111111111', '14:00', '12:00'),
                                                       ('22222222-2222-2222-2222-222222222222', '15:00', '11:00');

INSERT INTO addresses (id, house_number, street, city, country, post_code) VALUES
                                                                             ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '9', 'Pobediteley Avenue', 'Minsk', 'Belarus', '220004'),
                                                                             ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', '10', 'Tverskaya Street', 'Moscow', 'Russia', '125009');

INSERT INTO contacts (id, phone, email) VALUES
                                            ('dddddddd-dddd-dddd-dddd-dddddddddddd', '+375 17 309-80-00', 'doubletreeminsk.info@hilton.com'),
                                            ('eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', '+7 495 123-45-67', 'moscowhotel@hilton.com');

INSERT INTO hotels (id, name, description, brand, address_id, contacts_id, arrival_time_id) VALUES
                                                                                                ('aaaaaaaa-1111-1111-1111-aaaaaaaaaaaa', 'DoubleTree by Hilton Minsk',
                                                                                                 'The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital...',
                                                                                                 'Hilton',
                                                                                                 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa',
                                                                                                 'dddddddd-dddd-dddd-dddd-dddddddddddd',
                                                                                                 '11111111-1111-1111-1111-111111111111'),
                                                                                                ('bbbbbbbb-2222-2222-2222-bbbbbbbbbbbb', 'Hilton Moscow Leningradskaya',
                                                                                                 'Historic luxury hotel in Moscow with stunning views and amenities...',
                                                                                                 'Hilton',
                                                                                                 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb',
                                                                                                 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee',
                                                                                                 '22222222-2222-2222-2222-222222222222');

INSERT INTO amenities (id, name) VALUES
                                     ('aaaaaaaa-aaaa-aaaa-aaaa-111111111111', 'Free parking'),
                                     ('aaaaaaaa-aaaa-aaaa-aaaa-222222222222', 'Free WiFi'),
                                     ('aaaaaaaa-aaaa-aaaa-aaaa-333333333333', 'Fitness center'),
                                     ('aaaaaaaa-aaaa-aaaa-aaaa-444444444444', 'Non-smoking rooms');

INSERT INTO hotel_amenities (hotel_id, amenity_id) VALUES
                                                       ('aaaaaaaa-1111-1111-1111-aaaaaaaaaaaa', 'aaaaaaaa-aaaa-aaaa-aaaa-111111111111'),
                                                       ('aaaaaaaa-1111-1111-1111-aaaaaaaaaaaa', 'aaaaaaaa-aaaa-aaaa-aaaa-222222222222'),
                                                       ('aaaaaaaa-1111-1111-1111-aaaaaaaaaaaa', 'aaaaaaaa-aaaa-aaaa-aaaa-333333333333'),
                                                       ('aaaaaaaa-1111-1111-1111-aaaaaaaaaaaa', 'aaaaaaaa-aaaa-aaaa-aaaa-444444444444'),
                                                       ('bbbbbbbb-2222-2222-2222-bbbbbbbbbbbb', 'aaaaaaaa-aaaa-aaaa-aaaa-111111111111'),
                                                       ('bbbbbbbb-2222-2222-2222-bbbbbbbbbbbb', 'aaaaaaaa-aaaa-aaaa-aaaa-222222222222');
