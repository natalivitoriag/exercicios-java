package EstruturaSequencial;

//Área e Perímetro do Círculo: Peça ao usuário para digitar o raio de um círculo. Calcule e exiba a área  e o perímetro.

import java.util.Scanner;

public class AreaCirculo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println(" digite o raio do círculo: ");
        double raio = scanner.nextDouble();

        double area = 3.14 * (raio * raio);
        System.out.printf(" a área do círculo é: %.1f\n", area);

        double perimetro = 2 * 3.14 * raio;
        System.out.printf(" o valor do perímetro é: %.1f\n", perimetro );
    }
}