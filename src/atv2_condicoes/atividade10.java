package atv2_condicoes;

import java.util.Scanner;

public class atividade10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU DESCONTO PROGRESSIVO ===");
            System.out.println("1 - Calcular desconto de uma compra");
            System.out.println("2 - Calcular desconto de várias compras");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    calcularDesconto(scanner);
                    break;

                case 2:
                    System.out.print("Quantas compras você deseja calcular? ");
                    int quantidade = scanner.nextInt();

                    for (int i = 1; i <= quantidade; i++) {
                        System.out.println("\nCompra " + i + ":");
                        calcularDesconto(scanner);
                    }
                    break;

                case 0:
                    System.out.println("Saindo do programa... Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida! Escolha 1, 2 ou 0.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    // Método para calcular desconto de uma compra
    public static void calcularDesconto(Scanner scanner) {
        System.out.print("Digite o valor total da compra: R$ ");
        double valorCompra = scanner.nextDouble();

        double percentual;

        if (valorCompra > 500) {
            percentual = 20;
        } else if (valorCompra >= 200) {
            percentual = 10;
        } else if (valorCompra >= 100) {
            percentual = 5;
        } else {
            percentual = 0;
        }

        double desconto = valorCompra * (percentual / 100);
        double valorFinal = valorCompra - desconto;

        System.out.println("--- Resumo da Compra ---");
        System.out.printf("Valor original: R$ %.2f%n", valorCompra);
        System.out.printf("Percentual de desconto: %.0f%%%n", percentual);
        System.out.printf("Valor do desconto: R$ %.2f%n", desconto);
        System.out.printf("Valor final da compra: R$ %.2f%n", valorFinal);
    }
}
