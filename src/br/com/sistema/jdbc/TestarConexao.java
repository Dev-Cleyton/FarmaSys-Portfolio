
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package br.com.sistema.jdbc;

import java.awt.HeadlessException;
import javax.swing.JOptionPane;

/**
 *
 * @author cleyton
 */
public class TestarConexao {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.err.println("ola");
        // Cria o objeto responsável por gerenciar a conexão
        // com o banco de dados MySQL.
        ConexaoBancoRelatorios banco = new ConexaoBancoRelatorios();

        try {

            //new ConexaoBanco().pegarConexao();

            // Tenta estabelecer uma conexão com o banco de dados.
            // O método conecta() retorna true quando a conexão
            // é estabelecida corretamente.
            boolean conectado = banco.conecta();

            // Verifica se a conexão foi realizada com sucesso.
            if (conectado) {

                JOptionPane.showMessageDialog(
                        null,
                        "Conectado com sucesso ao banco de dados!"
                );

                // Encerra a conexão após realizar o teste.
                banco.desconecta();

            } else {

                // Informa ao usuário que não foi possível
                // estabelecer a conexão com o MySQL.
                JOptionPane.showMessageDialog(
                        null,
                        "Não foi possível conectar ao banco de dados!\n"
                        + "Verifique as variáveis de ambiente:\n"
                        + "DB_URL, DB_USER e DB_PASSWORD."
                );
            }

        } catch (HeadlessException erro) {

            // Exibe uma mensagem caso ocorra um erro
            // relacionado à interface gráfica.
            JOptionPane.showMessageDialog(
                    null,
                    "Erro ao tentar conectar com o banco de dados: "
                    + erro.getMessage()
            );
        }
    }
}
