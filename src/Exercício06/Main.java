package Exercício06;

public class Main {
    public static void main(String[] args) {

        Jogador j1 = new Jogador("Mariana", 50.00);
        Jogador j2 = new Jogador("Eduardo", 80.00);


        Jogador.alterarMultPli(2);

        System.out.println("Pontuação total ----> " + j1.multiplicadorPontos(10));
        System.out.println("Pontuação total ----> " + j2.multiplicadorPontos(20));

    }
}
