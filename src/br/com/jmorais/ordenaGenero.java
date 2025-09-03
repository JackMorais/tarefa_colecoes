package br.com.jmorais;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ordenaGenero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.println("Digite os nomes com sexo (ex: João-M, Maria-F): ");
        String entrada = sc.nextLine();

        
        String[] pessoas = entrada.split(",");

        
        List<String> masculino = new ArrayList<>();
        List<String> feminino = new ArrayList<>();

        
        for (String pessoa : pessoas) {
            
            String[] partes = pessoa.split("-");

            if (partes.length == 2) {
                String nome = partes[0];
                String sexo = partes[1].toUpperCase();

                if (sexo.equals("M")) {
                    masculino.add(nome);
                } else if (sexo.equals("F")) {
                    feminino.add(nome);
                }
            }
        }

        
        System.out.println("\nGrupo Masculino (M):");
        for (String nome : masculino) {
            System.out.println(nome);
        }

        System.out.println("\nGrupo Feminino (F):");
        for (String nome : feminino) {
            System.out.println(nome);
        }

        sc.close();
    }
}
