package Exercicios;

import java.util.Scanner;

public class E1004 {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner (System.in);
        int A, B, PROD;
        
        A = entrada.nextInt ();
        B = entrada.nextInt ();
        
        PROD = A * B;
        
        System.out.println ("PROD = " + PROD);

	}

}
