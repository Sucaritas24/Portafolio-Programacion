/**
 * Ficha de matrícula estudiantil UTP.
 * Calcula el subtotal y el total a pagar según los créditos matriculados.
 *
 * @author Miguel Quiroz - 8-1031-1709, Norlan gago 20-53-8721
 * @version 1.0
 */
public class PerfilEstudianteUTP {
    public static void main(String[] args) {
        // ==============================================================
        // NIVEL 1: IDENTIFICADORES Y TIPOS DE DATOS PRIMITIVOS
        // ==============================================================
        // TODO 2.1: identificador corregido a camelCase
        String primerNombre = "Juan Pablo";
        // TODO 2.2: identificador corregido a camelCase (sin guion medio)
        int creditosMatriculados = 18;
        // TODO 2.3: tipo de dato corregido a double para conservar decimales
        double costoCredito = 15.50;
        // TODO 2.4: tipo de dato corregido a boolean (sin comillas)
        boolean estaPazYSalvo = true;
        // TODO 2.5: variable char con la inicial del segundo nombre
        char inicialSegundoNombre = 'M';
        // ==============================================================
        // NIVEL 2: CONSTANTES (final) E INMUTABILIDAD
        // ==============================================================
        // TODO 3.1: constante declarada con 'final' y UPPER_SNAKE_CASE
        final double CARNET_ESTUDIANTIL = 5.00;
        // TODO 3.2: se elimina la línea que reasignaba la constante
        // (CARNET_ESTUDIANTIL ya no se modifica, por ser 'final')
        // ==============================================================
        // NIVEL 3: CÁLCULO ARITMÉTICO Y SALIDA FORMATO COMPROBANTE
        // ==============================================================
        // TODO 4: cálculo con las variables y constantes corregidas
        double subtotalMatricula = creditosMatriculados * costoCredito;
        double totalPagar = subtotalMatricula + CARNET_ESTUDIANTIL;
        System.out.println("==========================================");
        System.out.println("    FICHA DE MATRÍCULA ESTUDIANTIL UTP");
        System.out.println("==========================================");
        System.out.println("Estudiante : " + primerNombre + " " + inicialSegundoNombre + ".");
        System.out.println("Paz y Salvo: " + estaPazYSalvo);
        System.out.println("Subtotal   : $" + subtotalMatricula);
        System.out.println("Total      : $" + totalPagar);
        System.out.println("==========================================");
    }
}
