package Actividad1;

import java.util.Scanner;

public class MetodoGenerico {

    public static <E> void imprimirArreglo(E[] arreglo) {
        for (E e : arreglo) {
            System.out.print(e + " ");
        }
        System.out.println();
    }

    public static <E> int imprimirArreglo(E[] arreglo, int subindiceInferior, int subindiceSuperior) throws InvalidSubscriptException {
        if (subindiceInferior < 0 || subindiceSuperior >= arreglo.length || subindiceSuperior < subindiceInferior) {
            throw new InvalidSubscriptException("indices incorrectos");
        }
        int contador = 0;
        for (int i = subindiceInferior; i <= subindiceSuperior; i++) {
            System.out.print(arreglo[i] + " ");
            contador++;
        }
        System.out.println();
        return contador;
    }

    public static class InvalidSubscriptException extends Exception {
        public InvalidSubscriptException(String mensaje) {
            super(mensaje);
        }
    }

    public static void main(String[] args) {
        Integer[] numeros = {1, 2, 3, 4, 5, 6};
        Double[] decimales = {1.1, 2.2, 3.3, 4.4, 5.5, 6.6, 7.7};
        Character[] letras = {'h', 'o', 'l', 'a'};

        Scanner sc = new Scanner(System.in);

        System.out.println("seleccione un arreglo:");
        System.out.println("1 numeros");
        System.out.println("2 decimales");
        System.out.println("3 letras");
        int opcion = sc.nextInt();

        Object[] arreglo = null;
        if (opcion == 1) {
            arreglo = numeros;
        } else if (opcion == 2) {
            arreglo = decimales;
        } else if (opcion == 3) {
            arreglo = letras;
        } else {
            System.out.println("opcion invalida");
            sc.close();
            return;
        }

        System.out.println("seleccione una opcion:");
        System.out.println("1 imprimir todo");
        System.out.println("2 imprimir un rango");
        int opcion2 = sc.nextInt();

        if (opcion2 == 1) {
            imprimirArreglo(arreglo);
        } else if (opcion2 == 2) {
            System.out.print("indice inicial: ");
            int inicio = sc.nextInt();
            System.out.print("indice final: ");
            int fin = sc.nextInt();
            try {
                int cant = imprimirArreglo(arreglo, inicio, fin);
                System.out.println("se imprimieron " + cant + " elementos");
            } catch (InvalidSubscriptException e) {
                System.out.println("error: " + e.getMessage());
            }
        } else {
            System.out.println("opcion invalida");
        }

        sc.close();
    }
}
