package Exercicio02;

public class SenhaAtendimento {

        int numSenha;
        String nomePaciente;
        static int controleSenha = 100;

        public SenhaAtendimento (String nomePaciente){
            this.nomePaciente = nomePaciente;
            this.numSenha = controleSenha;
            controleSenha++;
        }

        public String getDados(){
            return " Paciente "+ nomePaciente +" | Senha #"+ numSenha;
        }

}
