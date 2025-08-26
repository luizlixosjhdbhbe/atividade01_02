package atv2_condicoes;

import java.util.Scanner;

public class atividade11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Entrada do salário bruto
        System.out.print("Digite o salário bruto do funcionário: R$ ");
        double salarioBruto = scanner.nextDouble();

        // 2. Entrada do tempo de trabalho
        System.out.print("Digite o número de anos trabalhados na empresa: ");
        int anos = scanner.nextInt();

        // 3. Cálculo do bônus
        double bonus = 0;
        if (anos > 10) {
            bonus = salarioBruto * 0.10;
        } else if (anos >= 5) {
            bonus = salarioBruto * 0.05;
        } // menos de 5 anos → sem bônus

        // 4. Cálculo do imposto
        double percentualImposto;
        if (salarioBruto > 5000) {
            percentualImposto = 27;
        } else if (salarioBruto >= 3000) {
            percentualImposto = 18;
        } else {
            percentualImposto = 10;
        }
        double imposto = salarioBruto * (percentualImposto / 100);

        // 5. Cálculo do salário líquido
        double salarioLiquido = salarioBruto + bonus - imposto;

        // 6. Saída dos resultados
        System.out.println("\n--- Folha de Pagamento ---");
        System.out.printf("Salário Bruto: R$ %.2f%n", salarioBruto);
        System.out.printf("Bônus Recebido: R$ %.2f%n", bonus);
        System.out.printf("Imposto Descontado (%.0f%%): R$ %.2f%n", percentualImposto, imposto);
        System.out.printf("Salário Líquido: R$ %.2f%n", salarioLiquido);

        scanner.close();
    }
}
