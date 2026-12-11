package br.com.sistema.dao;
import br.com.sistema.jdbc.ConexaoBanco;
import br.com.sistema.security.SessaoUsuario;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.*;

/** Configuracao persistida; ausencia de registro bloqueia a concessao. */
public final class ConfiguracaoDesconto {
    private ConfiguracaoDesconto() {}
    static BigDecimal validar(BigDecimal limite) {
        if(limite==null) throw new IllegalArgumentException("Limite obrigatorio.");
        limite=limite.setScale(2,RoundingMode.UNNECESSARY);
        if(limite.signum()<0 || limite.compareTo(new BigDecimal("100"))>0)
            throw new IllegalArgumentException("Limite deve estar entre 0 e 100%.");
        return limite;
    }
    static BigDecimal ler(Connection c, boolean bloquear) throws SQLException {
        try(PreparedStatement p=c.prepareStatement("SELECT limite_percentual FROM tb_configuracao_desconto WHERE id=1"+(bloquear?" FOR UPDATE":"")); ResultSet r=p.executeQuery()) {
            if(!r.next()) throw new SQLException("Configuracao de desconto ausente.");
            return validar(r.getBigDecimal(1));
        }
    }
    public static BigDecimal consultar() throws SQLException {
        SessaoUsuario.exigirAdmin();
        try(Connection c=new ConexaoBanco().pegarConexao()) {
            if(c==null) throw new SQLException("Conexao indisponivel.");
            return ler(c,false);
        }
    }
    public static void alterar(BigDecimal limite) throws SQLException {
        int autor=SessaoUsuario.exigirAdmin();
        limite=validar(limite);
        try(Connection c=new ConexaoBanco().pegarConexao()) {
            if(c==null) throw new SQLException("Conexao indisponivel.");
            try(PreparedStatement p=c.prepareStatement("UPDATE tb_configuracao_desconto SET limite_percentual=?, atualizado_por=?, atualizado_em=CURRENT_TIMESTAMP WHERE id=1")) {
                if(SessaoUsuario.exigirAdmin()!=autor) throw new SecurityException("Sessao alterada.");
                p.setBigDecimal(1,limite);p.setInt(2,autor);
                if(p.executeUpdate()!=1) throw new SQLException("Configuracao nao atualizada.");
            }
        }
    }
}
