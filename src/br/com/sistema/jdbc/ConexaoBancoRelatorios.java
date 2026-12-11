
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sistema.jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author cleyton
 */
public class ConexaoBancoRelatorios {

    // URL de conexão com o banco de dados.
    // No exemplo, a URL aponta para o banco "sistemaestoque" no servidor local.
    // A URL agora é configurada pela variável de ambiente DB_URL,
    // utilizando a classe ConexaoBanco.

    // Nome de usuário para autenticação no banco de dados.
    // No exemplo original, o usuário era definido diretamente no código.
    // Agora o usuário é obtido da variável de ambiente DB_USER.

    // Senha para autenticação no banco de dados.
    // No exemplo original, a senha era definida diretamente no código.
    // Agora a senha é obtida da variável de ambiente DB_PASSWORD,
    // evitando a exposição de credenciais no código-fonte.

    // Objeto responsável por armazenar a conexão ativa com o banco.
    private Connection conexao;
    
    // Objeto utilizado para executar instruções SQL.
    public Statement statement;

    // Objeto utilizado para armazenar os resultados das consultas SQL.
    public ResultSet resultSet;

    /**
     * Este método tenta estabelecer uma conexão com o banco de dados MySQL.
     * A conexão é realizada utilizando a classe ConexaoBanco, que centraliza
     * as configurações de acesso ao banco.
     *
     * @return true se a conexão for realizada com sucesso;
     *         false caso contrário.
     */
    public boolean conecta() {

        // Inicialmente, considera que a conexão não foi estabelecida.
        boolean resultado = false;

        try {

            // Obtém a conexão utilizando a classe ConexaoBanco.
            conexao = new ConexaoBanco().pegarConexao();
            //conexao = new ConexaoBancoQLite().pegarConexao();

            // Verifica se a conexão foi estabelecida corretamente.
            if (conexao != null && !conexao.isClosed()) {
                resultado = true;
            }

        } catch (SQLException e) {

            // Em caso de falha, uma mensagem de erro é exibida.
            JOptionPane.showMessageDialog(
                    null,
                    "Erro na minha fonte de dados: "
            );

            resultado = false;
        }

        return resultado;
    }

    /**
     * Este método encerra a conexão com o banco de dados.
     * Também libera os recursos utilizados pelas consultas SQL.
     */
    public void desconecta() {

        try {

            // Fecha o resultado da consulta, caso esteja aberto.
            if (resultSet != null && !resultSet.isClosed()) {
                resultSet.close();
            }

            // Fecha o objeto responsável pela execução dos comandos SQL.
            if (statement != null && !statement.isClosed()) {
                statement.close();
            }

            // Fecha a conexão com o banco de dados.
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();

                JOptionPane.showMessageDialog(
                        null,
                        "Banco fechado!"
                );
            }

        } catch (SQLException e) {

            // Em caso de erro, informa que não foi possível
            // desconectar corretamente do banco.
            JOptionPane.showMessageDialog(
                    null,
                    "Erro ao desconectar ao banco de dados! "
            );
        }
    }

    /**
     * Este método executa uma consulta SQL no banco de dados.
     * O resultado da consulta é armazenado no objeto resultSet.
     *
     * @param sql Comando SQL que será executado.
     */
    public void executeSQL(String sql) {

        try {

            // Verifica se existe uma conexão ativa com o banco de dados.
            if (conexao == null || conexao.isClosed()) {

                JOptionPane.showMessageDialog(
                        null,
                        "Erro: não existe conexão ativa com o banco!"
                );

                return;
            }

            // Libera o resultado anterior, caso exista.
            if (resultSet != null && !resultSet.isClosed()) {
                resultSet.close();
            }

            // Libera o Statement anterior, caso exista.
            if (statement != null && !statement.isClosed()) {
                statement.close();
            }

            // Cria o objeto responsável por executar consultas SQL.
            statement = conexao.createStatement(
                    ResultSet.TYPE_SCROLL_SENSITIVE,
                    ResultSet.CONCUR_READ_ONLY
            );

            // Executa a consulta SQL informada.
            resultSet = statement.executeQuery(sql);

        } catch (SQLException e) {

            // Em caso de falha na consulta, exibe uma mensagem de erro.
            JOptionPane.showMessageDialog(
                    null,
                    "Erro de SQL: "
            );
        }
    }
}
