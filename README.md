Estudando JAVA e sua sintaxe.

# 💳 Projeto: Conta Bancária em Java

Este é um projeto em Java que simula uma conta bancária com as seguintes funcionalidades:

- Consultar saldo
- Consultar cheque especial
- Depositar dinheiro
- Sacar dinheiro
- Pagar boletos
- Verificar se a conta está usando cheque especial

Também foi implementado um **menu interativo** no console para facilitar a execução das operações.

## 🛠️ Tecnologias utilizadas

- Java 8 ou superior
- Terminal (ou IDE como Eclipse, IntelliJ ou VS Code)

## 📜 Regras do sistema

- A conta possui um limite de cheque especial somado ao saldo.
- O valor do cheque especial é definido na criação da conta:
    - Se o depósito inicial for **R$500 ou menos**, o limite será **R$50,00**.
    - Se o depósito for **acima de R$500**, o limite será **50% do valor depositado**.
- Se o cheque especial for utilizado, será cobrada uma **taxa de 20% sobre o valor usado**, assim que a conta receber novo depósito.

## 📁 Estrutura do projeto

