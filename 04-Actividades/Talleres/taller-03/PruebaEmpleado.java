/*
 * Taller N.2 - Programacion 1
 * Grupo: ___ Fecha: ___
 * Integrante 1: Miguel Quiroz 8-1031-1709
 * Integrante 2: Norlan Gago 20-53-8721
 */
public class PruebaEmpleado {

    public static void main(String[] args) {

        // ===== Ejercicio 2: crear dos objetos Empleado =====
        Empleado empleado1 = new Empleado();
        empleado1.nombre = "Ana Perez";
        empleado1.cedula = "8-123-4567";
        empleado1.cargo = "Analista";
        empleado1.salarioBase = 900.0;
        empleado1.aniosServicio = 3;
        empleado1.esSupervisor = false;

        Empleado empleado2 = new Empleado();
        empleado2.nombre = "Carlos Gomez";
        empleado2.cedula = "8-987-6543";
        empleado2.cargo = "Supervisor de Planta";
        empleado2.salarioBase = 950.0;
        empleado2.aniosServicio = 5;
        empleado2.esSupervisor = true;

        // ===== Ejercicio 3: bono de antiguedad y salario total =====
        double bono1 = empleado1.salarioBase * 0.05 * empleado1.aniosServicio;
        double bono2 = empleado2.salarioBase * 0.05 * empleado2.aniosServicio;

        // ===== Ejercicio 5 (reto): bono extra de 150.0 si es supervisor =====
        if (empleado1.esSupervisor) {
            bono1 = bono1 + 150.0;
        }
        if (empleado2.esSupervisor) {
            bono2 = bono2 + 150.0;
        }

        double totalEmpleado1 = empleado1.salarioBase + bono1;
        double totalEmpleado2 = empleado2.salarioBase + bono2;

        // ===== Mostrar los datos de ambos empleados =====
        System.out.println("----- EMPLEADO 1 -----");
        System.out.println("Nombre: " + empleado1.nombre);
        System.out.println("Cedula: " + empleado1.cedula);
        System.out.println("Cargo: " + empleado1.cargo);
        System.out.println("Salario base: " + empleado1.salarioBase);
        System.out.println("Anios de servicio: " + empleado1.aniosServicio);
        System.out.println("Es supervisor: " + empleado1.esSupervisor);
        System.out.println("Bono: " + bono1);
        System.out.println("Salario total: " + totalEmpleado1);

        System.out.println("\n----- EMPLEADO 2 -----");
        System.out.println("Nombre: " + empleado2.nombre);
        System.out.println("Cedula: " + empleado2.cedula);
        System.out.println("Cargo: " + empleado2.cargo);
        System.out.println("Salario base: " + empleado2.salarioBase);
        System.out.println("Anios de servicio: " + empleado2.aniosServicio);
        System.out.println("Es supervisor: " + empleado2.esSupervisor);
        System.out.println("Bono: " + bono2);
        System.out.println("Salario total: " + totalEmpleado2);

        // ===== Ejercicio 4: comparar el salario total de ambos =====
        System.out.println("\n----- COMPARACION -----");
        if (totalEmpleado1 > totalEmpleado2) {
            System.out.println("Empleado 1 (" + empleado1.nombre + ") tiene el salario total mas alto.");
        } else if (totalEmpleado2 > totalEmpleado1) {
            System.out.println("Empleado 2 (" + empleado2.nombre + ") tiene el salario total mas alto.");
        } else {
            System.out.println("Ambos empleados tienen el mismo salario total.");
        }
    }
}
