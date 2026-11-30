package dominio;

import java.util.Locale;

public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo; // começa em 0.0 e só muda por depositar(), sacar() e transferir()

    // ===== SETTERS (não existe setSaldo de propósito) =====

    public void setTitular(String titular) {
        // null é testado primeiro: se for null, o || nem chega a chamar titular.trim()
        if (titular == null || titular.trim().isEmpty()) {
            System.out.println("Erro: o titular não pode ser nulo, vazio ou conter apenas espaços.");
        } else {
            this.titular = titular; // this.titular = atributo | titular = parâmetro
        }
    }

    public void setNumeroConta(int numeroConta) {
        if (numeroConta <= 0) {
            System.out.println("Erro: o número da conta precisa ser maior que zero (recebido: " + numeroConta + ").");
        } else {
            this.numeroConta = numeroConta;
        }
    }

    // ===== GETTERS =====

    public String getTitular() {
        return this.titular;
    }

    public int getNumeroConta() {
        return this.numeroConta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    // ===== OPERAÇÕES BANCÁRIAS =====

    public void depositar(double valor) {
        if (!isValorValido(valor)) {
            System.out.println("Conta " + this.numeroConta + ": depósito recusado. O valor precisa ser um número válido e maior que zero (recebido: " + formatarValor(valor) + ").");
        } else {
            this.saldo += valor;
        }
    }

    public void sacar(double valor) {
        if (!isValorValido(valor)) {
            System.out.println("Conta " + this.numeroConta + ": saque recusado. O valor precisa ser um número válido e maior que zero (recebido: " + formatarValor(valor) + ").");
        } else if (valor > this.saldo) {
            System.out.println("Conta " + this.numeroConta + ": saque recusado. Saldo insuficiente (saldo: R$ " + formatarValor(this.saldo) + " | saque: R$ " + formatarValor(valor) + ").");
        } else {
            this.saldo -= valor;
        }
    }

    public void exibirDados() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.println("Saldo: R$ " + formatarValor(this.saldo));
    }

    // ===== DESAFIO EXTRA =====

    public void transferir(ContaBancaria destino, double valor) {
        if (destino == null) {
            System.out.println("Conta " + this.numeroConta + ": transferência recusada. A conta de destino não pode ser nula.");
        } else if (!isValorValido(valor)) {
            System.out.println("Conta " + this.numeroConta + ": transferência recusada. O valor precisa ser um número válido e maior que zero (recebido: " + formatarValor(valor) + ").");
        } else if (valor > this.saldo) {
            System.out.println("Conta " + this.numeroConta + ": transferência recusada. Saldo insuficiente (saldo: R$ " + formatarValor(this.saldo) + " | transferência: R$ " + formatarValor(valor) + ").");
        } else {
            // Reaproveita as operações autorizadas: até a transferência muda o saldo só por saque e depósito
            this.sacar(valor);
            destino.depositar(valor);
        }
    }

    // ===== MÉTODOS AUXILIARES PRIVADOS (só a própria classe usa) =====

    // Double.isFinite() é false para NaN e para infinito; NaN > 0 também é false
    private boolean isValorValido(double valor) {
        return Double.isFinite(valor) && valor > 0;
    }

    // Formata no padrão brasileiro em qualquer computador: 1000.0 -> "1.000,00"
    private String formatarValor(double valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "%,.2f", valor);
    }
}
