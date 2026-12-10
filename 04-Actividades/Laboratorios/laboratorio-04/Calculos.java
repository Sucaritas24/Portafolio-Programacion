
public class Calculos {

    public static final double VOLTAJE_MIN = 108;   // Version A
    public static final double VOLTAJE_MAX = 132;   // Version A
    public static final double TARIFA_BASE = 0.15;   // Version A ($/kWh)
    public static final double LIMITE_BAJO = 100;   // Version A (kWh)
    public static final double LIMITE_MEDIO = 300;  // Version A (kWh)


    public static double calcularPotencia(double voltaje, double corriente) {
        return voltaje * corriente;
    }

 
    public static boolean esVoltajeSeguro(double voltaje) {
        return voltaje >= VOLTAJE_MIN && voltaje <= VOLTAJE_MAX;
    }

  
    public static void imprimirEncabezado(String cliente) {
        System.out.println("=== FACTURA DE ENERGIA  ===");
        System.out.println("Cliente: " + cliente);
    }

    
    public static String clasificarConsumo(double kwh) {
        if (kwh < LIMITE_BAJO) {
            return "BAJO";
        } else if (kwh < LIMITE_MEDIO) {
            return "MEDIO";
        } else {
            return "ALTO";
        }
    }

    
    public static double promedio(double[] lecturas) {
        if (lecturas.length == 0) {
            return 0;
        }
        double suma = 0;
        for (double l : lecturas) {
            suma += l;
        }
        return suma / lecturas.length;
    }


    public static void aplicarFactor(double[] lecturas, double factor) {
        for (int i = 0; i < lecturas.length; i++) {
            lecturas[i] = lecturas[i] * factor;
        }
    }

    public static double[] copiaEscalada(double[] lecturas, double factor) {
        double[] copia = new double[lecturas.length];
        for (int i = 0; i < lecturas.length; i++) {
            copia[i] = lecturas[i] * factor;
        }
        return copia;
    }

    public static int contarSobreUmbral(double[] lecturas, double umbral) {
        int contador = 0;
        for (double l : lecturas) {
            if (l > umbral) {
                contador++;
            }
        }
        return contador;
    }

   
    public static double calcularCosto(double kwh) {
        return kwh * TARIFA_BASE;
    }

    public static double calcularCosto(double kwh, double tarifa) {
        return kwh * tarifa;
    }

    public static double calcularCosto(int dias, double kwhPorDia, double tarifa) {
        return dias * kwhPorDia * tarifa;
    }

    public static double resistenciaSerie(double... resistencias) {
        double total = 0;
        for (double r : resistencias) {
            total += r;
        }
        return total;
    }

    public static double resistenciaParalelo(double... resistencias) {
        if (resistencias.length == 0) {
            return 0;
        }
        double sumaInversos = 0;
        for (double r : resistencias) {
            sumaInversos += 1.0 / r;
        }
        return 1.0 / sumaInversos;
    }

   
    public static double sumaRecursiva(double[] datos, int n) {
        if (n <= 0) {
            return 0; 
        }
        return datos[n - 1] + sumaRecursiva(datos, n - 1);
    }
}
