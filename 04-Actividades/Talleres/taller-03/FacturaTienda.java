/*
 * Taller N.2 - Programacion 1
 * Grupo: ___ Fecha: ___
 * Integrante 1: Miguel Quiroz 8-1031-1709
 * Integrante 2: Norlan Gago 20-53-8721
 */
public class FacturaTienda {

    public static void main(String[] args) {

        String nombreProducto = "Cuaderno";
        int cantidad = 10;
        double precioUnitario = 5.0;
        boolean aplicaDescuento = true;

        final double TASA_ITBMS = 0.07; // 7%

        double subtotal = cantidad * precioUnitario;
        double montoITBMS = subtotal * TASA_ITBMS;
        double total = subtotal + montoITBMS;

        System.out.println("----- FACTURA -----");
        System.out.println("Producto: " + nombreProducto);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("ITBMS (7%): " + montoITBMS);
        System.out.println("Total a pagar: " + total);

        double descuento = subtotal * 0.10;
        double totalConDescuento = 0;

        if (aplicaDescuento) {
            totalConDescuento = subtotal + (subtotal * TASA_ITBMS) - (subtotal * 0.10);
        }

        System.out.println("\n----- CON DESCUENTO -----");
        System.out.println("Descuento aplicado (10%): " + descuento);
        System.out.println("Total final: " + totalConDescuento);

        int a = 7, b = 4, c = 2, d = 5;

        boolean resultado = (a % b == 3) && (c * d > 8 || a - b <= c);

        System.out.println("\n----- EXPRESION BOOLEANA -----");
        System.out.println("(a % b == 3) && (c * d > 8 || a - b <= c) = " + resultado);

        int retoFinal = a * b - c % d;

        System.out.println("\n----- RETO FINAL -----");
        System.out.println("retoFinal = a * b - c % d = " + retoFinal);
    }
}
