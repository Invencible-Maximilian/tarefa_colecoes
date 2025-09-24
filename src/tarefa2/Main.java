package tarefa2;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada do usuário
        System.out.print("Digite os nomes e gêneros (ex: roberto-m,maria-f): ");
        String entrada = scanner.nextLine();

        // Separa cada pessoa pelo separador ","
        String[] pessoas = entrada.split(",");

        // Listas dinâmicas para armazenar
        ArrayList<String> masculinos = new ArrayList<>();
        ArrayList<String> femininos = new ArrayList<>();

        // Processa cada pessoa
        for (String pessoa : pessoas) {
            String[] dados = pessoa.split("-"); // [nome, genero]
            String nome = dados[0].trim();
            String genero = dados[1].trim().toLowerCase();

            if (genero.equals("m")) {
                masculinos.add(nome);
            } else if (genero.equals("f")) {
                femininos.add(nome);
            }
        }

        // Converte listas em arrays
        String[] arrayMasculinos = masculinos.toArray(new String[0]);
        String[] arrayFemininos = femininos.toArray(new String[0]);

        // Ordena cada grupo em ordem alfabética
        Arrays.sort(arrayMasculinos);
        Arrays.sort(arrayFemininos);

        // Exibe resultados
        System.out.println("\nNomes masculinos:");
        for (String nome : arrayMasculinos) {
            System.out.println(nome);
        }

        System.out.println("\nNomes femininos:");
        for (String nome : arrayFemininos) {
            System.out.println(nome);
        }

    }
}
