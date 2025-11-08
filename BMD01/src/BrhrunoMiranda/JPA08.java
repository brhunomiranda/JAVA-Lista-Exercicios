package BrhrunoMiranda;

import java.util.Scanner;

public class JPA08 {

	public static void main(String[] args) {

Scanner entrada = new Scanner(System.in);

		
		System.out.println("**********************************************");
        System.out.println("******* Aluno: Brhuno Miranda - RA 0024829****");
        System.out.println("******Classe JPA 08 - Login simples***********");
        System.out.println("**********************************************");
        
        String usuarioCorreto = "admin";
        String senhaCorreta = "1234";

       
        System.out.print("Digite o nome de usuário: ");
        String usuario = entrada.nextLine();

        System.out.print("Digite a senha: ");
        String senha = entrada.nextLine();

        
        if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
            System.out.println("Login bem-sucedido! ");
        } else {
            System.out.println("Usuário ou senha incorretos. ");
        }

        
	}

}
