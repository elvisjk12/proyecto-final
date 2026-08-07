/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package producto;

/**
 *
 * @author elvis
 */
import java.util.List;

// Modelo de cada renglón agregado al carrito
class DetalleVenta {

    private int idSoftware;
    private int cantidadLicencias;
    private double precioUnitario;
    private double subtotal;

    public DetalleVenta(int idSoftware, int cantidadLicencias, double precioUnitario, double subtotal) {
        this.idSoftware = idSoftware;
        this.cantidadLicencias = cantidadLicencias;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }

    public int getIdSoftware() {
        return idSoftware;
    }

    public int getCantidadLicencias() {
        return cantidadLicencias;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double getSubtotal() {
        return subtotal;
    }
}

// Clase principal que coincide con el nombre de tu archivo "Producto.java"
public class Producto {

    private String rncCliente;
    private String nombreCliente;
    private double total;
    private List<DetalleVenta> detalles;

    public Producto(String rncCliente, String nombreCliente, double total, List<DetalleVenta> detalles) {
        this.rncCliente = rncCliente;
        this.nombreCliente = nombreCliente;
        this.total = total;
        this.detalles = detalles;
    }

    public String getRncCliente() {
        return rncCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public double getTotal() {
        return total;
    }

    public List<DetalleVenta> getDetalles() {
        return detalles;
    }
}
