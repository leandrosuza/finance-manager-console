import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class FinanceManager{

    static List<Transacao> transacoes = new ArrayList<>();

    public static void main(String[] args) {
        consoleHome();
    }

    static void consoleHome(){
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("=============================");
                System.out.println("     FINANCE MANAGER");
                System.out.println("=============================");
                System.out.println();
                System.out.println("1 - Cadastrar receita");
                System.out.println("2 - Cadastrar despesa");
                System.out.println("3 - Consultar saldo");
                System.out.println("4 - Listar movimentacoes");
                System.out.println("0 - Sair");
                System.out.println();
                System.out.print("Escolha uma opcao: ");

                int opcao = scanner.nextInt();
                scanner.nextLine(); // limpa o buffer

                switch (opcao) {
                    case 1:
                        CadastrarReceita.executar(scanner);
                        break;
                    case 2:
                        CadastrarDespesa.executar(scanner);
                        break;
                    case 3:
                        ConsultarSaldo.executar();
                        break;
                    case 4:
                        ListarMovimentacoes.executar();
                        break;
                    case 0:
                        System.out.println("Saindo...");
                        return;
                    default:
                        System.out.println("Opcao invalida");
                        break;
                }
                System.out.println(); // linha em branco entre operações
            }
        }
    }
}
