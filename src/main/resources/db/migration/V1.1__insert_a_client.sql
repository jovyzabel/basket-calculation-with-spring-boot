INSERT INTO client_pro (id, email, social_reason, siren, tva_number, turnover)
VALUES (
nextval('client_seq'),
'contact@pro-client.com',
'Société de Test S.A.S.',
'123456789',
 12,
1000000
)
ON CONFLICT (email) DO NOTHING;

INSERT INTO client_human (id, email, firstname, lastname)
VALUES (
nextval('client_seq'),
'jane.doe@human-client.com',
'Jane',
'Doe'
)
ON CONFLICT (email) DO NOTHING;