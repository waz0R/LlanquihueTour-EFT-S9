package cl.llanquihuetour.model;

import java.util.ArrayList;
import java.util.List;

public class OrdenDeCompra {
    private final Cliente cliente;
    private final List<Producto> productos = new ArrayList<>();

    public OrdenDeCompra(Cliente cliente) {
        if (cliente == null) throw new IllegalArgumentException("Cliente obligatorio.");
        this.cliente = cliente;
    }

    public Cliente getCliente() { return cliente; }

    public void agregarProducto(Producto producto) {
        if (producto == null) throw new IllegalArgumentException("Producto obligatorio.");
        productos.add(producto);
    }

    public List<Producto> getProductos() { return List.copyOf(productos); }

    public double calcularTotal() {
        double total = 0;
        for (Producto producto : productos) {
            total += producto.getPrecio();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Orden de compra | Cliente " + cliente.getNombre()
                + " | Productos " + productos.size() + " | Total $" + calcularTotal();
    }
}
