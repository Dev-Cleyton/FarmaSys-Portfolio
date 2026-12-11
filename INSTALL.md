# Instalação do FarmaSys

## Ambiente utilizado

- Windows 10.
- NetBeans 24.
- JDK 22 para compilação.
- Compatibilidade pretendida com Java 8.
- Apache Ant 1.10.15.
- MariaDB.
- JasperReports 5.6.0.

## Dependências

As bibliotecas de terceiros não estão incluídas
nesta cópia de publicação.

A configuração de dependências e as respectivas
licenças precisam ser verificadas antes da distribuição.

## Banco de dados

A pasta database/mysql contém as migrações versionadas.

Ordem:

1. migration_v1_1.sql
2. migration_v1_1_1.sql
3. migration_v1_2.sql
4. migration_v1_2_b01.sql
5. migration_v1_2_rc1.sql
6. migration_v1_2_rc2.sql

As migrações pressupõem a existência do esquema
MySQL/MariaDB original compatível.

Não execute diretamente em um banco de produção.

## Configuração

Utilize as variáveis de ambiente:

- DB_URL
- DB_USER
- DB_PASSWORD
- FARMASYS_LEGACY_MIGRATION

Nunca registre senhas reais no Git.

## Compilação

Após configurar o banco e as bibliotecas:

    ant -Dsource.encoding=UTF-8 clean jar

## Execução

    java -jar dist/sistema_farmacia.jar

## Limitação atual

A instalação reproduzível a partir de um clone limpo
ainda não foi homologada.
