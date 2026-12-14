import java.util.Scanner;

public class CadastrarReceita {

    static void executar(Scanner scanner) {
        System.out.println("=== CADASTRAR RECEITA ===");
        
        System.out.print("Descricao: ");
        String descricao = scanner.nextLine();
        
        System.out.print("Valor: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        
        FinanceManager.transacoes.add(new Transacao(descricao, valor, "RECEITA"));
        
        System.out.println("Receita cadastrada com sucesso!");
    }
}
