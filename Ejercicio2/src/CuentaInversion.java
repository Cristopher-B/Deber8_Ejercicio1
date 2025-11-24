public class CuentaInversion extends CuentaBancaria {
    private double montoMinimo;
    private double rendimientoAnual;

    public CuentaInversion(String numeroCuenta, String titular, double saldo,
                           double montoMinimo, double rendimientoAnual) {
        super(numeroCuenta, titular, saldo);

        if (montoMinimo <= 0)
            throw new IllegalArgumentException("El monto mínimo debe ser mayor a 0.");

        if (rendimientoAnual < 0)
            throw new IllegalArgumentException("Rendimiento anual inválido.");

        this.montoMinimo = montoMinimo;
        this.rendimientoAnual = rendimientoAnual;
    }

    @Override
    public void depositar(double monto) {
        if (monto < montoMinimo)
            throw new MontoInvalidoException("El monto es menor al mínimo permitido.");
        saldo += monto;
    }

    public double calcularRendimiento() {
        return saldo * (rendimientoAnual / 12);
    }

    public double calcularRendimiento(int meses) {
        return saldo * (rendimientoAnual / 12) * meses;
    }
}
