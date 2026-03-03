package Exercicio01;

public class Produto {
    String nome;
    double valor;
    int qtdDisponivel;


    public Produto(String nome, double valor, int qtdDisponivel){
       this.nome = nome;
       this.valor = valor;
       this.qtdDisponivel = qtdDisponivel;
    }

    public void aumentarValor(double porcentagem){
        valor *= (1 + porcentagem/100);
    }
}


