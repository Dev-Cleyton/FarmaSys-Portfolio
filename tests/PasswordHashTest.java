import br.com.sistema.security.PasswordHash;
public class PasswordHashTest {
 public static void main(String[] args) {
  String a=PasswordHash.hash("Teste-local-123!"), b=PasswordHash.hash("Teste-local-123!");
  check(!a.equals(b)); check(PasswordHash.verify("Teste-local-123!",a));
  check(!PasswordHash.verify("errada",a)); check(!PasswordHash.verify("Teste-local-123!", "Teste-local-123!"));
  check(!PasswordHash.verify("",a)); check(!PasswordHash.verify("x","pbkdf2-sha256$600000$bad$bad"));
  check(a.length()<=255); check(!PasswordHash.verify("x",null));
  System.out.println("PASS: 8 verificacoes de hash");
 }
 static void check(boolean b){if(!b)throw new AssertionError();}
}
