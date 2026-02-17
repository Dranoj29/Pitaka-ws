-- Users
INSERT INTO `user` (username, mobile_number, password, hash_password, role, status)
VALUES ('admin', '0000000000', 'admin', '', 'USER', 'ACTIVE');

INSERT INTO `user` (username, mobile_number, password, hash_password, role, status)
VALUES ('user1', '0000000001', 'user1', '', 'USER', 'ACTIVE');

-- Accounts for user1
INSERT INTO `account` (user_id, account_type, status)
VALUES ((SELECT id FROM `user` WHERE mobile_number = '0000000001'), 'WALLET', 'ACTIVE');

INSERT INTO `account` (user_id, account_type, status)
VALUES ((SELECT id FROM `user` WHERE mobile_number = '0000000001'), 'SAVINGS', 'ACTIVE');

-- Profile for user1
INSERT INTO `profile` (
    user_id,
    first_name,
    middle_name,
    last_name,
    birthday,
    gender,
    mobile_number,
    email
) VALUES (
    (SELECT id FROM `user` WHERE mobile_number = '0000000001'),
    'Gon',
    NULL,
    'Freecs',
    '1999-01-01',
    'M',
    '09123456789',
    'gon.freecs@email.com'
);

-- Users
INSERT INTO `user` (username, mobile_number, password, hash_password, role, status)
VALUES ('user2', '0000000002', 'user2', '', 'USER', 'ACTIVE');

-- Accounts for user2
INSERT INTO `account` (user_id, account_type, status)
VALUES ((SELECT id FROM `user` WHERE mobile_number = '0000000002'), 'WALLET', 'ACTIVE');

INSERT INTO `account` (user_id, account_type, status)
VALUES ((SELECT id FROM `user` WHERE mobile_number = '0000000002'), 'SAVINGS', 'ACTIVE');

-- Profile for user2
INSERT INTO `profile` (
    user_id,
    first_name,
    middle_name,
    last_name,
    birthday,
    gender,
    mobile_number,
    email
) VALUES (
    (SELECT id FROM `user` WHERE mobile_number = '0000000002'),
    'Killua',
    NULL,
    'Zoldyck',
    '1999-01-01',
    'M',
    '09987654321',
    'killua.zoldyck@email.com'
);
