public class Experimento3 {
    static long semilla = 42L;
    static int numAlertas = 50;

    public static void main(String[] args) {
        System.out.println("Experimento 3 - Parte 1: Impacto de limiteRecursion");
        for (int limite : new int[]{5, 10, 15, 50}) {
            correrSimulacion(0.1, limite);
        }

        System.out.println("\nExperimento 3 - Parte 2: Impacto de probFallo");
        for (double prob : new double[]{0.01, 0.05, 0.1, 0.3}) {
            correrSimulacion(prob, 20);
        }
    }

    public static void correrSimulacion(double probFallo, int limiteRecursion) {
        ColaEnlazada<Alerta> cola = new ColaEnlazada<>();
        PilaEnlazada<Alerta> pila = new PilaEnlazada<>();
        java.util.Random rnd = new java.util.Random(semilla);

        for (int i = 0; i < numAlertas; i++) {
            cola.add(new Alerta("Alerta-Inicial-" + i, probFallo, rnd));
        }

        int exitos = 0, fallos = 0, profundidadFallos = 0;
        long start = System.nanoTime();

        while (!cola.isEmpty()) {
            Alerta actual = cola.poll();
            pila.push(actual);
            boolean exito = actual.procesarLlamada(pila, limiteRecursion);
            if (exito) {
                exitos++;
            } else {
                fallos++;
                profundidadFallos += pila.size();
            }
            pila.vaciar();
        }

        long end = System.nanoTime();
        double tasaExito = (double) exitos / numAlertas * 100;
        double profundidadPromedio = fallos > 0 ? (double) profundidadFallos / fallos : 0;

        System.out.printf("ProbFallo=%.2f Limite=%d -> TasaExito=%.2f%%, Fallos=%d, ProfundidadProm=%.2f, Tiempo=%d ns%n",
                probFallo, limiteRecursion, tasaExito, fallos, profundidadPromedio, (end - start));
    }
}