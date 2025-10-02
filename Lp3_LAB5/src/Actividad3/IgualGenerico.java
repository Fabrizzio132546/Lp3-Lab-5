package Actividad3;

public class IgualGenerico {

    public static <T> boolean esiguala(T a, T b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }

    public static void main(String[] args) {

        System.out.println("comparando 5 con 5: " + esiguala(5, 5));
        System.out.println("comparando 5 con 6: " + esiguala(5, 6));

        System.out.println("comparando null con null: " + esiguala((Object) null, (Object) null));
        System.out.println("comparando null con hola: " + esiguala(null, "hola"));

        System.out.println("comparando hola con hola: " + esiguala("hola", "hola"));
        System.out.println("comparando hola con adios: " + esiguala("hola", "adios"));

        System.out.println("comparando hola como objeto con hola como objeto: " 
            + esiguala((Object) "hola", (Object) "hola"));
        System.out.println("comparando 1 con 1 como texto: " + esiguala(1, "1"));

        Integer i1 = Integer.valueOf(128);
        Integer i2 = Integer.valueOf(128);
        System.out.println("comparando entero i1 con entero i2: " + esiguala(i1, i2));
    }
}

