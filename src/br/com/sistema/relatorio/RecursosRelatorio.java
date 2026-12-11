package relatorios;

import java.io.InputStream;
import java.io.IOException;
import java.sql.Connection;
import java.util.Map;
import net.sf.jasperreports.engine.*;

/** Carrega os modelos empacotados, sem depender do diretorio de execucao. */
public final class RecursosRelatorio {
    private RecursosRelatorio() {}
    private static InputStream abrir(String nome) throws IOException {
        InputStream in = RecursosRelatorio.class.getResourceAsStream("/relatorios/" + nome);
        if (in == null) throw new IOException("Relatorio ausente no classpath: " + nome);
        return in;
    }
    public static JasperPrint preencher(String nome, Map<String,Object> parametros, JRDataSource dados) throws IOException, JRException {
        try (InputStream in = abrir(nome)) {
            return JasperFillManager.fillReport(in, parametros, dados);
        }
    }
    public static JasperPrint preencher(String nome, Map<String,Object> parametros, Connection con) throws IOException, JRException {
        try (InputStream in = abrir(nome)) {
            return JasperFillManager.fillReport(in, parametros, con);
        }
    }
}
