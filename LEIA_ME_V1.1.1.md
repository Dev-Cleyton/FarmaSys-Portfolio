# FarmaSys V1.1.1 — revisão local de permissões

Base: projeto original + patch V1.1.0. Aplicar somente sobre a cópia da V1.1.0. Não aplicar ao original nem publicar ainda.

## Instalação
1. Fechar a aplicação. Copiar a V1.1.0 para uma pasta nova FarmaSys_V1.1.1, sob o diretório Versoes. Preservar a V1.1.0.
2. Extrair este ZIP diretamente na nova pasta, substituindo os arquivos correspondentes.
3. Fazer backup do banco de testes. Como administrador do phpMyAdmin, executar database/mysql/migration_v1_1_1.sql somente em sistemaestoque_teste. O script é específico de MariaDB e não altera o banco original. DDL faz commit implícito.
4. Compilar com ant -Dsource.encoding=UTF-8 clean jar. Executar apenas com DB_URL=jdbc:mysql://localhost:3306/sistemaestoque_teste, DB_USER=farmasys_teste, DB_PASSWORD informada localmente e FARMASYS_LEGACY_MIGRATION=false.

## Alterações
- SessaoUsuario conserva id, nome e papel autenticado; negar operações administrativas sem sessão ou com perfil comum.
- Interface: esconder menu de funcionários, fornecedores, estoque e formulário de produtos para usuário comum; consulta de produtos permanece somente leitura; excluir cliente desabilitado.
- DAO: verificar administrador antes de cadastro, edição, exclusão e ajuste manual de produtos, exclusão de cliente e alterações de funcionários/fornecedores.
- Troca de usuário: limpar sessão e fechar janelas existentes, inclusive PDV e histórico independentes.
- Campos criado_por/criado_em e atualizado_por/atualizado_em persistidos nas operações administrativas de produto. ID vem da sessão, não do formulário. IDs históricos são mantidos sem FK nesta revisão para não impedir exclusão de funcionários; não preencher registros legados. Não é trilha imutável, nem registra exclusões ou vendas.
- Adicionar link_imagem, campo que o INSERT já exigia, mas faltava no schema MariaDB original.
- Campo de desconto já era não editável. Carrinho agora não permite edição direta de células (todos os perfis); não foi criado motor de descontos.
- Formulário de senha dos funcionários já usa JPasswordField na V1.1.0.

## Testes locais obrigatórios (dados fictícios)
- Login administrador e funcionário com migração false, senha inválida rejeitada.
- Administrador: cadastrar fornecedor e produto, editar produto, conferir IDs e datas; testar estoque e exclusão em registros descartáveis.
- Funcionário: Ctrl+F/G/N/P bloqueados, Ctrl+M consulta sem edição, exclusão de cliente desabilitada, carrinho não editável, desconto indisponível, PDV acessível.
- Troca de administrador para funcionário com janelas abertas: nenhuma janela antiga deve permanecer; menus do novo perfil corretos.
- Cadastro/edição de funcionário e relatório sem senhas expostas.
- Verificar ausência de alterações no banco original.

## Limitações
Build Ant e testes de unidade de sessão/hash executados em OpenJDK 21; compilação do projeto alvo Java 8, mas execução no JDK 8 não confirmada. Sem MariaDB ativo neste ambiente, migração e CRUD não testados. Controle local de sessão não é barreira contra quem controla a JVM ou credenciais JDBC. RMI experimental: as operações DAO restritas exigem sessão administrativa local e podem ser negadas no servidor independente; não iniciar servidor RMI nesta revisão. Autorização remota e transações de vendas/estoque serão tratadas nas etapas previstas. Auditoria completa de operações e descontos administrativos ainda pendentes. Nenhuma publicação GitHub realizada.
