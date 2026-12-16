package EstruturaSequencial;

// Faça um programa para pagamento de comissão de vendedores de peças
// levando-se em consideração que sua comissão será de 5% do total da venda e que você tem os seguintes dados:
// Identificação do vendedor, Código da peça, Preço unitário da peça e Quantidade vendida.

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class ComissaoVendedores {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<Integer, String> vendedores = new HashMap<>();

        vendedores.put(10, "Lucas");
        vendedores.put(20, "Mario");
        vendedores.put(30, "João");


        Map<Integer, Double> produtos = new HashMap<>();

        produtos.put(10, 20.00);
        produtos.put(20, 50.00);
        produtos.put(30, 100.00);
        produtos.put(40, 500.00);

        System.out.println(" ========== SISTEMA DE CÁLCULO DE COMISSÃO POR VENDA REALIZADA ========== ");

//        identificação do vendedor
        System.out.println("Digite a identificação do vendedor: ");
        int idVendedor = scanner.nextInt();

//        validação limpaa utilizando o HashMap
        if(!vendedores.containsKey(idVendedor)) {
            System.out.println("Erro: Vendedor não identificado no sistema. ");
            scanner.close();
            return;
        }
        String nomeVendedor = vendedores.get(idVendedor);

//         identificação da peça vendida
        System.out.println("Digite o código da peça vendida: ");
        int idPeca = scanner.nextInt();

        if(!produtos.containsKey(idPeca)) {
            System.out.println("Peça não cadastrada no sistema. ");
            scanner.close();
            return;
        }

        double precoUnitario = produtos.get(idPeca);

//        Quantidade vendida.
        System.out.println("Digite a quantidade de peças vendidas: ");
        int quantidadeVendida = scanner.nextInt();

//        cálculo da comissão das vendas.
        double valorTotalVenda = precoUnitario * quantidadeVendida;
        double comissaoGerada = valorTotalVenda * 0.05;

//        formatação moeda brasileira.
        Locale locale = new Locale("pt", "BR");
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(locale);
        DecimalFormat formatador = new DecimalFormat("#,##0.00", simbolos);

//        saída limpa e formatada
        System.out.println("\n------------------------------------------------------");
        System.out.println("Vendedor: " + nomeVendedor);
        System.out.println("Total da venda: " + formatador.format(valorTotalVenda));
        System.out.println("Comissão gerada (5%): R$ " + formatador.format(comissaoGerada));

    }
}