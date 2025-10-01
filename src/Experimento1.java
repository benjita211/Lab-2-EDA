import java.util.Stack;

public class Experimento1 {
    public static void main(String[] args) {
        long semilla = 42L;
        double probFallo = 0.1;

        System.out.println("Experimento 1: Pila");
        System.out.println("n\tTiempo PilaEnlazada (ns)\tTiempo Stack (ns)");

        for (int n = 10; n <= 100; n += 10) {

            PilaEnlazada<Alerta> pila = new PilaEnlazada<>();
            long start1 = System.nanoTime();
            for (int i = 0; i < n; i++) {
                pila.push(new Alerta("A" + i, probFallo, new java.util.Random(semilla)));
            }
            for (int i = 0; i < n / 2; i++) {
                pila.pop();
            }
            long end1 = System.nanoTime();


            Stack<Alerta> stack = new Stack<>();
            long start2 = System.nanoTime();
            for (int i = 0; i < n; i++) {
                stack.push(new Alerta("A" + i, probFallo, new java.util.Random(semilla)));
            }
            for (int i = 0; i < n / 2; i++) {
                stack.pop();
            }
            long end2 = System.nanoTime();

            System.out.println(n + "\t" + (end1 - start1) + "\t" + (end2 - start2));
        }
    }
}