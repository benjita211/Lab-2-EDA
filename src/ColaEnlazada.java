class ColaEnlazada<T> {
    private Nodo<T> inicio;
    private Nodo<T> fin;

    public ColaEnlazada() {
        this.inicio = null;
        this.fin = null;
    }

    public boolean add(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (isEmpty()) {
            inicio = fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
        return true;
    }

    public T poll() {
        if (isEmpty()) throw new RuntimeException("La cola está vacía");
        T valor = inicio.getValor();
        inicio = inicio.getSiguiente();
        if (inicio == null) fin = null;
        return valor;
    }

    public T peek() {
        if (isEmpty()) throw new RuntimeException("La cola está vacía");
        return inicio.getValor();
    }

    public boolean isEmpty() {
        return inicio == null;
    }
}