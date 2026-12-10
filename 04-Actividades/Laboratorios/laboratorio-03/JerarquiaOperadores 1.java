public class JerarquiaOperadores {
    public static void main(String[] args) {

        // Tarea 2 y 3: resultado = 10 + 5 * 2 - 8 / 4
        // Calculo a mano respetando la jerarquia de operadores:
        // 1) 5 * 2 = 10
        // 2) 8 / 4 = 2
        // 3) 10 + 10 - 2 = 18
        int resultado = 10 + 5 * 2 - 8 / 4;
        System.out.println("Resultado de 10 + 5 * 2 - 8 / 4 = " + resultado);

        // Tarea 4: (a + b) * c - a / b
        int a = 4;
        int b = 3;
        int c = 2;

        // Orden de resolucion:
        // 1) (a + b) = 7            -> parentesis primero
        // 2) 7 * c = 14             -> multiplicacion
        // 3) a / b = 4 / 3 = 1      -> division entera
        // 4) 14 - 1 = 13            -> resta final
        int expresion = (a + b) * c - a / b;
        System.out.println("Resultado de (a + b) * c - a / b = " + expresion);

        // Tarea 5: expresion booleana (x > y) && (z < y)
        int x = 6, y = 3, z = 2;
        boolean comparacion = (x > y) && (z < y);
        System.out.println("Resultado de (x > y) && (z < y) = " + comparacion);
    }
}
