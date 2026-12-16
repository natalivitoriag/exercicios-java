package EstruturaSequencial;

// Custo de um Carro Novo: O custo ao consumidor de um carro novo é a soma do custo de fábrica com a percentagem do
// distribuidor (28%) e dos impostos (45%).
// Faça um programa que leia o custo de fábrica e escreva o custo ao consumidor.

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

public class CustoCarro {
    public static void main(String[] args) {

        double impostos = 0.45;
        double distribuidor = 0.28;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor de fábrica do veículo desejado: ");
        double custoFabrica = scanner.nextDouble();

        double valorFinalCarro = custoFabrica * (1 + impostos + distribuidor);

//       config para a saída ser o padrão monetário brasileiro

        Locale locale = new Locale("pt", "BR");
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(locale);
        DecimalFormat formatador = new DecimalFormat("#,##0.00", simbolos);
        System.out.println("O valor final do veículo com impostos e tributos é de: R$ " + formatador.format(valorFinalCarro));
    }
}