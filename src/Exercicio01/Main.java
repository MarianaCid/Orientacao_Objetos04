package Exercicio01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String nome;
        double valor;
        int qtdDisponivel;
        double porcentagem;

        System.out.print("Digite o nome do produto:");
        nome = sc.nextLine();

        System.out.print("Digite o valor do produto:");
        valor = sc.nextDouble();

        System.out.print("Digite a quantidade disponível:");
        qtdDisponivel = sc.nextInt();


        Produto produto = new Produto(nome, valor, qtdDisponivel);

        System.out.print("Qual a porcentagem de aumento:");
        porcentagem = sc.nextDouble();
        produto.aumentarValor(porcentagem);

        System.out.println(produto.valor);



        //Entrada sem teclado;
        //Produto produto = new Produto("arroz", 25.50, 10);
        //produto.aumentarValor(10);
        //System.out.println(produto.valor);





    }
}
