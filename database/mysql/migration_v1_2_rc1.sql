-- Banco de testes somente; exportar backup antes de executar.
USE sistemaestoque_teste;
ALTER TABLE tb_movimentacoes_estoque MODIFY COLUMN venda_id INT NULL,
 ADD COLUMN IF NOT EXISTS motivo VARCHAR(255) NULL;
