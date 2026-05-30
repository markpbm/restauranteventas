package restauranteventas;

import java.util.*;

public class RestauranteVentas {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Venta> ventas = ArchivoVentas.cargarVentas("ventas.txt");
        HashSet<String> clientes = ArchivoVentas.cargarClientes("clientes.txt");
        HashMap<String, ArrayList<Integer>> indiceClientes =
                ArchivoVentas.cargarIndiceClientes("indice_clientes.txt");

        if (ventas.isEmpty()) {
            System.out.println("No se cargaron ventas. Revisa ventas.txt");
            return;
        }

        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE VENTAS RESTAURANTE ===");
            System.out.println("1. Mostrar ventas del archivo ventas.txt");
            System.out.println("2. Busqueda secuencial con indice");
            System.out.println("3. Busqueda por bloques");
            System.out.println("4. Busqueda por transformacion de clave");
            System.out.println("5. Buscar venta con HashMap");
            System.out.println("6. Buscar cliente con HashSet desde clientes.txt");
            System.out.println("7. Lista invertida por cliente desde indice_clientes.txt");
            System.out.println("8. Mostrar clientes del archivo clientes.txt");
            System.out.println("9. Salir");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    for (Venta v : ventas) {
                        System.out.println(v);
                    }
                }

                case 2 -> {
                    System.out.print("Ingrese ID a buscar: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Busquedas.busquedaSecuencial(ventas, id);
                }

                case 3 -> {
                    System.out.print("Ingrese ID a buscar: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Busquedas.busquedaPorBloques(ventas, id);
                }

                case 4 -> {
                    System.out.print("Ingrese ID a buscar: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Busquedas.busquedaTransformacionClave(ventas, id);
                }

                case 5 -> {
                    System.out.print("Ingrese ID a buscar: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Busquedas.buscarConHashMap(ventas, id);
                }

                case 6 -> {
                    System.out.print("Ingrese cliente a buscar: ");
                    String cliente = sc.nextLine();
                    Busquedas.buscarConHashSetClientes(clientes, cliente);
                }

                case 7 -> {
                    System.out.print("Ingrese cliente: ");
                    String cliente = sc.nextLine();
                    Busquedas.listaInvertidaPorCliente(ventas, indiceClientes, cliente);
                }

                case 8 -> {
                    System.out.println("Clientes cargados desde clientes.txt:");
                    for (String cliente : clientes) {
                        System.out.println(cliente);
                    }
                }

                case 9 -> System.out.println("Saliendo...");

                default -> System.out.println("Opcion invalida.");
            }

        } while (opcion != 9);
    }
}