package Model;

public class Livro {
    private String titulo;
    private double custoDiarioMulta;

    public Livro(String titulo, double custoDiarioMulta) {
        this.titulo = titulo;
        this.custoDiarioMulta = custoDiarioMulta;
    }

    public String getTitulo() {
        return titulo;
    }
    public double getCustoDiarioMulta() {
        return custoDiarioMulta;
    }
}