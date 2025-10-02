package Actividad2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Pila<Integer> pilaNumeros = new Pila<>(7);
        pilaNumeros.push(23);
        pilaNumeros.push(5);
        pilaNumeros.push(8);
        pilaNumeros.push(54);
        pilaNumeros.push(4);
        pilaNumeros.push(120);
        pilaNumeros.push(32);

        boolean salir = false;
        while (!salir) {
            System.out.println("\n menu:");
            System.out.println("1 buscar en la pila");
            System.out.println("2 sacar un elemento de la pila");
            System.out.println("3 salir");
            System.out.print("opcion: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("ingrese el valor a buscar: ");
                    int valor = sc.nextInt();
                    if (pilaNumeros.contains(valor)) {
                        System.out.println("el valor " + valor + " esta en la pila");
                    } else {
                        System.out.println("el valor " + valor + " no esta en la pila");
                    }
                    break;

                case 2:
                    try {
                        int sacado = pilaNumeros.pop();
                        System.out.println("se saco: " + sacado);
                    } catch (Pila.ExcepcionPilaVacia e) {
                        System.out.println("error: " + e.getMessage());
                    }
                    break;

                case 3:
                    salir = true;
                    System.out.println("finalizo el programa ");
                    break;

                default:
                    System.out.println("ohubo un error");
            }
        }
        sc.close();
    }
}
