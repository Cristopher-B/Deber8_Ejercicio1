import java.util.ArrayList;
import java.util.Collections;

public class Concesionaria {
    private ArrayList<Vehiculo> inventario;

    public Concesionaria() {
        inventario = new ArrayList<>();
    }

    public void agregarVehiculo(Vehiculo v){
        if (v == null){
            throw new NullPointerException("El vehiculo no puede ser nulo");
        }
        inventario.add(v);
    }

    public double calcularTotalImpuestos(){
        if (inventario.isEmpty()){
            throw new IllegalStateException("No hay vehiculos en el inventario");
        }
        double totalImpuestos=0;
        for (Vehiculo v: inventario){
            totalImpuestos += v.calcularImpuestoCirculacion();
        }
        return totalImpuestos;
    }

    public Vehiculo obtenerVehiculoMasCaro(){
        if (inventario.isEmpty()){
            throw new IllegalStateException("No hay vehiculos en el inventario");
        }
        Vehiculo vehiculoMasCaro=inventario.get(0);
        for (Vehiculo v: inventario){
            if (v.getPrecio() > vehiculoMasCaro.getPrecio()){
                vehiculoMasCaro = v;
            }
        }
        return vehiculoMasCaro;
    }

    public void ordenarPorPrecio(){
        Collections.sort(inventario, (v1, v2) -> Double.compare(v1.getPrecio(), v2.getPrecio()));
    }

    public void mostrarInventario() {
        for (Vehiculo v : inventario) {
            System.out.println(v);
        }
    }
}