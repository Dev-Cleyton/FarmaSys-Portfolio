package br.com.sistema.dao;
import br.com.sistema.jdbc.ConexaoBanco;
import br.com.sistema.security.SessaoUsuario;
import java.sql.*;

/** Entrada incremental, com bloqueio de linha e trilha de auditoria atomica. */
public final class EstoqueTransacional {
    private EstoqueTransacional() {}
    static int novoSaldo(int anterior, int quantidade) {
        if (anterior < 0 || quantidade <= 0) throw new IllegalArgumentException("Quantidade ou saldo invalido.");
        return Math.addExact(anterior, quantidade);
    }
    static String validarMotivo(String motivo) {
        if (motivo == null || motivo.trim().isEmpty() || motivo.trim().length()>255) throw new IllegalArgumentException("Motivo obrigatorio, ate 255 caracteres.");
        return motivo.trim();
    }
    public static int entrada(int id, int quantidade, String motivo) throws SQLException {
        int autor = SessaoUsuario.exigirAdmin();
        motivo=validarMotivo(motivo);
        if(id<=0 || quantidade<=0) throw new IllegalArgumentException("Produto ou quantidade invalida.");
        try(Connection c=new ConexaoBanco().pegarConexao()) {
            if(c==null) throw new SQLException("Conexao indisponivel.");
            c.setAutoCommit(false);
            try {
                int anterior;
                try(PreparedStatement p=c.prepareStatement("SELECT qtd_estoque FROM tb_produtos WHERE id=? FOR UPDATE")) {
                    p.setInt(1,id);
                    try(ResultSet r=p.executeQuery()) { if(!r.next()) throw new SQLException("Produto inexistente."); anterior=r.getInt(1); if(r.wasNull()) throw new SQLException("Saldo nulo."); }
                }
                int saldo=novoSaldo(anterior,quantidade);
                if(SessaoUsuario.exigirAdmin()!=autor) throw new SecurityException("Sessao alterada.");
                try(PreparedStatement p=c.prepareStatement("UPDATE tb_produtos SET qtd_estoque=?, atualizado_por=?, atualizado_em=CURRENT_TIMESTAMP WHERE id=?")) {
                    p.setInt(1,saldo);p.setInt(2,autor);p.setInt(3,id);if(p.executeUpdate()!=1)throw new SQLException("Estoque nao atualizado.");
                }
                try(PreparedStatement p=c.prepareStatement("INSERT INTO tb_movimentacoes_estoque(produto_id,venda_id,funcionario_id,quantidade,saldo_anterior,saldo_posterior,motivo) VALUES (?,NULL,?,?,?,?,?)")) {
                    p.setInt(1,id);p.setInt(2,autor);p.setInt(3,quantidade);p.setInt(4,anterior);p.setInt(5,saldo);p.setString(6,motivo);if(p.executeUpdate()!=1)throw new SQLException("Movimentacao nao registrada.");
                }
                c.commit();return saldo;
            }catch(SQLException|RuntimeException e){try{c.rollback();}catch(SQLException r){e.addSuppressed(r);}throw e;}
        }
    }
}
