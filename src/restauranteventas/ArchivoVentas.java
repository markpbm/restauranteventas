package restauranteventas;

import java.io.*;
import java.util.*;

public class ArchivoVentas {

    public static ArrayList<Venta> cargarVentas(String nombreArchivo) {
        ArrayList<Venta> listaVentas = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");

                int id = Integer.parseInt(datos[0]);                String cliente = datos[1];
                String producto = datos[2];
                double total = Double.parseDouble(datos[3]);

                Venta venta = new Venta(id, cliente, producto, total);
                listaVentas.add(venta);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error al leer ventas.txt: " + e.getMessage());
        }

        return listaVentas;
    }

    public static HashSet<String> cargarClientes(String nombreArchivo) {
        HashSet<String> clientes = new HashSet<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
            String linea;

            while ((linea = br.readLine()) != null) {
                clientes.add(linea);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error al leer clientes.txt: " + e.getMessage());
        }

        return clientes;
    }

    public static HashMap<String, ArrayList<Integer>> cargarIndiceClientes(String nombreArchivo) {
        HashMap<String, ArrayList<Integer>> indiceClientes = new HashMap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");

                String cliente = partes[0];
                String[] posicionesTexto = partes[1].split(",");

                ArrayList<Integer> posiciones = new ArrayList<>();

                for (String pos : posicionesTexto) {
                    posiciones.add(Integer.parseInt(pos));
                }

                indiceClientes.put(cliente, posiciones);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error al leer indice_clientes.txt: " + e.getMessage());
        }

        return indiceClientes;
    }
}