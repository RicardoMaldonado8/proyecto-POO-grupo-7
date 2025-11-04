package proyecto.grupo7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry; 
import java.util.List; 
import java.util.Collections; 
import java.util.Comparator; 
import java.util.LinkedHashMap; 

public class Tienda implements Vendible{
    /* Atributos */
    private ArrayList<Producto> catalogo;
    private ArrayList<Cliente> clientes;
    private ArrayList<Empleado> empleados;
    private ArrayList<Pedido> pedidos;
    private HashMap<Integer, Factura> facturas;
    
    /* Constructor */
    public Tienda(){
        this.catalogo = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.empleados = new ArrayList<>();
        this.facturas = new HashMap<>();
        this.pedidos = new ArrayList<>();
    }

        /* Getter y Setters */
    public ArrayList<Producto> getCatalogo(){
        return catalogo;
    }

    public void setCatalogo(ArrayList<Producto> catalogo) {
        this.catalogo = catalogo;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(ArrayList<Empleado> empleados) {
        this.empleados = empleados;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(ArrayList<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public HashMap<Integer, Factura> getFacturas() {
        return facturas;
    }

    public void setFacturas(HashMap<Integer, Factura> facturas) {    
        this.facturas = facturas;
    }

    /* Métodos */
    /* Agregamos todos los productos con sus características */
    public void registrarProdcuto(Producto producto) {
        this.catalogo.add(producto);
    }
    
    /* Agregamos todos los clientes con sus características */
    public void registrarCliente(Cliente cliente) {
        this.clientes.add(cliente);
    }
    
    /* Agregamos todos los empleados con sus características */
    public void registrarEmpleado(Empleado empleado) {
        this.empleados.add(empleado);
    }    
    
    public Producto buscarProducto(String nombre) {
        for (Producto p : catalogo) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public void modificarProducto(String nombreActual, Producto productoNuevo) {
        Producto p = buscarProducto(nombreActual);
        if (p != null) {
            this.catalogo.remove(p);
            this.catalogo.add(productoNuevo);
        }
    }
    
    public Pedido crearPedido(Cliente cliente, Empleado empleado) {
        Pedido nuevoPedido = new Pedido(cliente, empleado);
        this.pedidos.add(nuevoPedido);
        return nuevoPedido;
    }
    
    public void anularPedido(Pedido pedido) {
        this.pedidos.remove(pedido);
    }
    
    @Override
    public void registrarVenta(Pedido pedido) {
        double subtotal = pedido.calcularTotal();
        double descuentoTotal = 0.0;
    
    /* 1. ITERAR: Reducir stock y calcular el descuento total */
        for (Producto productoVendido : pedido.getPedidos()) {
        /* Ejecuta el método específico de cada subclase (Consola, Videojuego, Accesorio) */
            descuentoTotal += productoVendido.aplicarDescuento();
        
        /* se reduce el stock del producto */
            int stockActual = productoVendido.getStock();
            productoVendido.setStock(stockActual - 1); 
        }
    
    /* 2. Calcular el total final */
        double totalConDescuento = subtotal - descuentoTotal;
    
    /* 3. Crear y registrar la Factura */
        int numFactura = this.facturas.size() + 1;
        Factura factura = new Factura(numFactura, pedido, subtotal, totalConDescuento);
    
        this.facturas.put(numFactura, factura);
        pedido.getCliente().agregarHistorial(factura);
    
    /* 4. Remover el pedido de la lista de pedidos pendientes */
        this.pedidos.remove(pedido); 
    }
    

        public void registrarVenta(Pedido pedido, Factura factura) {
            this.pedidos.remove(pedido);
            this.facturas.put(factura.getNumero(), factura);
            pedido.getCliente().agregarHistorial(factura);
        }
    
    
    
    @Override
    public String toString() {
        return "Tienda de Videojuegos con " + catalogo.size() + " productos, " + clientes.size() + 
               " clientes, y " + facturas.size() + " facturas registradas.";
    }


    public Map<Producto, Integer> generarReporteProductosMasVendidos() {
        
        Map<Producto, Integer> contadorVentas = new HashMap<>();

        /* 1. Recorrer todas las facturas */
        for (Factura factura : this.facturas.values()) {
        /* 2. Recorrer la lista de productos dentro de cada factura */
            for (Producto producto : factura.getPedidos()) {
            contadorVentas.put(producto, contadorVentas.getOrDefault(producto, 0) + 1);
            }
        }
        
        List<Entry<Producto, Integer>> listaProductos = new ArrayList<>(contadorVentas.entrySet());

        /* 3. Usar Comparator para ordenar la lista por el valor (ventas) */
        Collections.sort(listaProductos, new Comparator<Entry<Producto, Integer>>() {
            @Override
            public int compare(Entry<Producto, Integer> o1, Entry<Producto, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });

        /* 4. Crear un LinkedHashMap para mantener el orden */
        Map<Producto, Integer> productosOrdenados = new LinkedHashMap<>();
        for (Entry<Producto, Integer> entry : listaProductos) {
            productosOrdenados.put(entry.getKey(), entry.getValue());
        }

        return productosOrdenados;
    }
    
    /*Genera el reporte de los clientes más frecuentes (con más compras).
      Retorna una lista de clientes ordenada por el número de facturas en su historial. */
    public List<Cliente> generarReporteClientesMasFrecuentes() {
        /* 1. Crear una copia de la lista de clientes para poder ordenarla */
        List<Cliente> clientesOrdenados = new ArrayList<>(this.clientes);

        /* 2. Usar Collections.sort con un Comparator para ordenar por el tamaño del historial */
        Collections.sort(clientesOrdenados, new Comparator<Cliente>() {
            @Override
            public int compare(Cliente c1, Cliente c2) {
                return c2.getHistorial().size() - c1.getHistorial().size();
            }
        });

        return clientesOrdenados;
    }
    
}
    
   