//*Integrantes: Thifany Vega 8-1032-2191 Norlan Gago 20-53-8721 */ 
/*
 * Fecha: 14/09/2026
 * Grupo N.: 3 (Teams)
 */
public class DatosPersonales {
    public static void main(String[] args) {

        // Tarea 2: declaracion de variables con su tipo de dato correcto
        String nombre = "Juan Perez";
        int edad = 20;
        double estatura = 1.75;
        boolean esInscrito = true;
        char inicial = 'J';

        // Tarea 3: constante PI de tipo double
        final double PI = 3.1416;

        // Tarea 4: impresion de variables y constante, cada una en su linea
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Estatura: " + estatura);
        System.out.println("Esta inscrito: " + esInscrito);
        System.out.println("Inicial: " + inicial);
        System.out.println("PI: " + PI);

        // Tarea 5: operadores aritmeticos entre dos variables enteras
        int num1 = 15;
        int num2 = 4;

        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        int division = num1 / num2;
        int modulo = num1 % num2;

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);
        System.out.println("Division: " + division);
        System.out.println("Modulo: " + modulo);

        // Tarea 6: operadores relacionales y logicos
        boolean resultado = (num1 > num2) && (num1 != num2);
        System.out.println("Resultado (num1 > num2 && num1 != num2): " + resultado);
    }
}
