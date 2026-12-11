# FarmaSys V1.1.2 — JasperReports Path Fix
Aplicar somente sobre uma copia da V1.1.1. Nenhuma migracao SQL necessaria.
Sete classes passam a carregar modelos do classpath via RecursosRelatorio, com fechamento do stream. Sete modelos usam URL do logotipo no classpath. O modelo de funcionarios e a consulta Java nao incluem senha.
Os sete modelos foram recompilados com JasperReports 5.6.0 e compilador JRJavacCompiler no JDK 21; o compilador JDT antigo falhou nesse JDK. Build Ant e carregamento dos sete avaliadores do JAR aprovados. Execucao com MariaDB, renderizacao real e compatibilidade Java 8 pendentes; os modelos recompilados podem exigir o JDK moderno (testar com JDK 22 local).
Nao atualizar bibliotecas nesta revisao. Nao iniciar RMI. Usar somente sistemaestoque_teste e migracao de senhas desativada.
Testar relatorios de fornecedores, funcionarios, produtos, clientes e, quando existirem vendas de teste, vendas, historico e segunda via. Nao realizar vendas nesta revisao apenas para gerar dados; a integridade comercial sera tratada na V1.2.
