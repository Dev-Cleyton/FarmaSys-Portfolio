-- Somente MariaDB de testes. Executar como administrador do banco apos exportar backup.
-- DDL MariaDB faz commit implicito: nao equivale a migracao atomica.
USE sistemaestoque_teste;
ALTER TABLE sistemaestoque_teste.tb_vendas
 ADD COLUMN IF NOT EXISTS valor_bruto DECIMAL(10,2) NULL,
 ADD COLUMN IF NOT EXISTS valor_desconto DECIMAL(10,2) NOT NULL DEFAULT 0.00,
 ADD COLUMN IF NOT EXISTS tipo_desconto VARCHAR(15) NOT NULL DEFAULT 'NENHUM',
 ADD COLUMN IF NOT EXISTS percentual_desconto DECIMAL(5,2) NULL,
 ADD COLUMN IF NOT EXISTS desconto_autorizado_por INT NULL,
 ADD COLUMN IF NOT EXISTS desconto_autorizado_em DATETIME NULL,
 ADD COLUMN IF NOT EXISTS limite_desconto_aplicado DECIMAL(5,2) NULL,
 ADD COLUMN IF NOT EXISTS desconto_solicitado DECIMAL(10,2) NULL;
UPDATE sistemaestoque_teste.tb_vendas SET valor_bruto=total_venda
 WHERE valor_bruto IS NULL AND valor_desconto=0 AND tipo_desconto='NENHUM';
CREATE TABLE IF NOT EXISTS sistemaestoque_teste.tb_configuracao_desconto (
 id INT NOT NULL PRIMARY KEY,
 limite_percentual DECIMAL(5,2) NOT NULL DEFAULT 0.00,
 atualizado_por INT NULL,
 atualizado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
 CONSTRAINT ck_b01_id CHECK(id=1),
 CONSTRAINT ck_b01_limite CHECK(limite_percentual BETWEEN 0 AND 100)
) ENGINE=InnoDB;
INSERT INTO sistemaestoque_teste.tb_configuracao_desconto(id,limite_percentual)
 VALUES(1,0.00) ON DUPLICATE KEY UPDATE id=id;
GRANT SELECT, UPDATE ON sistemaestoque_teste.tb_configuracao_desconto TO 'farmasys_teste'@'localhost';
SELECT id,limite_percentual,atualizado_por FROM sistemaestoque_teste.tb_configuracao_desconto;
SELECT COUNT(*) AS vendas, SUM(total_venda) AS liquido, SUM(valor_bruto) AS bruto, SUM(valor_desconto) AS descontos FROM sistemaestoque_teste.tb_vendas;
