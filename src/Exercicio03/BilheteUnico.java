package Exercicio03;

import java.util.Random;

public class BilheteUnico {
    int numBilhete;
    String usuario;
    double saldo;
    String tipoTarifa;
    final static double VALORTARIFA = 5.40;

    public BilheteUnico(String usuario, String tipoTarifa){
        Random random = new Random();
        this.numBilhete = random.nextInt(1000, 9999);
        this.usuario = usuario;
        this.tipoTarifa = tipoTarifa;
    }


    public boolean passarCatraca() {
        double valor = VALORTARIFA;

        if (tipoTarifa.equalsIgnoreCase("Estudante")
                || tipoTarifa.equalsIgnoreCase("Professor")) {
            valor = valor / 2;
        }

        if (saldo < valor) {
            return false;
        }

        saldo = saldo - valor;
        return true;

    }

    public void carregar(double valor){
        this.saldo += valor;
    }




}
