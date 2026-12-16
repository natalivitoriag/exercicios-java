//Média de Notas:
// Escreva um programa que leia 4 notas de um aluno,
// calcule a média aritmética e exiba o resultado.

package EstruturaSequencial;
import java.util.Scanner;

public class MediaNotas {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String aluno = "Luiz";

        System.out.println("Digite a primeira nota do(a) aluno(a) Luiz: ");
        int nota1Aluno = scanner.nextInt();

        System.out.println("Digite a segunda nota do(a) aluno(a) Luiz: ");
        int nota2Aluno = scanner.nextInt();

        System.out.println("Digite a terceira nota do(a) aluno(a) Luiz: ");
        int nota3Aluno = scanner.nextInt();

        System.out.println("Digite a quarta nota do(a) aluno(a) Luiz: ");
        int nota4Aluno = scanner.nextInt();

        int notas = nota1Aluno + nota2Aluno + nota3Aluno + nota4Aluno;
        int media = notas / 4;

        System.out.println("A média das notas do(a) aluno(a) " + aluno + " é: " + media);

    }
}