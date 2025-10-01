class PilaEnlazada<T> {
    private Nodo<T> tope;

    public PilaEnlazada() {
        this.tope = null;
    }

    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setSiguiente(tope);
        tope = nuevo;
    }

    public T pop() {
        if (isEmpty()) throw new RuntimeException("La pila está vacía");
        T valor = tope.getValor();
        tope = tope.getSiguiente();
        return valor;
    }

    public T peek() {
        if (isEmpty()) throw new RuntimeException("La pila está vacía");
        return tope.getValor();
    }

    public boolean isEmpty() {
        return tope == null;
    }

    public int size() {
        int count = 0;
        Nodo<T> actual = tope;
        while (actual != null) {
            count++;
            actual = actual.getSiguiente();
        }
        return count;
    }

    public void vaciar() {
        tope = null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Nodo<T> actual = tope;
        while (actual != null) {
            sb.append(actual.getValor()).append(" -> ");
            actual = actual.getSiguiente();
        }
        return sb.toString();
    }
}