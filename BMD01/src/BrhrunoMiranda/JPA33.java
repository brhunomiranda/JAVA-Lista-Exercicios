package BrhrunoMiranda;

import java.util.Scanner;

public class JPA33 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 33 - Menu com opção de sair *");
        System.out.println("************************************");

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();

            if (opcao == 1) {
                System.out.println("Você escolheu a mensagem!");
            } else if (opcao == 2) {
                System.out.println("Saindo do programa... Até mais!");
            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 2);

	}

}
