public class Main {
    public static void main(String[] args){
        try {
            // Crear vehículos con validaciones
            //Auto auto1 = new Auto("Toyota", "Corolla", 2020, -15);
            Auto auto1 = new Auto("Toyota", "Corolla", 2020, 15000);
            Auto auto2 = new Auto("Ford", "F150", 2022, 12000, 5);
            Moto moto1 = new Moto("Yamaha", "R3", 2021, 5000, 300);
            Moto moto2 = new Moto("Honda", "CBR500R", 2019, 4500, 250);
            Camion camion1 = new Camion("Volvo", "FH", 2018, 45000, 20);
            Camion camion2 = new Camion("Mercedes", "Actros", 2020, 50000, 25);

            // Crear concesionaria
            Concesionaria concesionaria = new Concesionaria();

            // Agregar vehículos al inventario
            concesionaria.agregarVehiculo(auto1);
            concesionaria.agregarVehiculo(auto2);
            concesionaria.agregarVehiculo(moto1);
            concesionaria.agregarVehiculo(moto2);
            concesionaria.agregarVehiculo(camion1);
            concesionaria.agregarVehiculo(camion2);

            // Calcular impuestos
            System.out.println("Total impuestos: " + concesionaria.calcularTotalImpuestos());

            // Obtener y mostrar vehículo más caro
            Vehiculo vehiculoMasCaro = concesionaria.obtenerVehiculoMasCaro();
            System.out.println("Vehículo más caro: " + vehiculoMasCaro);

            // Ordenar vehículos por precio y mostrar inventario
            concesionaria.ordenarPorPrecio();
            System.out.println("\nInventario ordenado por precio:");
            concesionaria.mostrarInventario();

        } catch (IllegalArgumentException | NullPointerException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
