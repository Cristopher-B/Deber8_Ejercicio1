public class CuentaBancaria {
    private String numeroCuenta;
    private String titular;
    protected double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        if (numeroCuenta == null || numeroCuenta.isEmpty())
            throw new IllegalArgumentException("Número de cuenta inválido.");

        if (titular == null || titular.isEmpty())
            throw new IllegalArgumentException("Titular inválido.");

        if (saldo < 0)
            throw new IllegalArgumentException("El saldo no puede ser negativo.");

        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        if (monto <= 0)
            throw new MontoInvalidoException("El monto a depositar debe ser positivo.");
        saldo += monto;
    }

    public void retirar(double monto) throws SaldoInsuficienteExceptions {
        if (monto <= 0)
            throw new MontoInvalidoException("Monto inválido.");

        if (monto > saldo)
            throw new SaldoInsuficienteExceptions("Saldo insuficiente.");

        saldo -= monto;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return "Cuenta{" + numeroCuenta + ", titular='" + titular + "', saldo=" + saldo + "}";
    }
}
