package br.com.sistema.view;

import br.com.sistema.dao.ConfiguracaoDesconto;
import br.com.sistema.security.SessaoUsuario;
import java.awt.Component;
import java.math.BigDecimal;
import javax.swing.JOptionPane;

/** Configuracao administrativa; nao habilita descontos no PDV. */
public final class ConfiguracaoDescontoDialog {
    private ConfiguracaoDescontoDialog() {}
    public static BigDecimal interpretar(String texto) {
        String s = texto.trim().replace(',', '.');
        if (!s.matches("[0-9]+(\\.[0-9]{1,2})?"))
            throw new IllegalArgumentException("Informe um percentual com ate duas casas decimais.");
        BigDecimal v = new BigDecimal(s).setScale(2);
        if (v.compareTo(new BigDecimal("100")) > 0)
            throw new IllegalArgumentException("Limite deve estar entre 0 e 100%.");
        return v;
    }
    public static void abrir(Component parent) {
        if (!SessaoUsuario.permitirAdmin()) return;
        try {
            int autor = SessaoUsuario.exigirAdmin();
            BigDecimal atual = ConfiguracaoDesconto.consultar();
            String entrada = JOptionPane.showInputDialog(parent,
                "Limite percentual de desconto (0 a 100%).\nAplicavel somente ao administrador.", atual.toPlainString());
            if (entrada == null) return;
            BigDecimal novo = interpretar(entrada);
            if (novo.compareTo(atual) == 0) return;
            if (JOptionPane.showConfirmDialog(parent, "Alterar limite de " + atual + "% para " + novo + "%?",
                "Confirmar alteracao", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
            if (SessaoUsuario.exigirAdmin() != autor) throw new SecurityException("Sessao alterada.");
            ConfiguracaoDesconto.alterar(novo);
            JOptionPane.showMessageDialog(parent, "Limite salvo: " + novo + "%.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Configuracao nao concluida: " + e.getMessage(),
                "Configuracao de descontos", JOptionPane.ERROR_MESSAGE);
        }
    }
}
