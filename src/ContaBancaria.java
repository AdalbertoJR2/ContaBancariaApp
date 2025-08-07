public class ContaBancaria {
    private double saldo;
    private double chequeEspecial;
    private double chequeEspecialUsado;

    public ContaBancaria(double depositoInicial) {
        this.saldo = depositoInicial;
        if (depositoInicial <= 500) {
            this.chequeEspecial = 50.0;
        } else {
            this.chequeEspecial = depositoInicial * 0.5;
        }
        this.chequeEspecialUsado = 0;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getChequeEspecial() {
        return chequeEspecial - chequeEspecialUsado;
    }

    public boolean estaUsandoChequeEspecial() {
        return chequeEspecialUsado > 0;
    }

    public void depositar(double valor) {
        if (chequeEspecialUsado > 0) {
            double taxa = chequeEspecialUsado * 0.2;
            double totalDevido = chequeEspecialUsado + taxa;

            if (valor >= totalDevido) {
                valor -= totalDevido;
                chequeEspecialUsado = 0;
                System.out.println("Dívida do cheque especial quitada com taxa de 20%.");
            } else {
                chequeEspecialUsado -= valor / 1.2;
                System.out.println("Parte do cheque especial foi quitada com o depósito.");
                valor = 0;
            }
        }

        saldo += valor;
    }

    public boolean sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            return true;
        } else if (valor <= saldo + getChequeEspecial()) {
            double restante = valor - saldo;
            saldo = 0;
            chequeEspecialUsado += restante;
            return true;
        } else {
            return false;
        }
    }

    public boolean pagarBoleto(double valor) {
        return sacar(valor);
    }
}
