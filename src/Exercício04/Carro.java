package Exercício04;

public class Carro {
    String placa;
    String Modelo;

    private static int totalCarros;

    public Carro(String placa, String modelo) {
        this.placa = placa;
        Modelo = modelo;

        registrarEntrada();
    }

    public void registrarEntrada(){
        totalCarros++;
    }

    public static int getTotalCarros(){
        return totalCarros;
    }


}
