PRAGMA foreign_keys = ON;

CREATE TABLE "tb_clientes" (
  "id" INTEGER PRIMARY KEY AUTOINCREMENT,
  "nome" TEXT DEFAULT NULL,
  "rg" TEXT DEFAULT NULL,
  "cpf" TEXT DEFAULT NULL,
  "email" TEXT DEFAULT NULL,
  "telefone" TEXT DEFAULT NULL,
  "celular" TEXT DEFAULT NULL,
  "cep" TEXT DEFAULT NULL,
  "endereco" TEXT DEFAULT NULL,
  "numero" INTEGER DEFAULT NULL,
  "complemento" TEXT DEFAULT NULL,
  "bairro" TEXT DEFAULT NULL,
  "cidade" TEXT DEFAULT NULL,
  "estado" TEXT DEFAULT NULL
);

CREATE TABLE "tb_fornecedores" (
  "id" INTEGER PRIMARY KEY AUTOINCREMENT,
  "nome" TEXT DEFAULT NULL,
  "cnpj" TEXT DEFAULT NULL,
  "email" TEXT DEFAULT NULL,
  "telefone" TEXT DEFAULT NULL,
  "celular" TEXT DEFAULT NULL,
  "cep" TEXT DEFAULT NULL,
  "endereco" TEXT DEFAULT NULL,
  "numero" INTEGER DEFAULT NULL,
  "complemento" TEXT DEFAULT NULL,
  "bairro" TEXT DEFAULT NULL,
  "cidade" TEXT DEFAULT NULL,
  "estado" TEXT DEFAULT NULL
);

CREATE TABLE "tb_funcionarios" (
  "id" INTEGER PRIMARY KEY AUTOINCREMENT,
  "nome" TEXT DEFAULT NULL,
  "rg" TEXT DEFAULT NULL,
  "cpf" TEXT DEFAULT NULL,
  "email" TEXT DEFAULT NULL,
  "senha" TEXT DEFAULT NULL,
  "cargo" TEXT DEFAULT NULL,
  "nivel_acesso" TEXT DEFAULT NULL,
  "telefone" TEXT DEFAULT NULL,
  "celular" TEXT DEFAULT NULL,
  "cep" TEXT DEFAULT NULL,
  "endereco" TEXT DEFAULT NULL,
  "numero" INTEGER DEFAULT NULL,
  "complemento" TEXT DEFAULT NULL,
  "bairro" TEXT DEFAULT NULL,
  "cidade" TEXT DEFAULT NULL,
  "estado" TEXT DEFAULT NULL
);

CREATE TABLE "tb_itensvendas" (
  "id" INTEGER PRIMARY KEY AUTOINCREMENT,
  "venda_id" INTEGER DEFAULT NULL,
  "produto_id" INTEGER DEFAULT NULL,
  "qtd" INTEGER DEFAULT NULL,
  "subtotal" NUMERIC DEFAULT NULL,
  FOREIGN KEY ("venda_id") REFERENCES "tb_vendas"("id"),
  FOREIGN KEY ("produto_id") REFERENCES "tb_produtos"("id")
);

CREATE TABLE "tb_parcelas" (
  "id" INTEGER PRIMARY KEY AUTOINCREMENT,
  "cliente_id" INTEGER DEFAULT NULL,
  "data_venda" TEXT DEFAULT NULL,
  "total" NUMERIC DEFAULT NULL,
  "parcela" NUMERIC DEFAULT NULL,
  "obs" TEXT DEFAULT NULL,
  "num_parcelas" INTEGER DEFAULT NULL,
  FOREIGN KEY ("cliente_id") REFERENCES "tb_clientes"("id")
);

CREATE TABLE "tb_produtos" (
  "id" INTEGER PRIMARY KEY AUTOINCREMENT,
  "descricao" TEXT DEFAULT NULL,
  "preco" NUMERIC DEFAULT NULL,
  "qtd_estoque" INTEGER DEFAULT NULL,
  "for_id" INTEGER DEFAULT NULL,
  FOREIGN KEY ("for_id") REFERENCES "tb_fornecedores"("id")
);

CREATE TABLE "tb_vendas" (
  "id" INTEGER PRIMARY KEY AUTOINCREMENT,
  "cliente_id" INTEGER DEFAULT NULL,
  "data_venda" TEXT DEFAULT NULL,
  "total_venda" NUMERIC DEFAULT NULL,
  "observacoes" text DEFAULT NULL,
  FOREIGN KEY ("cliente_id") REFERENCES "tb_clientes"("id")
);
