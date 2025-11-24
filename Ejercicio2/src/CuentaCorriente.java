public class CuentaCorriente extends CuentaBancaria {
    private double limiteCredito;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double limiteCredito) {
        super(numeroCuenta, titular, saldo);

        if (limiteCredito < 0)
            throw new IllegalArgumentException("Límite de crédito inválido.");

        this.limiteCredito = limiteCredito;
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteExceptions {
        if (monto <= 0)
            throw new MontoInvalidoException("Monto inválido.");

        if (monto > saldo + limiteCredito)
            throw new SaldoInsuficienteExceptions("Excede el límite de crédito.");

        saldo -= monto;
    }
}
