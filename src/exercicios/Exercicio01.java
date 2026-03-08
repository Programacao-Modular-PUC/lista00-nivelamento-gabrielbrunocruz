package exercicios;

import java.util.Scanner;

public class Exercicio01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int fat = 1;
		int n = 0;
		System.out.println("Digite um numero: ");
		n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			fat*=i;
		}
		System.out.printf("O fatorial de %d é: %d\n",n,fat);
		
		
		
		
		sc.close();

	}

}
