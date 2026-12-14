import java.util.Scanner;

public class FinanceManager{

    public static void main(String[] args) {
        consoleHome();
    }

    static void consoleHome(){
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
        System.out.println("Escolha uma opcao:");

        try (Scanner scanner = new Scanner(System.in)) {
            int opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                CadastrarReceita.executar();
                break;
            case 2:
                CadastrarDespesa.executar();
                break;
            case 3:
                ConsultarSaldo.executar();
                break;
            case 4:
                ListarMovimentacoes.executar();
                break;
            case 0:
                System.out.println("Saindo...");
                break;
            default:
                System.out.println("Opcao invalida");
                break;
        }
        }
    }
}
