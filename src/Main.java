import java.util.Random;

public class Main {
    static long semilla = 42L;
    static double probFallo = 0.1;
    static int numAlertas = 10;
    static int limiteRecursion = 15;

    static ColaEnlazada<Alerta> colaAlertas = new ColaEnlazada<>();
    static PilaEnlazada<Alerta> pilaDeLlamadas = new PilaEnlazada<>();
    static Random random = new Random(semilla);

    public static void generarAlertas(int n) {
        for (int i = 0; i < n; i++) {
            Alerta alerta = new Alerta("Alerta-Inicial-" + i, probFallo, random);
            colaAlertas.add(alerta);
        }
    }

    public static void iniciarSimulacion() {
        while (!colaAlertas.isEmpty()) {
            Alerta actual = colaAlertas.poll();
            System.out.println("--- Iniciando cascada para " + actual + " ---");

            pilaDeLlamadas.push(actual);

            boolean exito = actual.procesarLlamada(pilaDeLlamadas, limiteRecursion);

            if (exito) {
                System.out.println("ÉXITO: La cascada de análisis se completó.");
            } else {
                System.out.println("FALLO: La cascada se interrumpió.");
                System.out.println("Stack Trace:");
                System.out.println(pilaDeLlamadas.toString());
            }

            pilaDeLlamadas.vaciar();
            System.out.println("-----------------------------\n");
        }
    }
    public static void main(String[] args) {
        generarAlertas(numAlertas);
        iniciarSimulacion();
    }
}









