package EstruturaSequencial;

//Faça um programa que: Leia a cotação do dólar, leia um valor em dólares
// converta esse valor para Real e mostre o resultado.

import java.util.Scanner;

public class ConversorDolarReal {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double cotacaoDolar = 5.60;
        double valorConvertido;

        System.out.println("Digite o valor em dólar para ser convertido em real: ");
        double dolar = scanner.nextDouble();

        valorConvertido = dolar * cotacaoDolar;

        System.out.println("O valor convertido é de: R$" + valorConvertido + " reais");
    }
}