package br.com.sistema.dao;

import java.math.BigDecimal;
import java.math.RoundingMode;
import br.com.sistema.security.SessaoUsuario;

/** Politica monetaria B01. O limite deve vir de configuracao persistida confiavel. */
public final class DescontoVenda {
    private DescontoVenda() {}
    public enum Tipo { PERCENTUAL, VALOR }
    public static final class Resultado {
        public final BigDecimal bruto, desconto, liquido, limite, solicitado;
        public final Tipo tipo;
        public final int administrador;
        private Resultado(BigDecimal b, BigDecimal d, BigDecimal l, BigDecimal s, Tipo t, int a) {
            bruto=b; desconto=d; liquido=b.subtract(d); limite=l; solicitado=s; tipo=t; administrador=a;
        }
    }
    public static Resultado calcular(BigDecimal bruto, Tipo tipo, BigDecimal solicitado, BigDecimal limite) {
        int admin=SessaoUsuario.exigirAdmin();
        if (bruto==null || tipo==null || solicitado==null || limite==null)
            throw new IllegalArgumentException("Dados de desconto obrigatorios.");
        bruto=bruto.setScale(2,RoundingMode.UNNECESSARY);
        solicitado=solicitado.setScale(2,RoundingMode.UNNECESSARY);
        limite=limite.setScale(2,RoundingMode.UNNECESSARY);
        if (bruto.signum()<=0 || solicitado.signum()<=0 || limite.signum()<0 || limite.compareTo(new BigDecimal("100"))>0)
            throw new IllegalArgumentException("Valores de desconto invalidos.");
        BigDecimal teto=bruto.multiply(limite).movePointLeft(2).setScale(2,RoundingMode.DOWN);
        if(tipo==Tipo.PERCENTUAL && solicitado.compareTo(limite)>0)
            throw new IllegalArgumentException("Percentual acima do limite.");
        BigDecimal valor=tipo==Tipo.PERCENTUAL ? bruto.multiply(solicitado).movePointLeft(2).setScale(2,RoundingMode.HALF_UP) : solicitado;
        if(valor.signum()<=0 || valor.compareTo(teto)>0 || valor.compareTo(bruto)>=0)
            throw new IllegalArgumentException("Desconto excede limite ou deixa total invalido.");
        return new Resultado(bruto,valor,limite,solicitado,tipo,admin);
    }
}
