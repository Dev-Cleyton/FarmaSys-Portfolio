import br.com.sistema.dao.VendaTransacional;
import java.math.BigDecimal;
public class VendaTransacionalTest {
 public static void main(String[] args) {
  if(!VendaTransacional.dinheiro("8,50").multiply(BigDecimal.valueOf(5)).equals(new BigDecimal("42.50")))throw new AssertionError();
  if(!VendaTransacional.dinheiro("0.10").add(VendaTransacional.dinheiro("0.20")).equals(new BigDecimal("0.30")))throw new AssertionError();
  for(String s:new String[]{"-1","NaN","1.001","1e3",""}) {try {VendaTransacional.dinheiro(s);throw new AssertionError(s);}catch(IllegalArgumentException ok){}}
  for(int q:new int[]{0,-1}) {try {new VendaTransacional.Item(1,q,new BigDecimal("8.50"));throw new AssertionError();}catch(IllegalArgumentException ok){}}
  System.out.println("PASS: 9 verificacoes de valores e quantidades");
 }
}
