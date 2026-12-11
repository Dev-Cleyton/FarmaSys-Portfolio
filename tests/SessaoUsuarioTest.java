import br.com.sistema.security.SessaoUsuario;
public class SessaoUsuarioTest {
 static void check(boolean ok) { if(!ok) throw new AssertionError(); }
 static void denied(){try{SessaoUsuario.exigirAdmin();throw new AssertionError();}catch(SecurityException expected){}}
 public static void main(String[] args){
 SessaoUsuario.encerrar(); denied(); check(!SessaoUsuario.autenticado());
 SessaoUsuario.iniciar(2,"Teste","USUARIO"); check(SessaoUsuario.autenticado()); denied();
 SessaoUsuario.iniciar(1,"Admin","ADMINISTRADOR"); check(SessaoUsuario.admin()); check(SessaoUsuario.exigirAdmin()==1);
 SessaoUsuario.encerrar(); denied(); check(!SessaoUsuario.admin());
 SessaoUsuario.iniciar(2,"Teste","USUARIO"); denied();
 SessaoUsuario.encerrar(); System.out.println("PASS: sessao, administrador, usuario comum, encerramento e troca de perfil");
 }
}
