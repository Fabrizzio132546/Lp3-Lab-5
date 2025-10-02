package Ejercicio1;

public class PruebaPar {
 public static void main(String[] args) {

     Par<String, Integer> par1 = new Par<>();
     System.out.println("Par1 creado con constructor vacío:");
     System.out.println("Primera forma : " + par1);

     par1.setPrimero("Hola");
     par1.setSegundo(123);
     System.out.println("Usando setters: " + par1);

     Par<String, Double> par2 = new Par<>("Precio", 19.99);
     System.out.println("Par2 creado con constructor con parametros:");
     System.out.println("Usando toString: " + par2);

     System.out.println("Obteniendo valores de par2 con getters:");
     System.out.println("Primero = " + par2.getPrimero());
     System.out.println("Segundo = " + par2.getSegundo());

     Par<Integer, Boolean> par3 = new Par<>(2025, true);
     System.out.println("Par3 con tipos diferentes (Integer, Boolean):");
     System.out.println(par3);

 }
}
