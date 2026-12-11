package br.com.sistema.dao;
import br.com.sistema.security.SessaoUsuario;
public class RC1EstoqueTest {
 public static void main(String[] args) throws Exception {
  if(EstoqueTransacional.novoSaldo(878,10)!=888)throw new AssertionError();
  if(!EstoqueTransacional.validarMotivo(" teste ").equals("teste"))throw new AssertionError();
  try{EstoqueTransacional.novoSaldo(1,0);throw new AssertionError();}catch(IllegalArgumentException ok){}
  try{EstoqueTransacional.novoSaldo(Integer.MAX_VALUE,1);throw new AssertionError();}catch(ArithmeticException ok){}
  try{EstoqueTransacional.validarMotivo(" ");throw new AssertionError();}catch(IllegalArgumentException ok){}
  SessaoUsuario.iniciar(2,"Funcionario","USUARIO");
  try{EstoqueTransacional.entrada(1,1,"teste");throw new AssertionError();}catch(SecurityException ok){}
  SessaoUsuario.encerrar();System.out.println("PASS: 6 verificacoes de entrada sem banco");
 }
}
