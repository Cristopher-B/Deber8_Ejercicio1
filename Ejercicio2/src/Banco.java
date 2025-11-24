import java.util.ArrayList;
import java.util.Random;

public class Banco {
    private ArrayList<CuentaBancaria> cuentas;
    private String nombre;

    public Banco(String nombre) {
        if (nombre == null || nombre.isEmpty())
            throw new IllegalArgumentException("Nombre inválido.");

        this.nombre = nombre;
        this.cuentas = new ArrayList<>();
    }

    public static String generarNumeroCuenta() {
        Random r = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 10; i++)
            sb.append(r.nextInt(10));

        return sb.toString();
    }

    public void abrirCuenta(CuentaBancaria cuenta) {
        if (cuenta == null)
            throw new NullPointerException("Cuenta null.");
        cuentas.add(cuenta);
    }

    public void transferir(String origen, String destino, double monto)
            throws SaldoInsuficienteExceptions {

        if (monto <= 0)
            throw new MontoInvalidoException("Monto inválido.");

        CuentaBancaria c1 = buscarCuenta(origen);
        CuentaBancaria c2 = buscarCuenta(destino);

        if (c1 == null || c2 == null)
            throw new IllegalArgumentException("Cuenta no encontrada.");

        c1.retirar(monto);
        c2.depositar(monto);
    }

    private CuentaBancaria buscarCuenta(String numero) {
        for (CuentaBancaria c : cuentas)
            if (c.getNumeroCuenta().equals(numero))
                return c;
        return null;
    }

    public void aplicarInteresesAhorros() {
        for (CuentaBancaria c : cuentas) {
            if (c instanceof CuentaAhorros) {
                if (c.getSaldo() == 0)
                    throw new CuentaInactivaException("La cuenta está inactiva.");

                ((CuentaAhorros) c).aplicarInteres();
            }
        }
    }

    public double obtenerSaldoTotal() {
        if (cuentas.isEmpty())
            throw new IllegalStateException("El banco no tiene cuentas.");

        double total = 0;
        for (CuentaBancaria c : cuentas)
            total += c.getSaldo();

        return total;
    }

    public void ordenarPorSaldo() {
        for (int i = 0; i < cuentas.size() - 1; i++) {
            for (int j = 0; j < cuentas.size() - i - 1; j++) {
                if (cuentas.get(j).getSaldo() > cuentas.get(j + 1).getSaldo()) {
                    CuentaBancaria aux = cuentas.get(j);
                    cuentas.set(j, cuentas.get(j + 1));
                    cuentas.set(j + 1, aux);
                }
            }
        }
    }
}
