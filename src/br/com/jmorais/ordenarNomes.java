package br.com.jmorais;

import java.util.Arrays;
import java.util.Scanner;

public class ordenarNomes {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite os nomes separados por vírgula: ");
		String entrada = sc.nextLine();
		
		String[] nomes = entrada.split(",");
		
		Arrays.sort(nomes);
		
		System.out.println("Nomes em ordem alfabética: ");
		
		for (String nome : nomes) {
			System.out.println(nome);
		}
		
		sc.close();

	}

}
