import java.util.*;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.util.JRLoader;
import java.io.*;
public class TestReports {
 public static void main(String[] a) throws Exception {
  if(TestReports.class.getResource("/imgFundo/slogaRelatorio.png")==null) throw new Exception("Logo ausente");
  for(String n:a) {
   try(InputStream in=TestReports.class.getResourceAsStream("/relatorios/"+n+".jasper")) {
    JasperReport r=(JasperReport)JRLoader.loadObject(in);
    if(n.equals("relFuncionarios")) for(JRField f:r.getFields()) if(f.getName().equalsIgnoreCase("senha")) throw new Exception("Campo senha presente");
    JasperCompileManager.loadEvaluator(r);
    System.out.println("OK recurso e avaliador: "+n);
   }
  }
 }
}
