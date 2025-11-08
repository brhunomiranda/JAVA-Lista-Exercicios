package BrhrunoMiranda;

import java.util.Scanner;

public class JPA30 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 30 - Menu até escolher sair *");
        System.out.println("************************************");

        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n======= MENU PRINCIPAL =======");
            System.out.println("1 - Dizer Olá");
            System.out.println("2 - Mostrar a data de hoje");
            System.out.println("3 - Mostrar um número aleatório");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n Olá, Brhuno! Seja bem-vindo!");
                    break;
                case 2:
                    System.out.println("\n Hoje é " + java.time.LocalDate.now());
                    break;
                case 3:
                    int numero = (int)(Math.random() * 100); 
                    System.out.println("\n Número aleatório: " + numero);
                    break;
                case 4:
                    System.out.println("\n Encerrando o programa... até logo!");
                    break;
                default:
                    System.out.println("\n Opção inválida! Tente novamente.");

	}

        }
	}
}
