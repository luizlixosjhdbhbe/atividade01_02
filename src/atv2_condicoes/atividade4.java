package atv2_condicoes;

import java.util.Scanner;

public class atividade4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Usuário e senha corretos
        String usuarioCorreto = "luiz";
        String senhaCorreta = "1234";

        // Pedir usuário
        System.out.print("Digite o nome de usuário: ");
        String usuarioDigitado = scanner.nextLine();

        // Pedir senha
        System.out.print("Digite a senha: ");
        String senhaDigitada = scanner.nextLine();

        // Verificar se estão corretos
        if (usuarioDigitado.equals(usuarioCorreto) && senhaDigitada.equals(senhaCorreta)) {
            System.out.println("Login realizado com sucesso! Bem-vindo, " + usuarioCorreto + "!");
        } else {
            System.out.println("Usuário ou senha incorretos!");
        }

        scanner.close();
    }
}
