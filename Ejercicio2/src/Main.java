public class Main {
    public static void main(String[] args) {
        // Probar errores en constructor
        try {
            new CuentaBancaria(Banco.generarNumeroCuenta(), "", 100);
        } catch (Exception e) {
            System.out.println("ERROR TITULAR VACÍO → OK");
        }

        try {
            new CuentaBancaria(Banco.generarNumeroCuenta(), "Juan", -10);
        } catch (Exception e) {
            System.out.println("ERROR SALDO NEGATIVO → OK");
        }

        Banco banco = new Banco("Banco Central");

        // Crear cuentas válidas
        CuentaAhorros a1 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Ana", 200, 0.05);
        CuentaAhorros a2 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Luis", 0, 0.03);

        CuentaCorriente c1 = new CuentaCorriente(Banco.generarNumeroCuenta(), "Pedro", 300, 200);
        CuentaCorriente c2 = new CuentaCorriente(Banco.generarNumeroCuenta(), "Marta", 100, 100);

        CuentaInversion i1 = new CuentaInversion(Banco.generarNumeroCuenta(), "Diego", 500, 50, 0.12);
        CuentaInversion i2 = new CuentaInversion(Banco.generarNumeroCuenta(), "Laura", 800, 100, 0.10);

        banco.abrirCuenta(a1);
        banco.abrirCuenta(a2);
        banco.abrirCuenta(c1);
        banco.abrirCuenta(c2);
        banco.abrirCuenta(i1);
        banco.abrirCuenta(i2);

        // Depósitos y retiros
        try {
            a1.retirar(180);
        } catch (Exception e) {
            System.out.println("RETIRO AHORRO FALLÓ → " + e.getMessage());
        }

        // Retiro con saldo insuficiente
        try {
            c2.retirar(500);
        } catch (Exception e) {
            System.out.println("ERROR SALDO INSUFICIENTE → OK");
        }

        // Transferencia exitosa
        try {
            banco.transferir(a1.getNumeroCuenta(), c1.getNumeroCuenta(), 50);
            System.out.println("Transferencia exitosa");
        } catch (Exception e) {
            System.out.println("ERROR EN TRANSFERENCIA");
        }

        // Transferencia fallida
        try {
            banco.transferir(a2.getNumeroCuenta(), c2.getNumeroCuenta(), 9999);
        } catch (Exception e) {
            System.out.println("TRANSFERENCIA FALLIDA → " + e.getMessage());
        }

        // Aplicar intereses (debe fallar para a2)
        try {
            banco.aplicarInteresesAhorros();
        } catch (CuentaInactivaException e) {
            System.out.println("Cuenta inactiva detectada → OK");
        }

        // Saldo total
        System.out.println("Saldo total: " + banco.obtenerSaldoTotal());

        // Ordenar cuentas
        banco.ordenarPorSaldo();
        System.out.println("Cuentas ordenadas por saldo.");
    }
}
