package Exercicios;

import java.util.Scanner;

public class E1005 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner (System.in);
        double A, B, soma;
        
        A = entrada.nextDouble ();
        B = entrada.nextDouble ();
        
        soma = (A*3.5 + B*7.5) / 11;
        
        System.out.printf ("MEDIA = %.5f%n" , soma);

	}

}
