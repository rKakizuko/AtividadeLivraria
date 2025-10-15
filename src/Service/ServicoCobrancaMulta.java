package Service;

import java.time.LocalDate;

import Model.Emprestimo;
import Model.Funcionario;

// SRP: Apenas realiza a cobrança, delegando o cálculo.
public class ServicoCobrancaMulta {

    private final RegraCalculoMulta regraCalculo; // DIP: Depende da abstração (Interface)

    public ServicoCobrancaMulta(RegraCalculoMulta regraCalculo) {
        this.regraCalculo = regraCalculo;
    }


    public double cobrarMulta(Emprestimo emprestimo, LocalDate dataDevolucao, Funcionario atendente) {
        double multa = regraCalculo.calcularMulta(emprestimo, dataDevolucao);

        System.out.println("--- Registro da Devolução ---");
        System.out.println("Atendente: " + atendente.getNome());
        System.out.println("Usuário: " + emprestimo.getUsuario().getNome());

        if (multa > 0) {
            System.out.printf("Multa calculada: R$ %.2f (%.2f por dia)\n", multa, emprestimo.getLivro().getCustoDiarioMulta());
        } else {
            System.out.println("Devolução no prazo. Sem multa.");
        }

        return multa;
    }
}