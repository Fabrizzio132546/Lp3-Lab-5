package Ejercicio3;

public class Main {
    public static <F, S> void imprimirPar(Par<F, S> par) {
        System.out.println(par);
    }
    public static void main(String[] args) {
        Par<String, Integer> par1 = new Par<>("Hola", 123);
        imprimirPar(par1);

        Par<Double, Boolean> par2 = new Par<>(3.14, true);
        imprimirPar(par2);

        Persona persona = new Persona("Fabrizzio");
        Par<Persona, Integer> par3 = new Par<>(persona, 19);
        imprimirPar(par3);
    }
}
class Persona {
    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
