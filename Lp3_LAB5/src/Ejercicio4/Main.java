package Ejercicio4;

import java.util.Scanner;

public class Main {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     Contenedor<String, Integer> contStrInt = new Contenedor<>();
     Contenedor<Double, Boolean> contDblBool = new Contenedor<>();

     boolean salir = false;
     while (!salir) {
         System.out.println("\nmenu: elige una opcion");
         System.out.println("1 agregar par a contenedor string,int");
         System.out.println("2 agregar par a contenedor double,boolean");
         System.out.println("3 mostrar pares de un contenedor");
         System.out.println("4 obtener par por indice");
         System.out.println("5 listar todos los pares de los dos contenedores");
         System.out.println("6 salir");
         System.out.print("seleccione: ");
         String opcion = sc.nextLine().trim();

         try {
             switch (opcion) {
                 case "1":
                     System.out.print("introduce texto (primero): ");
                     String t1 = sc.nextLine();
                     System.out.print("introduce entero (segundo): ");
                     String s1 = sc.nextLine();
                     try {
                         Integer n1 = Integer.parseInt(s1.trim());
                         contStrInt.agregarPar(t1, n1);
                         System.out.println("par agregado a contenedor string,int");
                     } catch (NumberFormatException e) {
                         System.out.println("valor entero no valido");
                     }
                     break;

                 case "2":
                     System.out.print("introduce numero double (primero): ");
                     String dStr = sc.nextLine();
                     System.out.print("introduce boolean (true/false) (segundo): ");
                     String bStr = sc.nextLine();
                     try {
                         Double d = Double.parseDouble(dStr.trim());
                         Boolean b = Boolean.parseBoolean(bStr.trim());
                         contDblBool.agregarPar(d, b);
                         System.out.println("par agregado a contenedor double,boolean");
                     } catch (NumberFormatException e) {
                         System.out.println("numero double no valido");
                     }
                     break;

                 case "3":
                     System.out.println("elige contenedor para mostrar (1 string,int | 2 double,boolean)");
                     System.out.print("> ");
                     String which = sc.nextLine().trim();
                     if ("1".equals(which)) {
                         contStrInt.mostrarPares();
                     } else if ("2".equals(which)) {
                         contDblBool.mostrarPares();
                     } else {
                         System.out.println("opcion no valida");
                     }
                     break;

                 case "4":
                     System.out.println("elige contenedor (1 string,int | 2 double,boolean)");
                     System.out.print("> ");
                     String w2 = sc.nextLine().trim();
                     System.out.print("introduce indice (0-based): ");
                     String idxStr = sc.nextLine();
                     try {
                         int idx = Integer.parseInt(idxStr.trim());
                         switch (w2) {
                             case "1":
                                 System.out.println("par en indice " + idx + ": " + contStrInt.obtenerPar(idx));
                                 break;
                             case "2":
                                 System.out.println("par en indice " + idx + ": " + contDblBool.obtenerPar(idx));
                                 break;
                             default:
                                 System.out.println("contenedor no valido");
                         }
                     } catch (NumberFormatException e) {
                         System.out.println("indice no valido");
                     } catch (IndiceFueraDeRangoException | ContenedorVacioException e) {
                         System.out.println(e.getMessage());
                     }
                     break;

                 case "5":
                     System.out.println("contenedor string,int:");
                     contStrInt.mostrarPares();
                     System.out.println("\ncontenedor double,boolean:");
                     contDblBool.mostrarPares();
                     break;

                 case "6":
                     salir = true;
                     System.out.println("programa terminado ");
                     break;

                 default:
                     System.out.println("la opcion no es valida ");
             }
         } catch (InvalidParException | DuplicateParException e) {
             System.out.println(e.getMessage());
         }
     }

     sc.close();
 }
}
