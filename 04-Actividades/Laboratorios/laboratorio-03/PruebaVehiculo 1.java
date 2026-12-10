public class PruebaVehiculo {
    public static void main(String[] args) {

        // Tarea 3: creacion de un objeto Vehiculo y asignacion de atributos
        Vehiculo miAuto = new Vehiculo();
        miAuto.marca = "Toyota";
        miAuto.modelo = "Corolla";
        miAuto.anio = 2024;
        miAuto.precio = 18500.0;

        // Tarea 4: mostrar los valores de los atributos del objeto
        System.out.println("Vehiculo 1:");
        System.out.println("Marca: " + miAuto.marca);
        System.out.println("Modelo: " + miAuto.modelo);
        System.out.println("Anio: " + miAuto.anio);
        System.out.println("Precio: " + miAuto.precio);

        // Tarea 5: reto final - segundo objeto y comparacion de precios
        Vehiculo otroAuto = new Vehiculo();
        otroAuto.marca = "Honda";
        otroAuto.modelo = "Civic";
        otroAuto.anio = 2023;
        otroAuto.precio = 17200.0;

        System.out.println("\nVehiculo 2:");
        System.out.println("Marca: " + otroAuto.marca);
        System.out.println("Modelo: " + otroAuto.modelo);
        System.out.println("Anio: " + otroAuto.anio);
        System.out.println("Precio: " + otroAuto.precio);

        if (miAuto.precio > otroAuto.precio) {
            System.out.println("\nEl vehiculo con el precio mas alto es: " + miAuto.marca + " " + miAuto.modelo);
        } else {
            System.out.println("\nEl vehiculo con el precio mas alto es: " + otroAuto.marca + " " + otroAuto.modelo);
        }
    }
}
