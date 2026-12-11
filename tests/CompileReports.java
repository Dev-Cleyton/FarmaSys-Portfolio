import net.sf.jasperreports.engine.*;
import java.io.File;
public class CompileReports {
 public static void main(String[] args) throws Exception {
  for(File f: new File(args[0]).listFiles()) if(f.getName().endsWith(".jrxml")) {
    net.sf.jasperreports.engine.util.JRSaver.saveObject(new net.sf.jasperreports.engine.design.JRJavacCompiler().compileReport(net.sf.jasperreports.engine.xml.JRXmlLoader.load(f)), f.getPath().replace(".jrxml",".jasper"));
    System.out.println("OK "+f.getName());
  }
 }
}
