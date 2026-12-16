//Cálculo de Salário:
//Leia o número de matrícula de um funcionário, as horas trabalhadas no mês
//e o valor recebido por hora. Calcule e mostre o salário com duas casas decimais.

package EstruturaSequencial;

import java.util.*;

public class CalculoSalario {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

//        utilizando o hashmap, com posições aleatórias;
        Map<Integer, String> funcionarios = new HashMap<>();

        funcionarios.put(10, "Maria");
        funcionarios.put(20, "Lucas");
        funcionarios.put(30, "Pedro");
        funcionarios.put(40, "Camila");
        funcionarios.put(23, "Grasiely Souza");
        funcionarios.put(28, "Nátali Vitória");

        System.out.println(" ===  Cálculo de Salário Mensal da folha de pagamento dos funcionários  === ");
        System.out.println("Digite a matrícula do funcionário ");
        int matricula = scanner.nextInt();

//         verificando se o número de matrícula existe conforme a lista de funcionários cadastrados.
        if (funcionarios.containsKey(matricula)) {
            String nomeFuncionario = funcionarios.get(matricula);
        } else {
            System.out.println("Funcionário não encontrado no sistema. ");
        }

//        entrada dos valores para calcular o salário do funcionário
        System.out.println("Digite a quantidade de horas trabalhadas no mês: ");
        int horasTrabalhadas = scanner.nextInt();

        System.out.println("Qual o valor recebido por horas trabalhadas: ");
        int valorHora = scanner.nextInt();

        double salario = valorHora * horasTrabalhadas;

//        saída final com o calculo do salário real do funcionário.
        System.out.println("O salário do mês do funcionario(a) " + funcionarios.get(matricula) + " com matrícula de número: " + matricula + " é no valor total de R$ " + salario);

    }
}