package br.com.sistema.dao;
import java.math.BigDecimal;
import br.com.sistema.security.SessaoUsuario;
public class B01PersistenciaTest {
 static int n;
 static BigDecimal b(String s){return new BigDecimal(s);}
 static void check(boolean x){if(!x)throw new AssertionError();n++;}
 static void rejeita(Runnable r){try{r.run();}catch(IllegalArgumentException|ArithmeticException|SecurityException e){n++;return;}throw new AssertionError();}
 static DescontoVenda.Resultado p(String bruto,String limite){return DescontoVenda.calcular(b(bruto),DescontoVenda.Tipo.PERCENTUAL,b("10"),b(limite));}
 public static void main(String[] args){
  check(ConfiguracaoDesconto.validar(b("0")).equals(b("0.00")));
  check(ConfiguracaoDesconto.validar(b("100")).equals(b("100.00")));
  rejeita(()->ConfiguracaoDesconto.validar(b("100.01")));rejeita(()->ConfiguracaoDesconto.validar(b("-1")));rejeita(()->ConfiguracaoDesconto.validar(b("1.001")));rejeita(()->ConfiguracaoDesconto.validar(null));
  SessaoUsuario.iniciar(1,"Admin","ADMINISTRADOR");
  DescontoVenda.Resultado a=p("42.50","20");check(VendaTransacional.mesmaPrevia(a,p("42.50","20")));
  check(!VendaTransacional.mesmaPrevia(a,p("42.50","25")));check(!VendaTransacional.mesmaPrevia(a,p("85.00","20")));
  check(VendaTransacional.calcularTroco(a.liquido,b("50"),b("0"),b("0")).compareTo(b("11.75"))==0);
  SessaoUsuario.iniciar(2,"Outro admin","ADMINISTRADOR");check(!VendaTransacional.mesmaPrevia(a,p("42.50","20")));
  SessaoUsuario.iniciar(3,"Operador","USUARIO");rejeita(()->p("42.50","20"));
  SessaoUsuario.encerrar();System.out.println("[APROVADO] "+n+" verificacoes B01.2 sem banco");
 }
}
