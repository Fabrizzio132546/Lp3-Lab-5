package Actividad4;

public class Pila<E> {

    private final int tamanio; 
    private int superior; 
    private E[] elementos; 

    public Pila() {
        this(10); 
    }

    public Pila(int s) {
        tamanio = s; 
        superior = -1; 
        elementos = (E[]) new Object[tamanio]; 
    }

    public void push(E valor) {
        if (superior == tamanio - 1) {
            throw new ExcepcionPilaLlena("la pila esta llena, no se puede insertar " + valor);
        }
        elementos[++superior] = valor; 
    }

    public E pop() {
        if (superior == -1) {
            throw new ExcepcionPilaVacia("pila vacia, no se puede sacar");
        }
        return elementos[superior--]; 
    }

    public boolean contains(E elemento) {
        for (int i = superior; i >= 0; i--) {
            if (elementos[i].equals(elemento)) {
                return true;
            }
        }
        return false;
    }

    public boolean esIgual(Pila<E> otra) {

        if (this.superior != otra.superior) {
            return false;
        }
        for (int i = 0; i <= superior; i++) {
            E elem1 = this.elementos[i];
            E elem2 = otra.elementos[i];
            if (elem1 == null) {
                if (elem2 != null) return false;
            } else if (!elem1.equals(elem2)) {
                return false;
            }
        }
        return true;
    }

    public static class ExcepcionPilaLlena extends RuntimeException {
        public ExcepcionPilaLlena(String mensaje) {
            super(mensaje);
        }
    }

    public static class ExcepcionPilaVacia extends RuntimeException {
        public ExcepcionPilaVacia(String mensaje) {
            super(mensaje);
        }
    }
}

