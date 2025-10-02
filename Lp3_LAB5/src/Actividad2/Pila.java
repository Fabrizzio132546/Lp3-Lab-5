package Actividad2;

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
