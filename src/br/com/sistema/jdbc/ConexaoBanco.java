
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 * Esta classe é responsável por gerenciar a conexão com o banco de dados MySQL utilizado no sistema de estoque.
 * Ela encapsula os detalhes de conexão, como URL, usuário e senha, e fornece um método para obter uma conexão ativa com o banco.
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
 * MySQL. Ela utiliza os detalhes de conexão definidos como variáveis de
 * ambiente e fornece um método público para acessar a conexão.
 *
 * @author cleyton
 */
public class ConexaoBanco {

    // URL de conexão com o banco de dados.
    // A URL é obtida da variável de ambiente DB_URL.
    // Exemplo: jdbc:mysql://localhost:3306/sistemaestoque
    final private String url = System.getenv("DB_URL");

    // Nome de usuário para autenticação no banco de dados.
    // O usuário é obtido da variável de ambiente DB_USER.
    // Recomenda-se utilizar um usuário específico para o sistema.
    final private String usuario = System.getenv("DB_USER");

    // Senha para autenticação no banco de dados.
    // A senha é obtida da variável de ambiente DB_PASSWORD.
    // Dessa forma, a senha não fica exposta no código-fonte.
    final private String senha = System.getenv("DB_PASSWORD");

    /**
     * Este método tenta estabelecer uma conexão com o banco de dados usando as
     * credenciais fornecidas. Se a conexão for bem-sucedida, ele retorna um
     * objeto Connection que pode ser usado para interagir com o banco. Caso
     * ocorra uma falha na conexão, uma mensagem de erro será exibida ao
     * usuário.
     *
     * @return Connection - retorna um objeto de conexão ativa com o banco de
     * dados ou null em caso de falha.
     */
    public Connection pegarConexao() {
        try {
            
            // Verifica se as variáveis de ambiente necessárias foram configuradas.
            // Isso evita tentar estabelecer conexão com informações inexistentes.
            if (url == null || url.trim().isEmpty()
                    || usuario == null || usuario.trim().isEmpty()
                    || senha == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Erro: configure as variáveis de ambiente "
                        + "DB_URL, DB_USER e DB_PASSWORD."
                );

                // Se alguma configuração estiver ausente, retorna null.
                return null;
            }

            // Tentativa de estabelecer a conexão com o banco de dados
            // usando a URL, usuário e senha fornecidos.
            return DriverManager.getConnection(url, usuario, senha);

        } catch (SQLException e) {

            // Em caso de falha, uma mensagem de erro é exibida para o usuário
            // com detalhes sobre a exceção ocorrida.
            JOptionPane.showMessageDialog(
                    null,
                    "Erro ao se conectar com o banco de dados!\n"
            );
        }

        // Se a conexão falhar, o método retorna null.
        return null;
    }
}
