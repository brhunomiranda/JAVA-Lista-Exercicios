package BrhrunoMiranda;

import java.util.Scanner;

public class JPA38 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 38 - Confirmar saída com 's' *");
        System.out.println("************************************");

        String resposta;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Exibir mensagem");
            System.out.println("2 - Outra opção qualquer");
            System.out.println("s - Sair");
            System.out.print("Deseja sair? (s para sim): ");
            resposta = entrada.next().toLowerCase(); // lê e converte pra minúsculo

            if (!resposta.equals("s")) {
                System.out.println("Você escolheu continuar!\n");
            }

        } while (!resposta.equals("s"));

        System.out.println("\nSaindo do programa... Até mais!");


	}

}
