package Exercicios;

import java.util.Scanner;

public class E1051 {

		public class Main {
		    public static void main(String[] args) {

		        Scanner entrada = new Scanner(System.in);
		        double salario = entrada.nextDouble();
		        double imposto = 0.0;

		        if (salario <= 2000.00) {
		            System.out.println("Isento");
		        } else {
		            if (salario > 2000.00 && salario <= 3000.00) {
		                imposto = (salario - 2000.00) * 0.08;
		            } else if (salario > 3000.00 && salario <= 4500.00) {
		                imposto = (1000.00 * 0.08) + ((salario - 3000.00) * 0.18);
		            } else {
		                imposto = (1000.00 * 0.08) + (1500.00 * 0.18) + ((salario - 4500.00) * 0.28);
		            }

		            System.out.printf("R$ %.2f%n", imposto);
		        }
		    }
		}

	}


