public class Auto extends Vehiculo{
    private int numeroPuertas;

    public Auto(String marca, String modelo, int anio, double precio, int numeroPuertas) {
        super(marca, modelo, anio, precio);
        if (numeroPuertas < 0){
            throw new IllegalArgumentException("El numero de puestas no puede ser menor a o");
        }
        this.numeroPuertas = numeroPuertas;
    }

    public Auto(String marca, String modelo, int anio, double precio) {
        super(marca, modelo, anio, precio);
        this.numeroPuertas = 4; // Valor por defecto
    }

    @Override
    public double calcularImpuestoCirculacion() {
        return getPrecio()*0.05;
    }

    @Override
    public String toString(){
        return super.toString() + ", Puertas: " + numeroPuertas;
    }
}
