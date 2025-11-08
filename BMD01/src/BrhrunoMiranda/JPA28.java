package BrhrunoMiranda;

public class JPA28 {

	public static void main(String[] args) {

		System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 28 - Soma dos pares entre 1 e 100 *");
        System.out.println("************************************");

        int numero = 1;
        int soma = 0;

        while (numero <= 100) {
            if (numero % 2 == 0) { 
                soma += numero;    
            }
            numero++;
        }

        System.out.println("\nA soma dos números pares entre 1 e 100 é: " + soma);

	}

}
