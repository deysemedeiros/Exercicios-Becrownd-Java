package Exercicios;

import java.util.Scanner;

public class E1043 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner (System.in);
		double A = entrada.nextDouble();
        double B = entrada.nextDouble();
        double C = entrada.nextDouble();

        // Verifica se os lados formam um triângulo
        if (A < B + C && B < A + C && C < A + B) {
            double perimetro = A + B + C;
            System.out.printf("Perimetro = %.1f%n", perimetro);
        } else {
            double area = ((A + B) * C) / 2;
            System.out.printf("Area = %.1f%n", area);
        }


	}

}
