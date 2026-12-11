# FarmaSys — Sistema de Gestão para Farmácias

![Java](https://img.shields.io/badge/Java-8-orange)
![MariaDB](https://img.shields.io/badge/MariaDB-Database-blue)
![NetBeans](https://img.shields.io/badge/NetBeans-IDE-green)
![Version](https://img.shields.io/badge/Version-1.2.0--RC2-blue)
![Status](https://img.shields.io/badge/Status-Pre--release-yellow)

## Sobre o projeto

Sistema desktop de gestão comercial para farmácias,
desenvolvido em Java Swing, utilizando JDBC, MariaDB,
Apache Ant e JasperReports.

O projeto demonstra a aplicação de conceitos de
engenharia de software, segurança, banco de dados,
programação orientada a objetos e controle transacional.

## Funcionalidades

- Autenticação com senhas protegidas por hash.
- Controle de acesso por perfil de usuário.
- Cadastro de clientes, funcionários e fornecedores.
- Cadastro e consulta de produtos.
- Ponto de vendas (PDV).
- Pagamentos em dinheiro, cartão, cheque e mistos.
- Cálculo de troco.
- Descontos percentuais e em reais.
- Controle transacional de estoque.
- Entrada de mercadorias com justificativa.
- Estorno integral de vendas.
- Histórico e posição diária de vendas.
- Emissão de cupons não fiscais e segunda via.
- Rastreabilidade das operações comerciais.

## Arquitetura

A aplicação utiliza uma organização em camadas:

- View: interfaces Java Swing.
- Model: entidades de negócio.
- DAO: acesso e operações no banco de dados.
- JDBC: gerenciamento de conexões.
- Security: autenticação e autorização.
- Relatórios: documentos JasperReports.

## Banco de dados

O banco utiliza MariaDB e possui nove tabelas
no modelo acumulado da versão RC2.

![Diagrama do banco](docs/FarmaSys_DER_RC2.svg)

[Documentação e evolução do banco](docs/FarmaSys_Evolucao_Banco.md)

## Tecnologias

| Tecnologia | Aplicação |
|---|---|
| Java | Linguagem principal |
| Swing | Interface gráfica |
| JDBC | Persistência |
| MariaDB | Banco de dados |
| Apache Ant | Compilação |
| NetBeans | Desenvolvimento |
| JasperReports | Relatórios |
| Git | Controle de versões |

## Homologação

A versão RC2 foi submetida a testes funcionais
em ambiente local, utilizando dados de teste.

| Indicador | Resultado |
|---|---:|
| Vendas registradas | 10 |
| Vendas válidas | 8 |
| Vendas estornadas | 2 |
| Movimentações de estoque | 12 |
| Estoque final | 973 |
| Total líquido válido | R$ 1.037,00 |
| Testes manuais finais RC2 | 5/5 aprovados |

## Documentação

- [Instalação](INSTALL.md)
- [Histórico de versões](CHANGELOG.md)
- [Segurança](SECURITY.md)
- [Modelo de dados](docs/FarmaSys_Evolucao_Banco.md)

## Status

Versão candidata à publicação: v1.2.0-rc2.

Projeto educacional e de portfólio.
Não homologado para operação comercial ou fiscal real.

Os testes avançados de rollback e concorrência
permanecem pendentes.

## Desenvolvimento futuro

- Suporte integrado ao SQLite.
- Modernização das dependências.
- Evolução da arquitetura distribuída RMI.
- Integração PIX.
- Modernização da interface.

## Autor

Cleyton Junior dos Santos

Projeto de desenvolvimento de software e portfólio
em Engenharia da Computação.
