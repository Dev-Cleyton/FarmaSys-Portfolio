-- Executar APENAS em copia de teste, apos backup.
-- Selecione o banco de teste no phpMyAdmin antes de executar.
ALTER TABLE tb_funcionarios MODIFY senha VARCHAR(255) DEFAULT NULL;
