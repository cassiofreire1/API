-- Script corrigido
INSERT INTO "tb_pessoa" ("nome", "cpf", "email", "cidade") 
VALUES ('Admin Master', '00000000000', 'admin@empresa.com', 'Cidade Admin');

INSERT INTO "tb_usuario" ("login", "senha", "nivelAcesso", "id_pessoa") 
VALUES (
    'admin',
    '$2a$10$fPxOowtyGtmWq45ngT2eYO36zby28cXJpHDrNXSJkQOxGZS4ayHTe', 
    'ADMINISTRADOR', 
    (SELECT "id" FROM "tb_pessoa" WHERE "cpf" = '00000000000')
);
