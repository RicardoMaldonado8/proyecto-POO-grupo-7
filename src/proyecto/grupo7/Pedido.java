package proyecto.grupo7;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Pedido {
    /* Atributos */
    private ArrayList<Producto> pedidos;
    private LocalDate fecha;
    
    /* Atributos conectados */
    private Cliente cliente;
    private Empleado empleado;
    
    
    
    /* Constructor */
    public Pedido (Cliente cliente, Empleado empleado){
        this.cliente = cliente;
        this.empleado = empleado;
        this.pedidos = new ArrayList<>();
        this.fecha = LocalDate.now();
    }
    
    /* Getter y Setter */
    public ArrayList<Producto> getPedidos() {
        return pedidos;
    }

    public void setPedidos(ArrayList<Producto> pedidos) {
        this.pedidos = pedidos;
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

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
    
    
    /* Métodos */
    public void agregarPedido(Producto producto){
        this.pedidos.add(producto);
    }
    
    public double calcularTotal(){
        double total = 0.0;
        for (Producto producto : pedidos){
            total += producto.getPrecio();
        }
        return total;
    }

    
    /* toString */
    @Override
    public String toString() {
        return "Cliente: " + cliente.getNombreCliente() + "Fecha: " + fecha;
    }
}
