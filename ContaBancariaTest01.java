package test;

import dominio.ContaBancaria;

import java.util.Locale;

public class ContaBancariaTest01 {
    public static void main(String[] args) {
        // Cadastro usando os setters (o saldo das duas contas começa em 0,00)
        ContaBancaria conta01 = new ContaBancaria();
        conta01.setTitular("Rafael");
        conta01.setNumeroConta(1001);

        ContaBancaria conta02 = new ContaBancaria();
        conta02.setTitular("Ana");
        conta02.setNumeroConta(1002);

        // Operações válidas
        conta01.depositar(1000);
        conta01.sacar(350);
        conta02.depositar(500);

        System.out.println("========== CONTA 01 ==========");
        conta01.exibirDados();

        System.out.println("\n========== CONTA 02 ==========");
        conta02.exibirDados();

        // Testando as validações: todas estas operações precisam ser recusadas
        System.out.println("\n========== TESTANDO AS VALIDAÇÕES ==========");
        conta01.depositar(-100);
        conta01.sacar(5000);
        conta02.depositar(0);
        conta02.sacar(-50);
        conta02.depositar(Double.NaN);
        conta01.sacar(Double.POSITIVE_INFINITY);
        conta01.setTitular("   ");
        conta02.setNumeroConta(0);

        Locale brasil = Locale.forLanguageTag("pt-BR"); // para exibir os valores como R$ 1.000,00
        System.out.println("\nDados depois das tentativas:");
        System.out.printf(brasil, "%s (conta %d): R$ %,.2f%n", conta01.getTitular(), conta01.getNumeroConta(), conta01.getSaldo());
        System.out.printf(brasil, "%s (conta %d): R$ %,.2f%n", conta02.getTitular(), conta02.getNumeroConta(), conta02.getSaldo());

        // Acesso direto ao atributo privado:
        // conta01.saldo = 999999;
        //
        // Se tirar o comentário da linha acima, o código NÃO COMPILA:
        //   error: saldo has private access in ContaBancaria
        // saldo é private: só o código dentro da classe ContaBancaria pode alterá-lo.
        // E como não existe setSaldo(), o saldo só muda por depositar(), sacar() e transferir(),
        // que validam cada operação antes de mexer no dinheiro.

        // Desafio extra: transferência
        System.out.println("\n========== DESAFIO EXTRA: TRANSFERÊNCIA ==========");
        System.out.println("Rafael transfere R$ 150,00 para Ana...");
        conta01.transferir(conta02, 150);
        System.out.printf(brasil, "%s: R$ %,.2f%n", conta01.getTitular(), conta01.getSaldo());
        System.out.printf(brasil, "%s: R$ %,.2f%n", conta02.getTitular(), conta02.getSaldo());

        System.out.println("\nTransferências que precisam ser recusadas:");
        conta01.transferir(null, 100);
        conta01.transferir(conta02, -20);
        conta01.transferir(conta02, 10000);
        System.out.printf(brasil, "%s: R$ %,.2f%n", conta01.getTitular(), conta01.getSaldo());
        System.out.printf(brasil, "%s: R$ %,.2f%n", conta02.getTitular(), conta02.getSaldo());
    }
}
