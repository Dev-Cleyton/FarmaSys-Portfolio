-- Somente banco de testes. Backup antes de executar.
USE sistemaestoque_teste;
ALTER TABLE tb_vendas
 ADD COLUMN IF NOT EXISTS status_venda VARCHAR(15) NOT NULL DEFAULT 'CONCLUIDA',
 ADD COLUMN IF NOT EXISTS estornado_por INT NULL,
 ADD COLUMN IF NOT EXISTS estornado_em DATETIME NULL,
 ADD COLUMN IF NOT EXISTS motivo_estorno VARCHAR(255) NULL,
 ADD COLUMN IF NOT EXISTS estoque_devolvido BOOLEAN NULL;
-- Executar como administrador MariaDB; restringir ao banco de testes.
GRANT UPDATE (status_venda,estornado_por,estornado_em,motivo_estorno,estoque_devolvido) ON sistemaestoque_teste.tb_vendas TO 'farmasys_teste'@'localhost';
