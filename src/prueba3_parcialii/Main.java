/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba3_parcialii;

import java.util.Scanner;
/**
 *
 * @author najma
 */
public class Main {
    
    static Scanner lea = new Scanner(System.in).useDelimiter("\n");
    static Lista lista = new Lista();
    
    public static void main(String[] args) {
        
        int opcion;
        
        do {
            System.out.println("\n=== Menu Principal ===");
            System.out.println("1. Agregar nodo al final"); // add(Nodo obj)
            System.out.println("2. Agregar nodo en posicion especifica"); // add(int index, Nodo obj)
            System.out.println("3. Eliminar nodo por codigo"); // remove(int code)
            System.out.println("4. Buscar nodo por codigo"); // get(int code)
            System.out.println("5. Imprimir lista"); // print()
            System.out.println("6. Obtener tamanio de la lista"); // size()
            System.out.println("7. Salir");
            System.out.print("Por favor, seleccione una opcion: ");
            opcion = lea.nextInt();
            
            switch(opcion) {
                case 1:
                    System.out.print("Ingrese el codigo: ");
                    int codigo = lea.nextInt();
                    lea.nextLine();
                    System.out.print("Ingrese el nombre: ");
                    String nombre = lea.next();
                    lista.add(new Nodo(codigo, nombre));
                    System.out.println("Nodo agregado exitosamente!");
                    break;
                    
                case 2:
                    System.out.print("Ingrese el indice: ");
                    int index = lea.nextInt();
                    System.out.print("Ingrese el codigo: ");
                    int cod = lea.nextInt();
                    lea.nextLine();
                    System.out.print("Ingrese el nombre: ");
                    String nom = lea.next();
                    try {
                        lista.add(index, new Nodo(cod, nom));
                        System.out.println("Nodo insertado exitosamente!");
                    } catch(IndexOutOfBoundsException e) {
                        System.out.println("Error: " +e.getMessage());
                    }
                    break;
                    
                case 3:
                    System.out.print("Ingrese el codigo a eliminar: ");
                    int codigoEliminar = lea.nextInt();
                    if(lista.remove(codigoEliminar)) {
                        System.out.println("Nodo eliminado exitosamente!");
                    } else {
                        System.out.println("No se ha encontrado el nodo con ese codigo");
                    }
                    break;
                    
                case 4:
                    System.out.print("Ingrese el codigo a buscar: ");
                    int codigoBuscar = lea.nextInt();
                    Nodo encontrado = lista.get(codigoBuscar);
                    if(encontrado != null) {
                        System.out.println("Nodo encontrado: " +encontrado);
                    } else {
                        System.out.println("No se ha encontrado el nodo");
                    }
                    break;
                    
                case 5:
                    System.out.println("\n=== Lista de Nodos ===");
                    if(lista.isEmpty()) {
                        System.out.println("La lista se encunetra vacia");
                    } else {
                        lista.print();
                    }
                    break;
                    
                case 6:
                    System.out.println("Tamanio de la lista: " +lista.size());
                    break;
                    
                case 7:
                    System.out.println("Espere... Saliendo del programa...");
                    break;
                    
                default:
                    System.out.println("Opcion invalida! Por favor, intente de nuevo");
            }
        } while(opcion != 7);
        
        lea.close();
    }
}