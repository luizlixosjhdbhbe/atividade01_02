package atv1_variavel;

import java.io.PrintStream;
import java.text.DecimalFormat;

    public class atividade03 {

        public static void main(String[] args) {
            DecimalFormat df = new DecimalFormat("R$#,##0.00");
            String nomeDeProduto = "Choco-Leite";
            double precoUnitarioProduto = (double) 15.0F;
            double quantidadeProduto = (double) 20.0F;
            double taxaImposto = 0.2;
            double margemLucro = 0.4;
            double margemLucroProduto = 1.6;
            double taxaImpostoProduto = 1.3;
            double valorTotalSemImposto = precoUnitarioProduto * quantidadeProduto;
            double var10000 = valorTotalSemImposto * taxaImposto;
            System.out.println("O nome do produto é: " + nomeDeProduto);
            PrintStream var19 = System.out;
            String var10001 = df.format(precoUnitarioProduto);
            var19.println("Preço por unidade: " + var10001);
            System.out.println("Quantidade comprada do produto: " + quantidadeProduto);
            System.out.println("Taxa de imposto do produto: " + taxaImposto);
            System.out.println("A margem de lucro do produto é de: " + margemLucro);
            var19 = System.out;
            var10001 = df.format(precoUnitarioProduto * taxaImpostoProduto);
            var19.println("O preço do produto com imposto é de: " + var10001);
            var19 = System.out;
            var10001 = df.format(precoUnitarioProduto * margemLucroProduto);
            var19.println("O valor necessario para lucrar é de: " + var10001);
        }
    }
