//Conversor de Temperatura:
// Crie um programa que leia uma temperatura em graus Celsius (°C)
//e a converta para Fahrenheit (°F) e Kelvin (K).

package EstruturaSequencial;
import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double temperatura;

        System.out.println("Digite a temperatura: ");
        temperatura = scanner.nextDouble();

        temperatura = temperatura * 1.8 + 32;
        System.out.println(temperatura);
    }
}