public class ListarMovimentacoes {

    static void executar() {
        System.out.println("=== LISTAR MOVIMENTACOES ===");
        System.out.println();

        if (FinanceManager.transacoes.isEmpty()) {
            System.out.println("Nenhuma movimentacao cadastrada.");
            return;
        }

        int contador = 1;
        for (Transacao t : FinanceManager.transacoes) {
            System.out.println(contador + ". " + t.descricao + " | R$ " + t.valor + " | " + t.tipo);
            contador++;
        }
    }
}
