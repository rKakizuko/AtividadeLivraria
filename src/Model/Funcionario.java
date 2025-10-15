package Model;

public class Funcionario {
    private int matricula;
    private String nome;

    public Funcionario(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }

    public int getMatricula() { return matricula; }
    public String getNome() { return nome; }

    @Override
    public String toString() {
        return "Funcionário: " + nome + " (Matrícula: " + matricula + ")";
    }
}
