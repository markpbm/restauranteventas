package restauranteventas;

import java.util.*;

public class Busquedas {

    public static void busquedaSecuencial(ArrayList<Venta> ventas, int id) {
        for (int i = 0; i < ventas.size(); i++) {
            if (ventas.get(i).id == id) {
                System.out.println("Venta encontrada en indice " + i + ":");
                System.out.println(ventas.get(i));
                return;
            }
        }

        System.out.println("Venta no encontrada.");
    }

    public static void busquedaPorBloques(ArrayList<Venta> ventas, int id) {
        int tamañoBloque = 3;
        boolean encontrado = false;

        for (int i = 0; i < ventas.size(); i += tamañoBloque) {
            int fin = Math.min(i + tamañoBloque, ventas.size());

            System.out.println("Buscando en bloque de " + i + " a " + (fin - 1));

            for (int j = i; j < fin; j++) {
                if (ventas.get(j).id == id) {
                    System.out.println("Venta encontrada:");
                    System.out.println(ventas.get(j));
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) break;
        }

        if (!encontrado) {
            System.out.println("Venta no encontrada.");
        }
    }

    public static void busquedaTransformacionClave(ArrayList<Venta> ventas, int id) {
        int claveTransformada = id % 10;

        System.out.println("Clave transformada: " + claveTransformada);

        for (Venta v : ventas) {
            if ((v.id % 10) == claveTransformada && v.id == id) {
                System.out.println("Venta encontrada:");
                System.out.println(v);
                return;
            }
        }

        System.out.println("Venta no encontrada.");
    }

    public static void buscarConHashMap(ArrayList<Venta> ventas, int id) {
        HashMap<Integer, Venta> tablaHash = new HashMap<>();

        for (Venta v : ventas) {
            tablaHash.put(v.id, v);
        }

        Venta encontrada = tablaHash.get(id);

        if (encontrada != null) {
            System.out.println("Venta encontrada usando HashMap:");
            System.out.println(encontrada);
        } else {
            System.out.println("Venta no encontrada.");
        }
    }

    public static void buscarConHashSetClientes(HashSet<String> clientes, String cliente) {
        if (clientes.contains(cliente)) {
            System.out.println("El cliente existe en clientes.txt y fue encontrado usando HashSet.");
        } else {
            System.out.println("El cliente no existe en clientes.txt.");
        }
    }

    public static void listaInvertidaPorCliente(
            ArrayList<Venta> ventas,
            HashMap<String, ArrayList<Integer>> indiceClientes,
            String cliente) {

        ArrayList<Integer> posiciones = indiceClientes.get(cliente);

        if (posiciones == null) {
            System.out.println("No hay ventas para ese cliente en indice_clientes.txt.");
            return;
        }

        System.out.println("Ventas del cliente " + cliente + ":");

        for (int posicion : posiciones) {
            if (posicion >= 0 && posicion < ventas.size()) {
                System.out.println(ventas.get(posicion));
            }
        }
    }
}