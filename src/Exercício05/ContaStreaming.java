package Exercício05;

public class ContaStreaming {
    String usuario;
    String plano;
    double valorPlano;

    static double taxaGlobal;


    public ContaStreaming(String usuario, String plano, double valorPlano) {
        this.usuario = usuario;
        this.plano = plano;
        this.valorPlano = valorPlano;
    }

    public static void alterarValorTxG(double novaTaxa){
         taxaGlobal = novaTaxa;
    }

    public double novoValorPlano(){
        valorPlano = valorPlano + (valorPlano*taxaGlobal);
        return valorPlano;
    }
}
