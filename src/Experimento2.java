import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;

public class Experimento2 {
    public static void main(String[] args) {
        long semilla = 42L;
        double probFallo = 0.1;

        System.out.println("Experimento 2: Cola");
        System.out.println("n\tTiempo ColaEnlazada (ns)\tTiempo Queue (ns)");

        for (int n = 10; n <= 100; n += 10) {

            ColaEnlazada<Alerta> cola = new ColaEnlazada<>();
            long start1 = System.nanoTime();
            for (int i = 0; i < n; i++) {
                cola.add(new Alerta("A" + i, probFallo, new java.util.Random(semilla)));
            }
            for (int i = 0; i < n / 2; i++) {
                cola.poll();
            }
            long end1 = System.nanoTime();


            Queue<Alerta> queue = new LinkedList<>();
            long start2 = System.nanoTime();
            for (int i = 0; i < n; i++) {
                queue.add(new Alerta("A" + i, probFallo, new java.util.Random(semilla)));
            }
            for (int i = 0; i < n / 2; i++) {
                queue.poll();
            }
            long end2 = System.nanoTime();

            System.out.println(n + "\t" + (end1 - start1) + "\t" + (end2 - start2));
        }
    }
}