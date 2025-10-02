package Actividad4;

public class Main {
    public static void main(String[] args) {
        Pila<Integer> pila1 = new Pila<>(6);
        pila1.push(1);
        pila1.push(2);
        pila1.push(3);
        pila1.push(4);
        pila1.push(5);
        pila1.push(6);

        Pila<Integer> pila2 = new Pila<>(6);
        pila2.push(1);
        pila2.push(2);
        pila2.push(3);
        pila2.push(4);
        pila2.push(5);
        pila2.push(6);
        
        Pila<Integer> pila3 = new Pila<>(6);
        pila3.push(6);
        pila3.push(5);
        pila3.push(4);
        pila3.push(3);
        pila3.push(2);
        pila3.push(1);
        
        System.out.println("comparando pila1 con pila2: " + pila1.esIgual(pila2)); 
        System.out.println("comparando pila1 con pila3: " + pila1.esIgual(pila3));
    }
}
