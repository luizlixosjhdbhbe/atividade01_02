package atv1_variavel;

public class atvidade02{

    public static void main(String[] args) {
        String nome = "Luiz";
        String idade = "18";
        double salarioBruto = (double)2600.0F;
        int mesesTrabalhados = 24;
        int quantidadeProdutos = 15;
        double descSalarioBruto = (double)2000.0F;
        double valorMedProduto = (double)100.0F;
        double valorTotalProduto = valorMedProduto + (double)quantidadeProdutos;
        double salarioAnualBruto = (double)mesesTrabalhados * (double)2600.0F;
        double var10000 = salarioAnualBruto - descSalarioBruto;
        System.out.println("Bem vindo, " + nome);
        System.out.println("Seu salario anual liquido atual é: " + salarioAnualBruto);
        System.out.println("Seu salario bruto é: " + salarioBruto);
        System.out.println("Quantidade de meses trabalhados:  " + mesesTrabalhados);
        System.out.println("Quantidade de prdutos comprados:  " + quantidadeProdutos);
        System.out.println("Valor de desconto fixo: " + descSalarioBruto);
        System.out.println("Valor médio de produto: " + valorMedProduto);
        System.out.println("Valor total de produto: " + valorTotalProduto);
    }

}
