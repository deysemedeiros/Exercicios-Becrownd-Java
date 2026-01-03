package Exercicios;

import java.util.Scanner;

public class E1008 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        
        int numeroFuncionario = sc.nextInt();
        int horasTrabalhadas = sc.nextInt();
        double valorPorHora = sc.nextDouble();
        
        double salario = horasTrabalhadas * valorPorHora;
        
        System.out.printf("NUMBER = %d%n", numeroFuncionario);
        System.out.printf("SALARY = U$ %.2f%n", salario);


	}

}
