package Exercicio03;

import java.util.Scanner;

public class Main {

    static Scanner sc  = new Scanner(System.in);
    static  BilheteUnico bilhete;

    // bloco stático -> só trabalha com variáveis com o static
    static {
        System.out.print("Nome do usuário ------> ");
        String usuario = sc.nextLine();
        System.out.print("Tipo de tarifa (Professor ou Estudante ou Normal) -----> ");
        String tipoTarifa = sc.next();
        bilhete = new BilheteUnico(usuario, tipoTarifa);
    }

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("------------ MENU -----------------");
            System.out.println("1. Carregar Bilhete");
            System.out.println("2. Consultar Saldo");
            System.out.println("3. Passar na Catraca");
            System.out.println("4. Finalizar");
            opcao = sc.nextInt();

            switch (opcao){
                case 1 -> carregarBilhete();
                case 2 -> consultarSaldo();
                case 3 -> passarNaCatraca();
                case 4 -> System.out.println("Obrigado por usar nosso App");
                default -> System.out.println("Opção inválida. Tente escolher outra");
            }
            System.out.println("");
        } while(opcao != 4);
    }


    private static void carregarBilhete() {
        double valor;
        System.out.println("Valor para carregar o bilhete -----> R$ ");
        valor = sc.nextDouble();
        bilhete.carregar(valor);
    }

    private static void consultarSaldo() {
        System.out.println("Saldo atual R$ " + bilhete.saldo);
    }

    private static void passarNaCatraca() {
        //Podemos usar == ou ! para falar diferente ou não
       if(!bilhete.passarCatraca()){
           System.out.println("--------------------------------");
           System.out.println("Saldo Insuficiente!");
           System.out.println("--------------------------------");
       }
       consultarSaldo();
    }

}
