# FarmaSys — evolução do banco de dados

Modelo reconstruído dos DDL versionados, não extração direta do MariaDB em execução. FK = restrição declarada no DDL original; L = referência lógica sem FK nas migrações disponíveis. Todos os IDs originais são PK auto_increment; configuração tem ID fixo 1.
## Evolução
| Versão | Alteração estrutural |
|---|---|
| V1.0 | Sete tabelas originais |
| V1.1.0 | senha VARCHAR(255) |
| V1.1.1 | imagem e auditoria de produtos |
| V1.1.2 | relatórios, sem DDL adicional identificado |
| V1.2.0 Preview A | pagamentos, operador, preço histórico e movimentos |
| B01.1 | cálculo de descontos, sem DDL |
| B01.2 | campos de desconto e tabela de configuração |
| B01.3–B01.5.1 | interface e relatórios, sem DDL adicional identificado |
| RC1 | motivo dos movimentos; venda_id aceita NULL |
| RC2 | status e auditoria de estorno em vendas |
## Dicionário acumulado
### tb_clientes
| Campo | Definição | Versão da inclusão ou última mudança |
|---|---|---|
| id | int(11) NOT NULL | V1.0 |
| nome | varchar(100) DEFAULT NULL | V1.0 |
| rg | varchar(30) DEFAULT NULL | V1.0 |
| cpf | varchar(20) DEFAULT NULL | V1.0 |
| email | varchar(200) DEFAULT NULL | V1.0 |
| telefone | varchar(30) DEFAULT NULL | V1.0 |
| celular | varchar(30) DEFAULT NULL | V1.0 |
| cep | varchar(100) DEFAULT NULL | V1.0 |
| endereco | varchar(255) DEFAULT NULL | V1.0 |
| numero | int(11) DEFAULT NULL | V1.0 |
| complemento | varchar(200) DEFAULT NULL | V1.0 |
| bairro | varchar(100) DEFAULT NULL | V1.0 |
| cidade | varchar(100) DEFAULT NULL | V1.0 |
| estado | varchar(2) DEFAULT NULL | V1.0 |
### tb_fornecedores
| Campo | Definição | Versão da inclusão ou última mudança |
|---|---|---|
| id | int(11) NOT NULL | V1.0 |
| nome | varchar(100) DEFAULT NULL | V1.0 |
| cnpj | varchar(100) DEFAULT NULL | V1.0 |
| email | varchar(200) DEFAULT NULL | V1.0 |
| telefone | varchar(30) DEFAULT NULL | V1.0 |
| celular | varchar(30) DEFAULT NULL | V1.0 |
| cep | varchar(100) DEFAULT NULL | V1.0 |
| endereco | varchar(255) DEFAULT NULL | V1.0 |
| numero | int(11) DEFAULT NULL | V1.0 |
| complemento | varchar(200) DEFAULT NULL | V1.0 |
| bairro | varchar(100) DEFAULT NULL | V1.0 |
| cidade | varchar(100) DEFAULT NULL | V1.0 |
| estado | varchar(2) DEFAULT NULL | V1.0 |
### tb_funcionarios
| Campo | Definição | Versão da inclusão ou última mudança |
|---|---|---|
| id | int(11) NOT NULL | V1.0 |
| nome | varchar(100) DEFAULT NULL | V1.0 |
| rg | varchar(30) DEFAULT NULL | V1.0 |
| cpf | varchar(20) DEFAULT NULL | V1.0 |
| email | varchar(200) DEFAULT NULL | V1.0 |
| senha | varchar(255) DEFAULT NULL | V1.1.0 |
| cargo | varchar(100) DEFAULT NULL | V1.0 |
| nivel_acesso | varchar(50) DEFAULT NULL | V1.0 |
| telefone | varchar(30) DEFAULT NULL | V1.0 |
| celular | varchar(30) DEFAULT NULL | V1.0 |
| cep | varchar(100) DEFAULT NULL | V1.0 |
| endereco | varchar(255) DEFAULT NULL | V1.0 |
| numero | int(11) DEFAULT NULL | V1.0 |
| complemento | varchar(200) DEFAULT NULL | V1.0 |
| bairro | varchar(100) DEFAULT NULL | V1.0 |
| cidade | varchar(100) DEFAULT NULL | V1.0 |
| estado | varchar(2) DEFAULT NULL | V1.0 |
### tb_itensvendas
| Campo | Definição | Versão da inclusão ou última mudança |
|---|---|---|
| id | int(11) NOT NULL | V1.0 |
| venda_id | int(11) DEFAULT NULL | V1.0 |
| produto_id | int(11) DEFAULT NULL | V1.0 |
| qtd | int(11) DEFAULT NULL | V1.0 |
| subtotal | decimal(10,2) DEFAULT NULL | V1.0 |
| preco_unitario | DECIMAL(10,2) NULL | V1.2.0 |
### tb_parcelas
| Campo | Definição | Versão da inclusão ou última mudança |
|---|---|---|
| id | int(11) NOT NULL | V1.0 |
| cliente_id | int(11) DEFAULT NULL | V1.0 |
| data_venda | datetime DEFAULT NULL | V1.0 |
| total | decimal(10,2) DEFAULT NULL | V1.0 |
| parcela | decimal(10,2) DEFAULT NULL | V1.0 |
| obs | varchar(100) DEFAULT NULL | V1.0 |
| num_parcelas | int(11) DEFAULT NULL | V1.0 |
### tb_produtos
| Campo | Definição | Versão da inclusão ou última mudança |
|---|---|---|
| id | int(11) NOT NULL | V1.0 |
| descricao | varchar(100) DEFAULT NULL | V1.0 |
| preco | decimal(10,2) DEFAULT NULL | V1.0 |
| qtd_estoque | int(11) DEFAULT NULL | V1.0 |
| for_id | int(11) DEFAULT NULL | V1.0 |
| link_imagem | VARCHAR(1024) NULL | V1.1.1 |
| criado_por | INT NULL | V1.1.1 |
| criado_em | DATETIME NULL | V1.1.1 |
| atualizado_por | INT NULL | V1.1.1 |
| atualizado_em | DATETIME NULL | V1.1.1 |
### tb_vendas
| Campo | Definição | Versão da inclusão ou última mudança |
|---|---|---|
| id | int(11) NOT NULL | V1.0 |
| cliente_id | int(11) DEFAULT NULL | V1.0 |
| data_venda | datetime DEFAULT NULL | V1.0 |
| total_venda | decimal(10,2) DEFAULT NULL | V1.0 |
| observacoes | text DEFAULT NULL | V1.0 |
| funcionario_id | INT NULL | V1.2.0 |
| valor_dinheiro | DECIMAL(10,2) NULL | V1.2.0 |
| valor_cartao | DECIMAL(10,2) NULL | V1.2.0 |
| valor_cheque | DECIMAL(10,2) NULL | V1.2.0 |
| troco | DECIMAL(10,2) NULL | V1.2.0 |
| valor_bruto | DECIMAL(10,2) NULL | B01.2 |
| valor_desconto | DECIMAL(10,2) NOT NULL DEFAULT 0.00 | B01.2 |
| tipo_desconto | VARCHAR(15) NOT NULL DEFAULT NENHUM | B01.2 |
| percentual_desconto | DECIMAL(5,2) NULL | B01.2 |
| desconto_autorizado_por | INT NULL | B01.2 |
| desconto_autorizado_em | DATETIME NULL | B01.2 |
| limite_desconto_aplicado | DECIMAL(5,2) NULL | B01.2 |
| desconto_solicitado | DECIMAL(10,2) NULL | B01.2 |
| status_venda | VARCHAR(15) NOT NULL DEFAULT CONCLUIDA | RC2 |
| estornado_por | INT NULL | RC2 |
| estornado_em | DATETIME NULL | RC2 |
| motivo_estorno | VARCHAR(255) NULL | RC2 |
| estoque_devolvido | BOOLEAN NULL | RC2 |
### tb_movimentacoes_estoque
| Campo | Definição | Versão da inclusão ou última mudança |
|---|---|---|
| id | BIGINT NOT NULL AUTO_INCREMENT | V1.2.0 |
| produto_id | INT NOT NULL | V1.2.0 |
| venda_id | INT NULL | RC1 |
| funcionario_id | INT NOT NULL | V1.2.0 |
| quantidade | INT NOT NULL | V1.2.0 |
| saldo_anterior | INT NOT NULL | V1.2.0 |
| saldo_posterior | INT NOT NULL | V1.2.0 |
| criado_em | DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP | V1.2.0 |
| motivo | VARCHAR(255) NULL | RC1 |
### tb_configuracao_desconto
| Campo | Definição | Versão da inclusão ou última mudança |
|---|---|---|
| id | INT NOT NULL | B01.2 |
| limite_percentual | DECIMAL(5,2) NOT NULL DEFAULT 0.00 | B01.2 |
| atualizado_por | INT NULL | B01.2 |
| atualizado_em | DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP | B01.2 |
## Relacionamentos físicos declarados na base original
- tb_itensvendas.venda_id → tb_vendas.id
- tb_itensvendas.produto_id → tb_produtos.id
- tb_parcelas.cliente_id → tb_clientes.id
- tb_produtos.for_id → tb_fornecedores.id
- tb_vendas.cliente_id → tb_clientes.id
## Referências lógicas sem FK declarada nas migrações
- tb_produtos.criado_por → tb_funcionarios.id
- tb_produtos.atualizado_por → tb_funcionarios.id
- tb_vendas.funcionario_id → tb_funcionarios.id
- tb_vendas.desconto_autorizado_por → tb_funcionarios.id
- tb_vendas.estornado_por → tb_funcionarios.id
- tb_configuracao_desconto.atualizado_por → tb_funcionarios.id
- tb_movimentacoes_estoque.funcionario_id → tb_funcionarios.id
- tb_movimentacoes_estoque.produto_id → tb_produtos.id
- tb_movimentacoes_estoque.venda_id → tb_vendas.id
## Restrições e ressalvas
- Configuração: CHECK id=1 e limite_percentual BETWEEN 0 AND 100.
- Vendas estornadas preservam valores originais; o faturamento válido filtra status.
- Parcelas é tabela legada; não implica parcelamento implementado na RC2.
- SQLite original não equivale à RC2 MariaDB.
- Fontes: FarmaSys_Banco_Dados_V1_0.zip (schema_mariadb.sql), FarmaSys_BASE_RC1.zip (database/mysql/migration_v1_1.sql, migration_v1_1_1.sql, migration_v1_2.sql, migration_v1_2_b01.sql), FarmaSys_RC1_Comercial.zip e FarmaSys_RC2_Estornos.zip (migrações SQL).
- Confirmar constraints reais via information_schema antes de declarar equivalência física com o banco instalado.