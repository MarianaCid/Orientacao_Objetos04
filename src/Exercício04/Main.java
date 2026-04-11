package Exercício04;

public class Main {
    public static void main(String[] args) {

        Carro c1 = new Carro("ABC", "UNO");
        Carro c2 = new Carro("MPO" , "FIAT");
        Carro c3 = new Carro("WEG", "BMW");

        System.out.println("Total de carros: " + Carro.getTotalCarros());
    }
}
