package atv2_condicoes;

import java.util.Scanner;

public class atividade5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Recebe o número do usuário
        System.out.print("Digite um número de 1 a 7 para o dia da semana: ");
        int dia = scanner.nextInt();

        // 2. Estrutura switch para verificar os dias
        switch (dia) {
            case 1:
                System.out.println("Segunda-feira");
                break;
            case 2:
                System.out.println("Terça-feira");
                break;
            case 3:
                System.out.println("Quarta-feira");
                break;
            case 4:
                System.out.println("Quinta-feira");
                break;
            case 5:
                System.out.println("Sexta-feira");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Número inválido! Digite um valor entre 1 e 7.");
        }

        scanner.close();
    }
}
