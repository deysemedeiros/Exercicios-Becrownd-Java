package Exercicios;

import java.util.Arrays;
import java.util.Scanner;

public class E1042 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

        int a = entrada.nextInt();
        int b = entrada.nextInt();
        int c = entrada.nextInt();

        int[] original = {a, b, c};
        int[] ordenado = {a, b, c};

        Arrays.sort(ordenado);

        // Imprime os valores em ordem crescente
        for (int i = 0; i < 3; i++) {
            System.out.println(ordenado[i]);
        }

        System.out.println();

        // Imprime os valores na ordem original
        for (int i = 0; i < 3; i++) {
            System.out.println(original[i]);
        }

	}

}
