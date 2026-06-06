INSERT INTO roles (nombre) VALUES ('ADMIN') ON CONFLICT DO NOTHING;
INSERT INTO roles (nombre) VALUES ('EXTERNO') ON CONFLICT DO NOTHING;

INSERT INTO usuarios (correo, password, rol_id) VALUES
('admin@litethinking.com', '$2a$10$GPaNJ9E.NxasTfNYzzbbf.g1dkUs7ZQTCQ5wKI8n/aiFUSSXaM.3C', 1)
ON CONFLICT DO NOTHING;

INSERT INTO usuarios (correo, password, rol_id) VALUES
('externo@litethinking.com', '$2a$10$PjA2zyZZ08lyyiE/QKHRl.RAYiKJthlCcXKPKQSn3TLGoVBQsa7P2', 2)
ON CONFLICT DO NOTHING;
