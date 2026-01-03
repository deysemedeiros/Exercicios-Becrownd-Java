package Exercicios;

import java.util.Arrays;
import java.util.Scanner;

public class E1045 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

        double[] lados = new double[3];
        lados[0] = entrada.nextDouble();
        lados[1] = entrada.nextDouble();
        lados[2] = entrada.nextDouble();

        // Ordena em ordem decrescente
        Arrays.sort(lados);
        double A = lados[2];
        double B = lados[1];
        double C = lados[0];

        if (A >= B + C) {
            System.out.println("NAO FORMA TRIANGULO");
        } else {
            // Verifica tipo de ângulo
            double A2 = A * A;
            double B2C2 = B * B + C * C;

            if (Math.abs(A2 - B2C2) < 1e-9) {
                System.out.println("TRIANGULO RETANGULO");
            } else if (A2 > B2C2) {
                System.out.println("TRIANGULO OBTUSANGULO");
            } else {
                System.out.println("TRIANGULO ACUTANGULO");
            }

            // Verifica tipo de lados
            if (A == B && B == C) {
                System.out.println("TRIANGULO EQUILATERO");
            } else if (A == B || B == C || A == C) {
                System.out.println("TRIANGULO ISOSCELES");
            }
        }
	}

}
