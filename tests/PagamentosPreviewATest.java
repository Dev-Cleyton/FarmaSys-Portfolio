import br.com.sistema.dao.VendaTransacional;
import java.math.BigDecimal;
public class PagamentosPreviewATest {
 static BigDecimal p(String s){return VendaTransacional.pagamento(s);}
 static void ok(String a,String b,String c,String esperado){if(!VendaTransacional.calcularTroco(p("42.50"),p(a),p(b),p(c)).equals(p(esperado)))throw new AssertionError();}
 static void rejeita(String a,String b,String c){try{VendaTransacional.calcularTroco(p("42.50"),p(a),p(b),p(c));throw new AssertionError();}catch(IllegalArgumentException e){}}
 public static void main(String[] args){ok("50","","","7.50");ok("50.00","0","0","7.50");ok("50,00","","","7.50");ok("","42.50","","0");ok("","","42,50","0");ok("22.50","20","","0");ok("30","20","","7.50");rejeita("","50","");rejeita("","","50");rejeita("40","","");rejeita("-1","50","");rejeita("abc","50","");System.out.println("PASS: 12 cenarios de pagamento");}
}
