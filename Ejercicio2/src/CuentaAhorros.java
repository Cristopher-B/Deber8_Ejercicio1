public class CuentaAhorros extends CuentaBancaria {
    private double tasaInteres;

    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteres) {
        super(numeroCuenta, titular, saldo);

        if (tasaInteres < 0 || tasaInteres > 1)
            throw new IllegalArgumentException("La tasa de interés debe estar entre 0 y 1.");

        this.tasaInteres = tasaInteres;
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteExceptions {
        if (monto <= 0)
            throw new MontoInvalidoException("El monto debe ser positivo.");

        if (saldo - monto < 50)
            throw new SaldoInsuficienteExceptions("No se permite que el saldo quede por debajo de 50.");

        saldo -= monto;
    }

    public void aplicarInteres() {
        saldo += saldo * tasaInteres;
    }
}
