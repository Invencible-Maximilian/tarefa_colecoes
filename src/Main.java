
import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite os nomes separados por vírgula: ");
        String input = scanner.nextLine();

        String[] nomes = input.split(",");

        Arrays.sort(nomes); /// ordena os nomes em ordem alfabética

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }



    }
}