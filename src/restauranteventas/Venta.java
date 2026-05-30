package restauranteventas;

public class Venta {
    int id;
    String cliente;
    String producto;
    double total;

    public Venta(int id, String cliente, String producto, double total) {
        this.id = id;
        this.cliente = cliente;
        this.producto = producto;
        this.total = total;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Cliente: " + cliente +
               " | Producto: " + producto +
               " | Total: S/ " + total;
    }
}