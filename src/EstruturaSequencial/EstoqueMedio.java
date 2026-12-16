package EstruturaSequencial;

// Faça um programa para calcular o estoque médio de uma peça, sendo que:
// ESTOQUE MÉDIO = (QUANTIDADE_MÍNIMA + QUANTIDADE_MÁXIMA) / 2.

import java.util.Scanner;

public class EstoqueMedio {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o número de quantidade mínima do seu produto em estoque: ");
        int quantidadeMinima = scanner.nextInt();

        System.out.println("Digite o número de quantidade máxima do seu produto em estoque: ");
        int quantidadeMaxima = scanner.nextInt();

        int estoqueMedio = (quantidadeMinima + quantidadeMaxima) / 2;
        System.out.println("O estoque médio do seu produto é de: " + estoqueMedio);

    }
}