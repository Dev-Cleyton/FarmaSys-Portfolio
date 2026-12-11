import br.com.sistema.view.ConfiguracaoDescontoDialog;
import br.com.sistema.dao.ConfiguracaoDesconto;
import br.com.sistema.security.SessaoUsuario;
import java.math.BigDecimal;
public class B013Test {
 public static void main(String[] args) throws Exception {
  int n=0;
  for(String s:new String[]{"0","20","12,50","12.50","100"}) {
   if(ConfiguracaoDescontoDialog.interpretar(s).compareTo(new BigDecimal(s.replace(',','.')))!=0) throw new AssertionError(s); n++;
  }
  for(String s:new String[]{"", "-1", "100.01", "1.001", "abc", "1e2"}) {
   try { ConfiguracaoDescontoDialog.interpretar(s); throw new AssertionError(s); } catch(IllegalArgumentException e){n++;}
  }
  SessaoUsuario.iniciar(2,"Teste","USUARIO");
  try {ConfiguracaoDesconto.consultar();throw new AssertionError();}catch(SecurityException e){n++;}
  try {ConfiguracaoDesconto.alterar(BigDecimal.TEN);throw new AssertionError();}catch(SecurityException e){n++;}
  SessaoUsuario.encerrar();
  try {ConfiguracaoDesconto.alterar(BigDecimal.TEN);throw new AssertionError();}catch(SecurityException e){n++;}
  System.out.println("[APROVADO] "+n+" testes B01.3 sem banco");
 }
}
