import java.util.Random;

class Alerta {
    private String nombre;
    private double probFallo;
    private static Random random;

    public Alerta(String nombre, double probFallo, Random rnd) {
        this.nombre = nombre;
        this.probFallo = probFallo;
        random = rnd;
    }

    public boolean procesarLlamada(PilaEnlazada<Alerta> pila, int limite) {
        if (pila.size() >= limite) {
            return true;
        }

        double num = random.nextDouble();
        if (num < probFallo) {
            return false;
        }


        String nuevoNombre = "Alerta-Secundaria-Nivel-" + pila.size();
        Alerta nueva = new Alerta(nuevoNombre, probFallo, random);
        pila.push(nueva);

        return nueva.procesarLlamada(pila, limite);
    }


    public String toString() {
        return nombre;
    }
}
