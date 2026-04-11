package Exercício06;

public class Jogador {
    String nome;
    double ponto;

    static double multiplicadorGlobal;


    public Jogador(String nome, double ponto) {
        this.nome = nome;
        this.ponto = ponto;
    }

    public static void alterarMultPli(double novoValor){
        multiplicadorGlobal = novoValor;
    }

    public double multiplicadorPontos(double pontos){
        return ponto += pontos * multiplicadorGlobal;
    }
}
