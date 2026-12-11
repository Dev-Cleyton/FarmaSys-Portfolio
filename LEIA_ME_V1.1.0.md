# FarmaSys V1.1.0 — candidato de teste

Pacote incremental: não contém o projeto completo, histórico Git, banco com registros ou bibliotecas. Aplicar somente em cópia do projeto original enviado. Não publicar ainda.

## Instalação local
1. Faça backup completo do projeto e do banco. Copie o projeto para uma pasta separada (ex.: FarmaSys_V1_1_TESTE).
2. Extraia os arquivos deste ZIP na raiz dessa cópia, preservando os caminhos. Substitua somente os arquivos presentes no pacote. Não altere os arquivos .form.
3. No phpMyAdmin, crie `sistemaestoque_teste`. Importe a estrutura limpa do MariaDB fornecida na etapa V1.0, ou uma cópia com dados exclusivamente fictícios. Nunca utilize o banco de produção nesta etapa.
4. Selecione o banco de teste e execute `database/mysql/migration_v1_1.sql`. A coluna senha passa a aceitar 255 caracteres. Não execute no banco original. Não volte a usar a aplicação antiga no banco migrado.
5. Configure um usuário MariaDB próprio de teste, com permissões somente no banco de teste. Configure DB_URL, DB_USER, DB_PASSWORD no ambiente que inicia a IDE. O .env.example é documentação, não é carregado automaticamente.
6. Para testar contas legadas, crie dois registros fictícios (ADMINISTRADOR e USUARIO) no banco de teste com senhas temporárias fortes e emails exclusivos. Ative FARMASYS_LEGACY_MIGRATION=true apenas durante a migração. O primeiro login válido converte a senha para PBKDF2. Desative a variável e reinicie a aplicação após migrar todas as contas. Senhas antigas não migradas deixam de autenticar. Não use senhas reais ou reutilizadas.
7. Abra a cópia no NetBeans, Clean and Build, execute FormularioLogin. O projeto continua com alvo Java 8; o teste foi feito com JDK 21.

## Testes locais obrigatórios
- Administrador: login válido, menus existentes.
- Usuário comum: login válido, menus restritos conforme regra original.
- Senha incorreta: rejeição; email inexistente, duplicado ou nível inválido: rejeição.
- Migração: SELECT id, CHAR_LENGTH(senha) AS tamanho, CASE WHEN senha LIKE 'pbkdf2-sha256$%' THEN 'HASH' ELSE 'LEGADO' END AS estado FROM tb_funcionarios; não envie hashes ou senhas.
- Desativar migração: conta convertida autentica; conta legada não autentica.
- Cadastrar funcionário com senha nova; editar sem senha (mantém anterior); editar com senha nova (substitui anterior); conferir que listagem e seleção não exibem senha nem hash.
- Testar relatório de funcionários; campo de senha recebe NULL na fonte de dados alterada. Relatório legado e caminhos absolutos ainda exigem revisão.
- Confirmar que credenciais reais antigas foram trocadas, se usadas. Não fazer push. Há literais não vazios de usuário e senha em duas classes JDBC no commit 52480be; histórico completo ainda não sanitizado.

## Evidências do ambiente de desenvolvimento
- Apache Ant clean jar: BUILD SUCCESSFUL, 7 segundos, JDK 21.0.12.1, alvo 8; avisos de depreciação e configuração do compilador.
- PasswordHashTest: PASS, 8 verificações, compilado com javac --release 8 e executado no JDK 21.
- Não testado: login real, migração em MariaDB, execução em Java 8, relatórios, RMI, autorização de servidor e concorrência.
- A V1.1.0 não implementa segurança integral: menus não equivalem a autorização, RMI precisa de revisão, senhas antigas fracas devem ser trocadas, e o histórico público precisa de tratamento. SQLite não suportado por esta migração (SQL BINARY do MariaDB).
- Mantida a coluna visual de senha vazia para preservar índices e formulários NetBeans. Não houve alteração de design, de branches nem de repositório remoto.
