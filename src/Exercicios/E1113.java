package Exercicios;

import java.util.Scanner;

public class E1113 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
        int X, Y;

        while (true) {
            X = entrada.nextInt();
            Y = entrada.nextInt();

            if (X == Y) {
                break;
            }

            if (X < Y) {
                System.out.println("Crescente");
            } else {
                System.out.println("Decrescente");
            }
        }


	}

}
