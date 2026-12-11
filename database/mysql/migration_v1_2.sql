-- Executar somente no banco de testes, apos backup.
USE sistemaestoque_teste;
ALTER TABLE tb_vendas ADD COLUMN IF NOT EXISTS funcionario_id INT NULL,
 ADD COLUMN IF NOT EXISTS valor_dinheiro DECIMAL(10,2) NULL,
 ADD COLUMN IF NOT EXISTS valor_cartao DECIMAL(10,2) NULL,
 ADD COLUMN IF NOT EXISTS valor_cheque DECIMAL(10,2) NULL,
 ADD COLUMN IF NOT EXISTS troco DECIMAL(10,2) NULL;
ALTER TABLE tb_itensvendas ADD COLUMN IF NOT EXISTS preco_unitario DECIMAL(10,2) NULL;
CREATE TABLE IF NOT EXISTS tb_movimentacoes_estoque (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY, produto_id INT NOT NULL,
 venda_id INT NOT NULL, funcionario_id INT NOT NULL, quantidade INT NOT NULL,
 saldo_anterior INT NOT NULL, saldo_posterior INT NOT NULL,
 criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;
GRANT SELECT, INSERT ON sistemaestoque_teste.tb_movimentacoes_estoque TO 'farmasys_teste'@'localhost';
