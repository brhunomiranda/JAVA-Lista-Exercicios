package BrhrunoMiranda;

import java.util.Scanner;

public class JPA20 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 20 - Sequência de Fibonacci *");
        System.out.println("************************************");

        System.out.print("Digite quantos termos da sequência deseja ver: ");
        int n = entrada.nextInt();

        int a = 0, b = 1; // primeiros dois termos da sequência

        System.out.println("\nSequência de Fibonacci com " + n + " termos:\n");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");

            int proximo = a + b; // soma dos dois anteriores
            a = b;               // atualiza o primeiro número
            b = proximo;         // atualiza o segundo número
        }

        System.out.println("\n\nFim da sequência!");

	}

}
