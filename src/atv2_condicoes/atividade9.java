package atv2_condicoes;

public class atividade9 {
    public static void main(String[] args) {
        // Temperaturas de exemplo
        double[] temperaturas = {12, 22, 35};

        // Percorrer todas as temperaturas e classificar
        for (double temperatura : temperaturas) {
            System.out.print("Temperatura " + temperatura + "°C → ");

            if (temperatura > 30) {
                System.out.println("Quente");
            } else if (temperatura >= 15 && temperatura <= 30) {
                System.out.println("Agradável");
            } else {
                System.out.println("Frio");
            }
        }
    }
}

