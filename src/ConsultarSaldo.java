public class ConsultarSaldo {

    static void executar() {
        System.out.println("=== CONSULTAR SALDO ===");

        double saldo = 0;

        for (Transacao t : FinanceManager.transacoes){
            if (t.tipo.equals("RECEITA")) {
                saldo += t.valor;
            } else {
                saldo -= t.valor;
            }
        }

        System.out.println("Saldo atual: R$ " + saldo);

    }
}
