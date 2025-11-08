package BrhrunoMiranda;

public class JPA18 {

	public static void main(String[] args) {

		System.out.println("************************************");
        System.out.println("* Aluno: Brhuno Miranda - RA 0024829 *");
        System.out.println("* Classe JPA 18 - Múltiplos de 3 entre 1 e 30 *");
        System.out.println("************************************");

        System.out.println("Múltiplos de 3 entre 1 e 30:\n");

        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0) { // se o resto da divisão por 3 for 0, é múltiplo
                System.out.println(i);
            }

        }
	}
}



