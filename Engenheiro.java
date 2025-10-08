package Atividades0810;

public class Engenheiro extends Funcionario {

    private int numCrea;

    public int getNumCrea() {
        return numCrea;
    }

    public void setNumCrea(int numCrea) {
        this.numCrea = numCrea;
    }

    public Engenheiro() {}

    public Engenheiro(String nome, String matricula, double salario, String telefone, String endereco, String dataNascimento, int numCrea) {
        super(nome, matricula, salario, telefone, endereco, dataNascimento);
        this.numCrea = numCrea;
    }
}
