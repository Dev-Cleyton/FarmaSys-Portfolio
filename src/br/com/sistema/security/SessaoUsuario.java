package br.com.sistema.security;
/** Sessao local da aplicacao desktop; nao substitui autorizacao no servidor. */
public final class SessaoUsuario {
    private static volatile SessaoUsuario atual;
    public final int id;
    public final String nome;
    private final boolean administrador;
    private SessaoUsuario(int id, String nome, boolean administrador) {
        this.id=id; this.nome=nome; this.administrador=administrador;
    }
    public static void iniciar(int id, String nome, String nivel) {
        if (id <= 0 || !("ADMINISTRADOR".equals(nivel) || "USUARIO".equals(nivel)))
            throw new IllegalArgumentException("Sessao invalida");
        atual=new SessaoUsuario(id,nome,"ADMINISTRADOR".equals(nivel));
    }
    public static void encerrar() { atual=null; }
    public static boolean admin() { SessaoUsuario s=atual; return s!=null && s.administrador; }
    public static boolean autenticado() { return atual!=null; }
    public static int exigirAutenticado() { SessaoUsuario s=atual; if(s==null) throw new SecurityException("Sessao encerrada."); return s.id; }
    public static int exigirAdmin() {
        SessaoUsuario s=atual;
        if(s==null || !s.administrador) throw new SecurityException("Operacao exclusiva do administrador.");
        return s.id;
    }
    public static boolean permitirAdmin() {
        if(admin()) return true;
        javax.swing.JOptionPane.showMessageDialog(null,"Operacao exclusiva do administrador.");
        return false;
    }
}
