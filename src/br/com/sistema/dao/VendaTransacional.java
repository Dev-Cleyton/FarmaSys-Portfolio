package br.com.sistema.dao;
import br.com.sistema.jdbc.ConexaoBanco;
import br.com.sistema.security.SessaoUsuario;
import java.sql.*;
import java.math.*;
import java.util.*;

/** Venda local atomica; pagamentos informados pelo operador, sem integracao bancaria. */
public final class VendaTransacional {
    public static BigDecimal dinheiro(String texto) {
        String s=texto.trim().replace(',', '.');
        if (!s.matches("[0-9]+(\\.[0-9]{1,2})?")) throw new IllegalArgumentException("Valor monetario invalido.");
        return new BigDecimal(s).setScale(2);
    }
    public static BigDecimal pagamento(String texto) {
        return texto.trim().isEmpty() ? new BigDecimal("0.00") : dinheiro(texto);
    }
    public static BigDecimal calcularTroco(BigDecimal total, BigDecimal cash, BigDecimal card, BigDecimal cheque) {
        if(total.signum()<=0 || cash.signum()<0 || card.signum()<0 || cheque.signum()<0)
            throw new IllegalArgumentException("Valores de pagamento invalidos.");
        BigDecimal troco=cash.add(card).add(cheque).subtract(total);
        if(troco.signum()<0) throw new IllegalArgumentException("Pagamento insuficiente.");
        if(troco.compareTo(cash)>0) throw new IllegalArgumentException("Cartao e cheque nao podem gerar troco.");
        return troco.setScale(2);
    }
    static boolean mesmaPrevia(DescontoVenda.Resultado a, DescontoVenda.Resultado b) {
        return a.administrador==b.administrador && a.tipo==b.tipo
            && a.bruto.compareTo(b.bruto)==0 && a.desconto.compareTo(b.desconto)==0
            && a.liquido.compareTo(b.liquido)==0 && a.limite.compareTo(b.limite)==0
            && a.solicitado.compareTo(b.solicitado)==0;
    }
    public static final class Item {
        public final int id, qtd; public final BigDecimal preco;
        public Item(int id,int qtd,BigDecimal preco){if(id<=0||qtd<=0||preco.signum()<0)throw new IllegalArgumentException("Item invalido.");this.id=id;this.qtd=qtd;this.preco=preco;}
    }
    public static int concluir(int cliente, List<Item> itens, BigDecimal cash, BigDecimal card, BigDecimal cheque, String obs) throws SQLException {
        return concluir(cliente,itens,cash,card,cheque,obs,null);
    }
    /** Revalida o desconto sob o mesmo bloqueio da venda. Sem desconto: null. */
    public static int concluir(int cliente, List<Item> itens, BigDecimal cash, BigDecimal card, BigDecimal cheque, String obs, DescontoVenda.Resultado previa) throws SQLException {
        if(previa!=null) SessaoUsuario.exigirAdmin();
        int autor=SessaoUsuario.exigirAutenticado();
        if(cliente<=0||itens.isEmpty()) throw new IllegalArgumentException("Cliente e carrinho obrigatorios.");
        if(cash.signum()<0||card.signum()<0||cheque.signum()<0)throw new IllegalArgumentException("Pagamento negativo.");
        TreeMap<Integer,Item> agrupados=new TreeMap<>();
        for(Item i:itens){Item old=agrupados.get(i.id);if(old!=null&&old.preco.compareTo(i.preco)!=0)throw new IllegalArgumentException("Precos divergentes no carrinho.");agrupados.put(i.id,new Item(i.id,old==null?i.qtd:Math.addExact(old.qtd,i.qtd),i.preco));}
        try(Connection c=new ConexaoBanco().pegarConexao()){
            if(c==null)throw new SQLException("Conexao indisponivel.");
            c.setAutoCommit(false);
            try {
                BigDecimal total=BigDecimal.ZERO; Map<Integer,Integer> saldos=new HashMap<>();
                for(Item i:agrupados.values()){
                    try(PreparedStatement p=c.prepareStatement("SELECT preco,qtd_estoque FROM tb_produtos WHERE id=? FOR UPDATE")){
                        p.setInt(1,i.id);try(ResultSet r=p.executeQuery()){
                            if(!r.next())throw new SQLException("Produto inexistente: "+i.id);
                            BigDecimal preco=r.getBigDecimal(1);int saldo=r.getInt(2);
                            if(r.wasNull()||preco==null||preco.compareTo(i.preco)!=0||saldo<i.qtd)throw new SQLException("Preco ou estoque mudou. Revise o carrinho: "+i.id);
                            saldos.put(i.id,saldo);total=total.add(preco.multiply(BigDecimal.valueOf(i.qtd)));
                        }
                    }
                }
                BigDecimal bruto=total.setScale(2,RoundingMode.UNNECESSARY);
                DescontoVenda.Resultado desconto=null;
                if (previa!=null) {
                    BigDecimal limite=ConfiguracaoDesconto.ler(c,true);
                    desconto=DescontoVenda.calcular(bruto,previa.tipo,previa.solicitado,limite);
                    if (autor!=desconto.administrador || !mesmaPrevia(previa,desconto))
                        throw new IllegalArgumentException("Desconto, sessao ou limite mudou. Revise o carrinho.");
                    total=desconto.liquido;
                }
                if (SessaoUsuario.exigirAutenticado()!=autor) throw new SecurityException("Sessao alterada.");
                BigDecimal troco=calcularTroco(total,cash,card,cheque);
                int venda;
                try(PreparedStatement p=c.prepareStatement("INSERT INTO tb_vendas(cliente_id,data_venda,total_venda,observacoes,funcionario_id,valor_dinheiro,valor_cartao,valor_cheque,troco,valor_bruto,valor_desconto,tipo_desconto,percentual_desconto,desconto_autorizado_por,desconto_autorizado_em,limite_desconto_aplicado,desconto_solicitado) VALUES (?,CURRENT_TIMESTAMP,?,?,?,?,?,?,?,?,?,?,?,?,CASE WHEN ? IS NULL THEN NULL ELSE CURRENT_TIMESTAMP END,?,?)",Statement.RETURN_GENERATED_KEYS)){
                    p.setInt(1,cliente);p.setBigDecimal(2,total);p.setString(3,obs);p.setInt(4,autor);p.setBigDecimal(5,cash);p.setBigDecimal(6,card);p.setBigDecimal(7,cheque);p.setBigDecimal(8,troco);
                    p.setBigDecimal(9,bruto);
                    p.setBigDecimal(10,desconto==null?new BigDecimal("0.00"):desconto.desconto);
                    p.setString(11,desconto==null?"NENHUM":desconto.tipo.name());
                    if(desconto!=null && desconto.tipo==DescontoVenda.Tipo.PERCENTUAL) p.setBigDecimal(12,desconto.solicitado); else p.setNull(12,Types.DECIMAL);
                    if(desconto==null){p.setNull(13,Types.INTEGER);p.setNull(14,Types.INTEGER);p.setNull(15,Types.DECIMAL);p.setNull(16,Types.DECIMAL);}
                    else {p.setInt(13,desconto.administrador);p.setInt(14,desconto.administrador);p.setBigDecimal(15,desconto.limite);p.setBigDecimal(16,desconto.solicitado);}
                    if(p.executeUpdate()!=1)throw new SQLException("Venda nao inserida.");try(ResultSet r=p.getGeneratedKeys()){if(!r.next())throw new SQLException("ID nao retornado.");venda=r.getInt(1);}
                }
                for(Item i:agrupados.values()){
                    try(PreparedStatement p=c.prepareStatement("UPDATE tb_produtos SET qtd_estoque=qtd_estoque-? WHERE id=? AND qtd_estoque>=?")){p.setInt(1,i.qtd);p.setInt(2,i.id);p.setInt(3,i.qtd);if(p.executeUpdate()!=1)throw new SQLException("Estoque insuficiente.");}
                    try(PreparedStatement p=c.prepareStatement("INSERT INTO tb_itensvendas(venda_id,produto_id,qtd,subtotal,preco_unitario) VALUES (?,?,?,?,?)")){p.setInt(1,venda);p.setInt(2,i.id);p.setInt(3,i.qtd);p.setBigDecimal(4,i.preco.multiply(BigDecimal.valueOf(i.qtd)));p.setBigDecimal(5,i.preco);p.executeUpdate();}
                    try(PreparedStatement p=c.prepareStatement("INSERT INTO tb_movimentacoes_estoque(produto_id,venda_id,funcionario_id,quantidade,saldo_anterior,saldo_posterior) VALUES (?,?,?,?,?,?)")){p.setInt(1,i.id);p.setInt(2,venda);p.setInt(3,autor);p.setInt(4,-i.qtd);p.setInt(5,saldos.get(i.id));p.setInt(6,saldos.get(i.id)-i.qtd);p.executeUpdate();}
                }
                c.commit();return venda;
            }catch(SQLException|RuntimeException e){try{c.rollback();}catch(SQLException r){e.addSuppressed(r);}throw e;}
        }
    }
}
