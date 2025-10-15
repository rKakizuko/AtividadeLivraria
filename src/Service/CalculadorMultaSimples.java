package Service;

import Model.Emprestimo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class CalculadorMultaSimples implements RegraCalculoMulta {

    @Override
    public double calcularMulta(Emprestimo emprestimo, LocalDate dataDevolucao) {
        LocalDate dataPrevista = emprestimo.getDataPrevistaDevolucao();

        if (dataDevolucao.isAfter(dataPrevista)) {
            long diasAtraso = ChronoUnit.DAYS.between(dataPrevista, dataDevolucao);
            double custoDiario = emprestimo.getLivro().getCustoDiarioMulta();

            return diasAtraso * custoDiario;
        }

        return 0.0;
    }
}