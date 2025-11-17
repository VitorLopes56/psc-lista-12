public class TesteEncapsulamento {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria();

        conta.setNumeroConta("12345-6");
        conta.setTitular("Vitor Lopes");

        System.out.println("\n--- Teste de Depósitos e Saques ---");
        conta.depositar(500);         // Sucesso
        conta.depositar(-50);         // Erro

        conta.sacar(200);             // Sucesso
        conta.sacar(400);             // Erro: saldo insuficiente
        conta.sacar(-10);             // Erro: valor inválido

        System.out.println("\nSaldo final da conta: R$ " + conta.getSaldo());
    }
}
