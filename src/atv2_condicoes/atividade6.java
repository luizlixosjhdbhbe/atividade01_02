package atv2_condicoes;

import java.util.Scanner;

public class atividade6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Solicitar a média final
        System.out.print("Digite a média final do aluno: ");
        double media = scanner.nextDouble();

        // 2. Verificar aprovação, recuperação ou reprovação
        if (media >= 7) {
            System.out.println("Aluno aprovado!");
        } else if (media >= 5) {
            System.out.println("Aluno em recuperação.");
        } else {
            System.out.println("Aluno reprovado.");
        }

        scanner.close();
    }
}






