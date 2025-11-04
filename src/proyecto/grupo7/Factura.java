package proyecto.grupo7;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Factura {
    /* Atributos */
    private int numero;
    private double subtotal;
    private double total;
    private LocalDate fecha;
    
    /* Atributos conectados */
    private Cliente cliente;
    private List<Producto> pedidos;
    private Empleado empleado;
    
    
    /* Constructor */
    public Factura (int numero, Pedido pedido, double subtotal, double total){
        this.numero = numero;
        this.cliente = pedido.getCliente();
        this.empleado = pedido.getEmpleado();
        this.pedidos = pedido.getPedidos();
        this.subtotal = subtotal;
        this.total = total;
        this.fecha = LocalDate.now();
    }
    
    /* Encapsulamiento / GETTER - SETTER */
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Producto> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Producto> pedidos) {
        this.pedidos = pedidos;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    /* Métodos */
    @Override
    public String toString() {
        double descuento = this.subtotal - this.total;
        return "#" + numero + " | Total: " + total + " | Cliente: " + cliente.getNombreCliente()+ " | Vendedor: " + empleado.getNombreEmpleado() + "\n" +
               "--------------------------------------\n" +
               "Detalle de Compra:\n" +
               "Subtotal: $" + String.format("%.2f", subtotal) + "\n" +
               "Descuento: $" + String.format("%.2f", descuento) + "\n" + 
               "Total a Pagar: $" + String.format("%.2f", total) + "\n" +
               "--------------------------------------";
       
    }
}
