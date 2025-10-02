package Ejercicio4;


import java.util.ArrayList;
import java.util.List;

public class Contenedor<F, S> {
 private final List<Par<F, S>> pares;

 public Contenedor() {
     pares = new ArrayList<>();
 }

 public void agregarPar(F primero, S segundo) throws InvalidParException, DuplicateParException {
     if (primero == null && segundo == null) {
         throw new InvalidParException("par invalido: ambos valores son null");
     }
     if (primero == null) {
         throw new InvalidParException("par invalido: primero es null");
     }
     if (segundo == null) {
         throw new InvalidParException("par invalido: segundo es null");
     }

     Par<F, S> nuevo = new Par<>(primero, segundo);

     for (Par<F, S> p : pares) {
         if (p.esIgual(nuevo)) {
             throw new DuplicateParException("par duplicado");
         }
     }
     pares.add(nuevo);
 }

 public Par<F, S> obtenerPar(int indice) throws IndiceFueraDeRangoException, ContenedorVacioException {
     if (pares.isEmpty()) {
         throw new ContenedorVacioException("contenedor vacio");
     }
     if (indice < 0 || indice >= pares.size()) {
         throw new IndiceFueraDeRangoException("indice fuera de rango");
     }
     return pares.get(indice);
 }

 public List<Par<F, S>> obtenerTodosLosPares() {
     return new ArrayList<>(pares);
 }

 public void mostrarPares() {
     if (pares.isEmpty()) {
         System.out.println("no hay pares en el contenedor");
         return;
     }
     System.out.println("lista de pares:");
     for (int i = 0; i < pares.size(); i++) {
         System.out.println(i + " -> " + pares.get(i));
     }
 }
}
