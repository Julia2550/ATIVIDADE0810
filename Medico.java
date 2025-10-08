package Atividades0810;

public class Medico extends Funcionario {

    private int crm;

    public int getCrm() {
        return crm;
    }

    public void setCrm(int crm) {
        this.crm = crm;
    }

    public Medico() {}

    public Medico(String nome, String matricula, double salario, String telefone, String endereco, String dataNascimento, int crm) {
        super(nome, matricula, salario, telefone, endereco, dataNascimento);
        this.crm = crm;
    }
}
