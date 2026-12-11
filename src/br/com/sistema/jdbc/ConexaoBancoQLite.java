
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 * Esta classe é responsável por gerenciar a conexão com o banco de dados
 * utilizado no sistema de estoque.
 * Ela encapsula os detalhes da conexão e fornece um método para obter
 * uma conexão ativa com o banco SQLite.
 *
 */
package br.com.sistema.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Classe ConexaoBanco
 *
 * Esta classe é responsável por estabelecer a conexão com o banco de dados
 * SQLite. Ela utiliza um arquivo local e fornece um método público
 * para acessar a conexão.
 *
 * @author cleyton
 */
public class ConexaoBancoQLite {

    // URL de conexão com o banco de dados.
    // O banco SQLite é armazenado no diretório database do projeto.
    // O caminho é relativo ao diretório de execução do programa.
    final private String url =
            "jdbc:sqlite:database/sistemaestoque_schema_sqlite";

    /**
     * Este método tenta estabelecer uma conexão com o banco de dados.
     * Se a conexão for bem-sucedida, ele retorna um objeto Connection
     * que pode ser usado para interagir com o banco.
     * Caso ocorra uma falha na conexão, uma mensagem de erro será
     * exibida ao usuário.
     *
     * @return Connection - retorna um objeto de conexão ativa com
     * o banco de dados ou null em caso de falha.
     */
    public Connection pegarConexao() {

        try {
            // Tentativa de estabelecer a conexão com o banco SQLite.
            Connection conexao =
                    DriverManager.getConnection(url);

            // Habilita a verificação de chaves estrangeiras.
            try (java.sql.Statement stmt =
                    conexao.createStatement()) {

                stmt.execute("PRAGMA foreign_keys = ON");
            }

            return conexao;

        } catch (SQLException e) {

            // Em caso de falha, uma mensagem de erro é exibida
            // para o usuário com detalhes da exceção.
            JOptionPane.showMessageDialog(
                    null,
                    "Erro ao se conectar com o banco SQLite!\n"
                    + e.getMessage()
            );
        }

        // Se a conexão falhar, o método retorna null.
        return null;
    }
}
