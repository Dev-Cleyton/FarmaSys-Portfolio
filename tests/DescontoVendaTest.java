import java.math.BigDecimal;
import br.com.sistema.dao.DescontoVenda;
import br.com.sistema.security.SessaoUsuario;
public class DescontoVendaTest {
    static BigDecimal b(String s){return new BigDecimal(s);}
    static int n;
    static void eq(String a,BigDecimal x){if(b(a).compareTo(x)!=0)throw new AssertionError(a+" != "+x);n++;}
    static void rejeita(Runnable r){try{r.run();}catch(IllegalArgumentException|SecurityException|ArithmeticException e){n++;return;}throw new AssertionError("Deveria rejeitar");}
    static DescontoVenda.Resultado p(String v,String l){return DescontoVenda.calcular(b("42.50"),DescontoVenda.Tipo.PERCENTUAL,b(v),b(l));}
    static DescontoVenda.Resultado m(String v,String l){return DescontoVenda.calcular(b("42.50"),DescontoVenda.Tipo.VALOR,b(v),b(l));}
    public static void main(String[] args){
        SessaoUsuario.iniciar(1,"Admin teste","ADMINISTRADOR");
        eq("4.25",p("10","20").desconto);eq("38.25",p("10","20").liquido);eq("37.50",m("5","20").liquido);
        eq("34.00",p("20","20").liquido);rejeita(()->p("20.01","20"));rejeita(()->m("8.51","20"));rejeita(()->p("-1","20"));rejeita(()->p("0","20"));rejeita(()->p("100","100"));rejeita(()->m("1","0"));rejeita(()->p("1","101"));rejeita(()->m("1.001","20"));
        if(p("10","20").administrador!=1)throw new AssertionError();n++;
        SessaoUsuario.iniciar(2,"Funcionario teste","USUARIO");rejeita(()->p("10","20"));SessaoUsuario.encerrar();rejeita(()->p("10","20"));
        System.out.println("[APROVADO] "+n+" verificacoes B01 - nucleo de descontos");
    }
}
