package exercicios;

import java.util.Scanner;

public class Exercicio02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[]vect = new int[3];
		System.out.println("Digite 3 numeros:");
		for(int i=0;i<vect.length;i++) {
			vect[i]=sc.nextInt();
		}
		int maior = vect[0];
		int menor = vect[0];
		for(int i=0;i<vect.length;i++) {
			if(vect[i]>maior) {
				maior = vect[i];
			}
			else if(vect[i]<menor) {
				menor = vect[i];
			}
		}
		if(vect[0]>=vect[1]&&vect[0]<=vect[2]) {
			System.out.printf("o numero %d esta no intervalo entre %d e %d\n",vect[0],vect[1],vect[2]);
		}
		else if(vect[0]<vect[1] || vect[0]>vect[2] ) {
			System.out.printf("o numero %d nao esta no intervalo entre %d e %d\n",vect[0],vect[1],vect[2]);
		}
		if (vect[0]%vect[1]==0 && vect[0]%vect[2]==0) {
			System.out.printf("O numero %d é divisível por %d e %d",vect[0],vect[1],vect[2]);
		}
		
		
		
		
		
		sc.close();
	}

}
