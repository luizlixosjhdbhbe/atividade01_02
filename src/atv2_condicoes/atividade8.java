package atv2_condicoes;

public class atividade8 {
    public static void main(String[] args) {
        // 1. Números e operação já definidos
        double num1 = 10;
        double num2 = 5;
        char operacao = '+'; // pode ser: +, -, *, /

        double resultado;

        // 2. Escolher a operação
        if (operacao == '+') {
            resultado = num1 + num2;
            System.out.println("Resultado da adição: " + resultado);
        } else if (operacao == '-') {
            resultado = num1 - num2;
            System.out.println("Resultado da subtração: " + resultado);
        } else if (operacao == '*') {
            resultado = num1 * num2;
            System.out.println("Resultado da multiplicação: " + resultado);
        } else if (operacao == '/') {
            if (num2 != 0) {
                resultado = num1 / num2;
                System.out.println("Resultado da divisão: " + resultado);
            } else {
                System.out.println("Erro: divisão por zero não é permitida!");
            }
        } else {
            System.out.println("Operação inválida! Use +, -, * ou /.");
        }
    }
}

