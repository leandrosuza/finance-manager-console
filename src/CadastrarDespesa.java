import java.util.Scanner;

public class CadastrarDespesa {

    static void executar(Scanner scanner) {
        System.out.println("=== CADASTRAR DESPESA ===");
        
        System.out.print("Descricao: ");
        String descricao = scanner.nextLine();
        
        System.out.print("Valor: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        
        FinanceManager.transacoes.add(new Transacao(descricao, valor, "DESPESA"));
        
        System.out.println("Despesa cadastrada com sucesso!");
    }
}
