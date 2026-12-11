# Segurança

## Controles implementados

- Hash de senhas com PBKDF2 e salt.
- Credenciais JDBC por variáveis de ambiente.
- Controle de acesso por perfil.
- Validação de operações administrativas.
- Uso de transações nas operações comerciais.
- Rastreabilidade de descontos e estornos.

## Limitações conhecidas

- Dependências legadas precisam de atualização.
- Testes reais de concorrência permanecem pendentes.
- Testes de rollback induzido permanecem pendentes.
- A autorização local não substitui controles
  de segurança no servidor de banco de dados.
- O estorno interno não realiza devolução bancária.
- O projeto não possui homologação fiscal.

## Proteção de informações

Não publique:

- Senhas e tokens.
- Arquivos .env reais.
- Backups contendo dados pessoais.
- Bancos de dados de produção.
- Logs com informações confidenciais.

## Uso recomendado

Ambiente educacional, demonstração e desenvolvimento.

Não utilizar em produção sem uma avaliação adicional
de segurança, dependências e conformidade.
