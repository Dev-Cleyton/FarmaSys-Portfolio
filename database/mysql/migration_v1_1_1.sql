-- Somente banco de testes; MariaDB 10.4. Fazer backup antes.
USE sistemaestoque_teste;
ALTER TABLE sistemaestoque_teste.tb_produtos
 ADD COLUMN IF NOT EXISTS link_imagem VARCHAR(1024) NULL,
 ADD COLUMN IF NOT EXISTS criado_por INT NULL,
 ADD COLUMN IF NOT EXISTS criado_em DATETIME NULL,
 ADD COLUMN IF NOT EXISTS atualizado_por INT NULL,
 ADD COLUMN IF NOT EXISTS atualizado_em DATETIME NULL;
-- IDs preservados mesmo se o funcionario for excluido. Sem FK nesta revisao.
-- Registros antigos permanecem NULL. Nenhum dado ficticio atribuido.
SHOW COLUMNS FROM sistemaestoque_teste.tb_produtos;
