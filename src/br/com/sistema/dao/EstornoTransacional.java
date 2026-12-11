package br.com.sistema.dao;
import br.com.sistema.jdbc.ConexaoBanco;
import br.com.sistema.security.SessaoUsuario;
import java.sql.*;
import java.util.*;

/** Estorno integral local; não executa devolução bancária. */
public final class EstornoTransacional {
 private EstornoTransacional() {}
 public static void estornar(int venda, String motivo, boolean retornar) throws SQLException {
  int autor= SessaoUsuario.exigirAdmin();
  motivo=EstoqueTransacional.validarMotivo(motivo);
  if(venda<=0) throw new IllegalArgumentException("Venda inválida.");
  try(Connection c=new ConexaoBanco().pegarConexao()) {
   if(c==null) throw new SQLException("Conexão indisponível.");
   c.setAutoCommit(false);
   try {
    try(PreparedStatement p=c.prepareStatement("SELECT status_venda FROM tb_vendas WHERE id=? FOR UPDATE")) {
     p.setInt(1,venda);try(ResultSet r=p.executeQuery()) {if(!r.next()||!"CONCLUIDA".equals(r.getString(1))) throw new SQLException("Venda inexistente ou já estornada.");}
    }
    TreeMap<Integer,Integer> itens=new TreeMap<>();
    try(PreparedStatement p=c.prepareStatement("SELECT produto_id,qtd FROM tb_itensvendas WHERE venda_id=? ORDER BY produto_id")) {
     p.setInt(1,venda);try(ResultSet r=p.executeQuery()){while(r.next()){int id=r.getInt(1),q=r.getInt(2);if(id<=0||q<=0||r.wasNull())throw new SQLException("Item inválido.");itens.merge(id,q,Math::addExact);}}
    }
    if(itens.isEmpty())throw new SQLException("Venda sem itens.");
    if(retornar) for(Map.Entry<Integer,Integer> i:itens.entrySet()) {
     int id=i.getKey(),q=i.getValue(),anterior;
     try(PreparedStatement p=c.prepareStatement("SELECT qtd_estoque FROM tb_produtos WHERE id=? FOR UPDATE")) {
      p.setInt(1,id);try(ResultSet r=p.executeQuery()){if(!r.next())throw new SQLException("Produto inexistente.");anterior=r.getInt(1);if(r.wasNull())throw new SQLException("Saldo nulo.");}
     }
     int saldo=EstoqueTransacional.novoSaldo(anterior,q);
     try(PreparedStatement p=c.prepareStatement("UPDATE tb_produtos SET qtd_estoque=?, atualizado_por=?, atualizado_em=CURRENT_TIMESTAMP WHERE id=?")) {
      p.setInt(1,saldo);p.setInt(2,autor);p.setInt(3,id);if(p.executeUpdate()!=1)throw new SQLException("Estoque não atualizado.");
     }
     try(PreparedStatement p=c.prepareStatement("INSERT INTO tb_movimentacoes_estoque(produto_id,venda_id,funcionario_id,quantidade,saldo_anterior,saldo_posterior,motivo) VALUES (?,?,?,?,?,?,?)")) {
      p.setInt(1,id);p.setInt(2,venda);p.setInt(3,autor);p.setInt(4,q);p.setInt(5,anterior);p.setInt(6,saldo);p.setString(7,motivo);if(p.executeUpdate()!=1)throw new SQLException("Movimentação não registrada.");
     }
    }
    if(SessaoUsuario.exigirAdmin()!=autor)throw new SecurityException("Sessão alterada.");
    try(PreparedStatement p=c.prepareStatement("UPDATE tb_vendas SET status_venda='ESTORNADA', estornado_por=?, estornado_em=CURRENT_TIMESTAMP, motivo_estorno=?, estoque_devolvido=? WHERE id=? AND status_venda='CONCLUIDA'")) {
     p.setInt(1,autor);p.setString(2,motivo);p.setBoolean(3,retornar);p.setInt(4,venda);if(p.executeUpdate()!=1)throw new SQLException("Estorno não registrado.");
    }
    c.commit();
   }catch(SQLException|RuntimeException e){try{c.rollback();}catch(SQLException r){e.addSuppressed(r);}throw e;}
  }
 }
}
