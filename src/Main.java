import Model.Emprestimo;
import Model.Usuario;
import Service.CalculadorMultaSimples;
import Model.Livro;
import Service.RegraCalculoMulta;
import Service.ServicoCobrancaMulta;
import Model.Funcionario;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // 1. Configuração (DIP)
        RegraCalculoMulta regra = new CalculadorMultaSimples();
        ServicoCobrancaMulta cobrancaService = new ServicoCobrancaMulta(regra);

        // 2. Dados
        Usuario alice = new Usuario("Alice");

        // NOVO DADO: Funcionário
        Funcionario joana = new Funcionario(101, "Joana Silva");

        Livro romance = new Livro("Como eu era antes de você", 0.50);

        // Empréstimo com devolução prevista para 2025-10-10
        LocalDate dataPrevista = LocalDate.of(2025, 10, 10);
        Emprestimo emprestimoAlice = new Emprestimo(romance, alice, dataPrevista);

        // 3. Casos de Uso

        // Caso 1: Devolução Atrasada (12 de Outubro) -> 2 dias de atraso
        LocalDate dataDevolucaoAtrasada = LocalDate.of(2025, 10, 12);
        System.out.println("--- Caso 1: Devolução Atrasada ---");
        cobrancaService.cobrarMulta(emprestimoAlice, dataDevolucaoAtrasada, joana);

        System.out.println("\n----------------------------\n");

        // Caso 2: Devolução no Prazo (9 de Outubro)
        LocalDate dataDevolucaoNoPrazo = LocalDate.of(2025, 10, 9);
        System.out.println("--- Caso 2: Devolução no Prazo ---");
        cobrancaService.cobrarMulta(emprestimoAlice, dataDevolucaoNoPrazo, joana);
    }
}