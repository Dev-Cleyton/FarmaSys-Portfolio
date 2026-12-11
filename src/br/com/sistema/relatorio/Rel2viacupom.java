package relatorios;
import br.com.sistema.jdbc.ConexaoBanco;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;
public class Rel2viacupom {
    public Rel2viacupom(int id) {
        try (Connection c = new ConexaoBanco().pegarConexao()) {
            if (c == null || id <= 0) throw new IllegalArgumentException("Venda ou conexão inválida.");
            Map<String,Object> p = new HashMap<>();
            p.put("id", id);
            p.put("REPORT_LOCALE", new Locale("pt", "BR"));
            JasperPrint print = RecursosRelatorio.preencher("rel2viaCupom.jasper", p, c);
            if (print.getPages().isEmpty()) throw new IllegalStateException("Venda sem itens para impressão.");
            JasperViewer.viewReport(print, false);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível imprimir o cupom: " + e.getMessage());
        }
    }
}
