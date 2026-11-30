# Sistema Bancário com Encapsulamento em Java

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

Pequeno sistema bancário que cadastra clientes, consulta os dados da conta e realiza depósitos, saques e transferências. Operações inválidas são bloqueadas por meio de encapsulamento e regras de negócio.

## Estrutura do projeto

```
sistema-bancario-java/
├── src/
│   ├── dominio/
│   │   └── ContaBancaria.java        # atributos privados, getters, setters e operações bancárias
│   └── test/
│       └── ContaBancariaTest01.java  # cadastra as contas, faz as operações e testa as validações
└── README.md
```

## A classe ContaBancaria

| Atributo | Tipo | Como pode ser alterado |
|----------|------|------------------------|
| `titular` | `String` | `setTitular()`: não aceita nulo, vazio ou só espaços |
| `numeroConta` | `int` | `setNumeroConta()`: precisa ser maior que zero |
| `saldo` | `double` | Apenas por `depositar()`, `sacar()` e `transferir()`. **Não existe `setSaldo()`.** |

### Regras das operações

| Operação | Regras | Se alguma regra não for cumprida |
|----------|--------|----------------------------------|
| `depositar(valor)` | Valor maior que zero e finito (não aceita `NaN` nem infinito) | Exibe mensagem e o saldo não muda |
| `sacar(valor)` | Valor maior que zero e finito, sem ultrapassar o saldo | Exibe mensagem e o saldo não muda |
| `transferir(destino, valor)` | Destino diferente de `null`, valor maior que zero e finito, saldo suficiente | Exibe mensagem e nenhuma das contas muda |

- `exibirDados()` imprime o titular, o número da conta e o saldo usando `this.titular`, `this.numeroConta` e `this.saldo`.
- Dois métodos `private` trabalham por dentro da classe: `isValorValido()` concentra a regra "maior que zero e finito", e `formatarValor()` exibe os valores no padrão brasileiro (`R$ 1.000,00`) em qualquer computador.
- A transferência reaproveita `sacar()` e `depositar()`, então até ela só altera o saldo pelas operações autorizadas.

## Saída do programa

```
========== CONTA 01 ==========
Titular: Rafael
Número da conta: 1001
Saldo: R$ 650,00

========== CONTA 02 ==========
Titular: Ana
Número da conta: 1002
Saldo: R$ 500,00

========== TESTANDO AS VALIDAÇÕES ==========
Conta 1001: depósito recusado. O valor precisa ser um número válido e maior que zero (recebido: -100,00).
Conta 1001: saque recusado. Saldo insuficiente (saldo: R$ 650,00 | saque: R$ 5.000,00).
Conta 1002: depósito recusado. O valor precisa ser um número válido e maior que zero (recebido: 0,00).
Conta 1002: saque recusado. O valor precisa ser um número válido e maior que zero (recebido: -50,00).
Conta 1002: depósito recusado. O valor precisa ser um número válido e maior que zero (recebido: NaN).
Conta 1001: saque recusado. O valor precisa ser um número válido e maior que zero (recebido: Infinity).
Erro: o titular não pode ser nulo, vazio ou conter apenas espaços.
Erro: o número da conta precisa ser maior que zero (recebido: 0).

Dados depois das tentativas:
Rafael (conta 1001): R$ 650,00
Ana (conta 1002): R$ 500,00

========== DESAFIO EXTRA: TRANSFERÊNCIA ==========
Rafael transfere R$ 150,00 para Ana...
Rafael: R$ 500,00
Ana: R$ 650,00

Transferências que precisam ser recusadas:
Conta 1001: transferência recusada. A conta de destino não pode ser nula.
Conta 1001: transferência recusada. O valor precisa ser um número válido e maior que zero (recebido: -20,00).
Conta 1001: transferência recusada. Saldo insuficiente (saldo: R$ 500,00 | transferência: R$ 10.000,00).
Rafael: R$ 500,00
Ana: R$ 650,00
```

## Testando as validações

**Operações inválidas.** `conta01.depositar(-100)`, `conta01.sacar(5000)`, `conta02.depositar(0)` e `conta02.sacar(-50)` foram todas recusadas com mensagem de erro, e os saldos continuaram em R$ 650,00 e R$ 500,00. O teste também confirma a recusa de `NaN`, de infinito, de titular em branco e de número de conta zero.

**`conta01.saldo = 999999;`** O código não chega a rodar, porque não compila. O Java mostra este erro:

```
src/test/ContaBancariaTest01.java:46: error: saldo has private access in ContaBancaria
        conta01.saldo = 999999;
               ^
```

**Por que o Java não permite essa alteração?** O atributo `saldo` foi declarado como `private`, e um membro `private` só pode ser acessado pelo código da própria classe `ContaBancaria`. A `ContaBancariaTest01` é outra classe, então o compilador bloqueia o acesso antes mesmo de o programa ser executado. Por isso essa linha está comentada no teste: se o comentário for removido, o projeto deixa de compilar.

## Por que o saldo não tem um setter público?

Porque o saldo não é um dado que se "preenche": ele é o resultado das operações feitas na conta. Se existisse um `setSaldo()` público, qualquer parte do programa poderia escrever `conta.setSaldo(999999)` e criar dinheiro do nada, ou zerar uma conta, sem passar pelas regras de depósito e saque.

Sem o setter, o saldo:

- pode ser **lido** por qualquer classe, com `getSaldo()`;
- só pode ser **alterado** por `depositar()`, `sacar()` e `transferir()`, que validam cada operação.

Esse é o papel do encapsulamento: a própria classe decide o que pode ser visto de fora e de que forma os seus dados podem ser alterados.

## Critérios de conclusão

- [x] Todos os atributos são privados.
- [x] Os getters e setters necessários funcionam, e não existe `setSaldo()`.
- [x] O saldo só é modificado por operações bancárias autorizadas.
- [x] Depósitos e saques inválidos são rejeitados.
- [x] `exibirDados()` apresenta as informações corretamente.
- [x] As duas contas têm saldos independentes (R$ 650,00 e R$ 500,00).
- [x] O motivo de o saldo não ter setter público está explicado acima.
- [x] Desafio extra: Rafael transfere R$ 150,00 para Ana e os saldos ficam em R$ 500,00 e R$ 650,00.

## Como executar

**Pré-requisito:** JDK 8 ou superior (testado com o JDK 21).

### Pela IDE (IntelliJ, NetBeans, Eclipse ou VS Code)

1. Crie um projeto Java e copie as pastas `dominio` e `test` para a pasta de código-fonte (`src`, ou `src/main/java` em projetos Maven).
2. Abra `ContaBancariaTest01` no pacote `test` e execute o método `main`.

### Pelo terminal

```bash
cd sistema-bancario-java
javac -encoding UTF-8 -d out src/dominio/*.java src/test/*.java
java -cp out test.ContaBancariaTest01
```

## Autor

Desenvolvido por **Gustavo Steferson de Souza Rocha**, estudante de Análise e Desenvolvimento de Sistemas.
