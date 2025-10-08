package Atividades0810;

public class ObjetoFuncionario {

    public static void main(String[] args) {

        Administrador adm = new Administrador(
            "Guilherme Filadenfo",
            "A101",
            5002.00,
            "(15) 99838-2203",
            "Rua Carolina, 297 - Itapetiniga",
            "10/10/2006",
            2550
        );

        Medico med = new Medico(
            "Beatriz Vieira",
            "L902",
            8000.00,
            "(11) 91234-5678",
            "Av. Paulista, 1500 - São Paulo",
            "20/10/2008",
            1234
        );

        Engenheiro eng = new Engenheiro(
            "Gabriela Corrêa",
            "P213",
            7000.00,
            "(15) 99691-3658",
            "Rua das Flores, 500 - Itapetiniga",
            "01/04/1984",
            7891
        );

        System.out.println("   Administrador  ");
        System.out.println("Nome: " + adm.getNome());
        System.out.println("Matricula: " + adm.getMatricula());
        System.out.println("Salario: " + adm.getSalario());
        System.out.println("Telefone: " + adm.getTelefone());
        System.out.println("Endereço: " + adm.getEndereco());
        System.out.println("Data Nascimento: " + adm.getDataNascimento());
        System.out.println("CRA: " + adm.getCra());

        System.out.println();


        System.out.println("   Médico   ");
        System.out.println("Nome: " + med.getNome());
        System.out.println("Matricula: " + med.getMatricula());
        System.out.println("Salario: " + med.getSalario());
        System.out.println("Telefone: " + med.getTelefone());
        System.out.println("Endereço: " + med.getEndereco());
        System.out.println("Data Nascimento: " + med.getDataNascimento());
        System.out.println("CRM: " + med.getCrm());

        System.out.println();

        System.out.println("  Engenheiro  ");
        System.out.println("Nome: " + eng.getNome());
        System.out.println("Matricula: " + eng.getMatricula());
        System.out.println("Salario: " + eng.getSalario());
        System.out.println("Telefone: " + eng.getTelefone());
        System.out.println("Endereço: " + eng.getEndereco());
        System.out.println("Data Nascimento: " + eng.getDataNascimento());
        System.out.println("Num CREA: " + eng.getNumCrea());
    }
}
