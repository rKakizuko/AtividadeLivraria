package Service;

import Model.Emprestimo;

import java.time.LocalDate;

public interface RegraCalculoMulta {
    double calcularMulta(Emprestimo emprestimo, LocalDate dataDevolucao);
}