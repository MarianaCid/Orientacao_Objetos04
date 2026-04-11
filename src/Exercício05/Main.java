package Exercício05;

public class Main {
    public static void main(String[] args) {

        ContaStreaming c1 = new ContaStreaming("Maria", "Junior", 50.00);
        ContaStreaming c2 = new ContaStreaming("João", "Diamante", 200.00);

        ContaStreaming.alterarValorTxG(25.00);

        System.out.println("Novo Valor do Plano com Reajuste: " + c1.novoValorPlano());
        System.out.println("Novo Valor do Plano com Reajuste: " + c2.novoValorPlano());


    }
}
