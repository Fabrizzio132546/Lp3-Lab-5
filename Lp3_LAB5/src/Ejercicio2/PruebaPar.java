package Ejercicio2;

public class PruebaPar {
    public static void main(String[] args) {
        Par<String, Integer> p1 = new Par<>("xd", 36);
        Par<String, Integer> p2 = new Par<>("xd", 36);
        Par<String, Integer> p3 = new Par<>("dia", 3);
        Par<String, Integer> p4 = new Par<>(null, null);
        Par<String, Integer> p5 = new Par<>(null, null);

        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);
        System.out.println("p1 y p2 son iguales? " + p1.esIgual(p2));

        System.out.println("\np3: " + p3);
        System.out.println("p1 y p3 son iguales? " + p1.esIgual(p3));

        System.out.println("\np4: " + p4);
        System.out.println("p5: " + p5);
        System.out.println("p4 y p5 son iguales? " + p4.esIgual(p5));
    }
}
