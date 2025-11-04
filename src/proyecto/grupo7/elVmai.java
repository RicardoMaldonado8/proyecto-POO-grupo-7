package proyecto.grupo7;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.List; 
import java.util.Map; 

public class elVmai {
    // Instancia global de Scanner para toda la aplicación
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Tienda JUEGOSEC = new Tienda();
        
        System.out.println("--- Sistema de Gestión de Tienda de Videojuegos (Grupo 7) ---");
        
        // Inicialización de datos de prueba para tener algo en la tienda
        inicializarDatos(JUEGOSEC);

        int opcion = -1;
        while (opcion != 0) {
            mostrarMenuPrincipal();
            try {
                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();
                sc.nextLine(); 

                switch (opcion) {
                    case 1:
                        menuGestionProductos(JUEGOSEC);
                        break;
                    case 2:
                        registrarClienteOEmpleado(JUEGOSEC, "Cliente");
                        break;
                    case 3:
                        registrarClienteOEmpleado(JUEGOSEC, "Empleado");
                        break;
                    case 4:
                        realizarVenta(JUEGOSEC);
                        break;
                    case 5:
                        consultarHistorialCliente(JUEGOSEC);
                        break;
                    case 6: 
                        menuReportes(JUEGOSEC);
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema. ¡Adiós!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.err.println("Error: Ingrese un número para la opción.");
                sc.nextLine();
                opcion = -1;
            }
        }
    }

    // --- MÉTODOS DE SOPORTE ---

    private static void mostrarMenuPrincipal() {
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        System.out.println("1. Gestión de Productos (Registrar/Listar)");
        System.out.println("2. Registrar Nuevo Cliente");
        System.out.println("3. Registrar Nuevo Empleado");
        System.out.println("4. Realizar Venta (Crear Pedido/Facturar)");
        System.out.println("5. Consultar Historial de Compras de Cliente");
        System.out.println("6. Generar Reportes (Ventas/Clientes)");
        System.out.println("0. Salir");
        System.out.println("==========================");
    }
    
    private static void menuGestionProductos(Tienda tienda) {
        System.out.println("\n--- GESTIÓN DE PRODUCTOS ---");
        System.out.println("1. Registrar nuevo Producto");
        System.out.println("2. Listar todos los Productos");
        System.out.print("Seleccione una opción: ");
        
        try {
            int opcion = sc.nextInt();
            sc.nextLine();
            
            if (opcion == 1) {
                registrarProducto(tienda);
            } else if (opcion == 2) {
                listarProductos(tienda);
            } else {
                System.out.println("Opción no válida.");
            }
        } catch (InputMismatchException e) {
            System.err.println("Error: Ingrese un número.");
            sc.nextLine(); 
        }
    }

    private static void registrarProducto(Tienda tienda) {
        System.out.println("\n--- REGISTRO DE PRODUCTO ---");
        System.out.println("Tipo de Producto:");
        System.out.println("1. Videojuego");
        System.out.println("2. Consola");
        System.out.println("3. Accesorio");
        System.out.print("Seleccione tipo (1/2/3): ");
        
        try {
            int tipo = sc.nextInt();
            sc.nextLine();
            
            System.out.print("Ingrese Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Ingrese Precio: ");
            double precio = sc.nextDouble();
            System.out.print("Ingrese Stock: ");
            int stock = sc.nextInt();
            sc.nextLine(); // Consumir NL
            
            Producto nuevoProducto = null;
            
            switch (tipo) {
                case 1:
                    System.out.print("Ingrese Plataforma: ");
                    String plataforma = sc.nextLine();
                    System.out.print("Ingrese Clasificación: ");
                    String clasificacion = sc.nextLine();
                    nuevoProducto = new Videojuego(nombre, precio, stock, plataforma, clasificacion);
                    break;
                case 2:
                    System.out.print("Ingrese Número de Controles incluidos: ");
                    int numControles = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese Versión (Slim/Pro/etc.): ");
                    String version = sc.nextLine();
                    nuevoProducto = new Consola(nombre, precio, stock, numControles, version);
                    break;
                case 3:
                    System.out.print("Ingrese Tipo de Accesorio (Mando/Audífonos/etc.): ");
                    String tipoAccesorio = sc.nextLine();
                    nuevoProducto = new Accesorio(nombre, precio, stock, tipoAccesorio);
                    break;
                default:
                    System.err.println("Tipo de producto no reconocido.");
                    return;
            }
            
            tienda.registrarProdcuto(nuevoProducto);
            System.out.println(" Producto " + nombre + " registrado con éxito.");
            
        } catch (InputMismatchException e) {
            System.err.println("Error de entrada de datos. Asegúrese de ingresar números para Precio/Stock/Tipo.");
            sc.nextLine(); 
        }
    }
    
    private static void listarProductos(Tienda tienda) {
        System.out.println("\n--- CATÁLOGO DE PRODUCTOS (" + tienda.getCatalogo().size() + ") ---");
        if (tienda.getCatalogo().isEmpty()) {
            System.out.println("El catálogo está vacío.");
            return;
        }
        
        for (Producto p : tienda.getCatalogo()) {
            System.out.println("- " + p.toString());
        }
    }
    
    private static void registrarClienteOEmpleado(Tienda tienda, String tipo) {
        System.out.println("\n--- REGISTRO DE " + tipo.toUpperCase() + " ---");
        System.out.print("Ingrese Nombre: ");
        String nombre = sc.nextLine();

        if (tipo.equals("Cliente")) {
            System.out.print("Ingrese Correo: ");
            String correo = sc.nextLine();
            tienda.registrarCliente(new Cliente(nombre, correo));
            System.out.println("Cliente " + nombre + " registrado con éxito.");
        } else if (tipo.equals("Empleado")) {
            try {
                System.out.print("Ingrese Cargo: ");
                String cargo = sc.nextLine();
                System.out.print("Ingrese Sueldo: ");
                double sueldo = sc.nextDouble();
                sc.nextLine();
                tienda.registrarEmpleado(new Empleado(nombre, cargo, sueldo));
                System.out.println("Empleado " + nombre + " registrado con éxito.");
            } catch (InputMismatchException e) {
                System.err.println("Error: El sueldo debe ser un número.");
                sc.nextLine();
            }
        }
    }
    
    private static void realizarVenta(Tienda tienda) {
        System.out.println("\n--- INICIO DE VENTA ---");
        
        if (tienda.getClientes().isEmpty() || tienda.getEmpleados().isEmpty()) {
            System.out.println("Debe haber al menos 1 cliente y 1 empleado registrados para realizar una venta.");
            return;
        }

        // 1. Seleccionar Cliente
        System.out.println("\n--- 1. SELECCIÓN DE CLIENTE ---");
        for (int i = 0; i < tienda.getClientes().size(); i++) {
            System.out.println((i + 1) + ". " + tienda.getClientes().get(i).getNombreCliente());
        }
        System.out.print("Seleccione Cliente (número): ");
        int clienteIndex = sc.nextInt() - 1;
        sc.nextLine();
        
        if (clienteIndex < 0 || clienteIndex >= tienda.getClientes().size()) {
            System.err.println("Selección de cliente no válida.");
            return;
        }
        Cliente cliente = tienda.getClientes().get(clienteIndex);
        
        // 2. Seleccionar Empleado
        System.out.println("\n--- 2. SELECCIÓN DE EMPLEADO ---");
        for (int i = 0; i < tienda.getEmpleados().size(); i++) {
            System.out.println((i + 1) + ". " + tienda.getEmpleados().get(i).getNombreEmpleado());
        }
        System.out.print("Seleccione Empleado (número): ");
        int empleadoIndex = sc.nextInt() - 1;
        sc.nextLine();

        if (empleadoIndex < 0 || empleadoIndex >= tienda.getEmpleados().size()) {
            System.err.println("Selección de empleado no válida.");
            return;
        }
        Empleado empleado = tienda.getEmpleados().get(empleadoIndex);
        
        Pedido pedido = tienda.crearPedido(cliente, empleado);
        System.out.println("Pedido creado para " + cliente.getNombreCliente() + " atendido por " + empleado.getNombreEmpleado());

        // 3. Agregar Productos al Pedido
        String agregarMas = "s";
        while (agregarMas.equalsIgnoreCase("s")) {
            listarProductos(tienda);
            System.out.print("\nIngrese el NOMBRE EXACTO del producto a agregar (o 'f' para finalizar): ");
            String nombreProducto = sc.nextLine();

            if (nombreProducto.equalsIgnoreCase("f")) {
                break;
            }

            Producto productoSeleccionado = tienda.buscarProducto(nombreProducto);
            if (productoSeleccionado != null && productoSeleccionado.getStock() > 0) {
                pedido.agregarPedido(productoSeleccionado);
                System.out.println("Producto " + productoSeleccionado.getNombre() + " agregado al pedido.");
            } else if (productoSeleccionado == null) {
                System.err.println("Producto no encontrado.");
            } else {
                 System.err.println("Stock insuficiente para " + productoSeleccionado.getNombre() + ".");
            }
            
            System.out.print("¿Agregar otro producto? (s/n): ");
            agregarMas = sc.nextLine();
        }
        
        if (pedido.getPedidos().isEmpty()) {
            System.out.println("Pedido cancelado: No se agregaron productos.");
            tienda.anularPedido(pedido);
            return;
        }

        // 4. Facturación
        System.out.println("\n--- 4. FACTURACIÓN ---");
        System.out.println("Subtotal: $" + String.format("%.2f", pedido.calcularTotal()));
        System.out.println("Procesando descuentos y generando factura...");
        
        // El método registrarVenta en Tienda se encarga de aplicar descuentos, crear Factura y reducir Stock
        tienda.registrarVenta(pedido); 
        
        int ultimoNumeroFactura = tienda.getFacturas().size(); // Obtenemos la clave de la factura recién creada
        Factura facturaFinal = tienda.getFacturas().get(ultimoNumeroFactura); // Obtenemos la factura del HashMap

        double descuentoAplicado = facturaFinal.getSubtotal() - facturaFinal.getTotal();

        System.out.println("--------------------------------------");
        System.out.println("Venta procesada correctamente.");
        System.out.println("Descuento total aplicado: -$" + String.format("%.2f", descuentoAplicado)); // Línea de visualización
        System.out.println("Total final a pagar: $" + String.format("%.2f", facturaFinal.getTotal()));
        System.out.println("--------------------------------------");
        System.out.println("Venta Finalizada y Facturada: " + facturaFinal);
    }
    
    private static void consultarHistorialCliente(Tienda tienda) {
        System.out.println("\n--- CONSULTA DE HISTORIAL ---");
        if (tienda.getClientes().isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        
        System.out.println("Clientes disponibles:");
        for (int i = 0; i < tienda.getClientes().size(); i++) {
            System.out.println((i + 1) + ". " + tienda.getClientes().get(i).getNombreCliente());
        }
        
        try {
            System.out.print("Seleccione Cliente (número) para ver historial: ");
            int clienteIndex = sc.nextInt() - 1;
            sc.nextLine();

            if (clienteIndex < 0 || clienteIndex >= tienda.getClientes().size()) {
                System.err.println("Selección de cliente no válida.");
                return;
            }
            
            Cliente cliente = tienda.getClientes().get(clienteIndex);
            
            System.out.println("\n--- HISTORIAL DE COMPRAS de " + cliente.getNombreCliente() + " ---");
            if (cliente.getHistorial().isEmpty()) {
                System.out.println("El cliente no tiene compras registradas.");
            } else {
                for (Factura f : cliente.getHistorial()) {
                    System.out.println(f);
                }
            }
        } catch (InputMismatchException e) {
            System.err.println("Error: Ingrese un número para la opción.");
            sc.nextLine();
        }
    }
    
    
    // ProyectoGrupo7.java - Añadir este nuevo método auxiliar

    private static void menuReportes(Tienda tienda) {
        System.out.println("\n--- GENERACIÓN DE REPORTES ---");
        System.out.println("1. Reporte de Productos Más Vendidos");
        System.out.println("2. Reporte de Clientes Más Frecuentes");
        System.out.print("Seleccione un reporte (1/2): ");

        try {
            int opcion = sc.nextInt();
            sc.nextLine();

            if (tienda.getFacturas().isEmpty()) {
            System.out.println("No hay ventas registradas para generar reportes.");
                return;
            }

            if (opcion == 1) {
                System.out.println("\n--- TOP PRODUCTOS MÁS VENDIDOS ---");
                Map<Producto, Integer> reporte = tienda.generarReporteProductosMasVendidos();
            
                int rank = 1;
                for (Map.Entry<Producto, Integer> entry : reporte.entrySet()) {
                    System.out.printf("%d. %s: %d unidades vendidas.\n", 
                        rank++, 
                        entry.getKey().getNombre(), 
                        entry.getValue());
                }

            } else if (opcion == 2) {
                System.out.println("\n--- TOP CLIENTES MÁS FRECUENTES ---");
                List<Cliente> reporte = tienda.generarReporteClientesMasFrecuentes();
            
                int rank = 1;
                for (Cliente cliente : reporte) {
                    System.out.printf("%d. %s: %d compras registradas.\n", 
                        rank++, 
                        cliente.getNombreCliente(), 
                        cliente.getHistorial().size());
                }

            } else {
                System.out.println("Opción no válida.");
            }
        } catch (InputMismatchException e) {
            System.err.println("Error: Ingrese un número para la opción.");
            sc.nextLine();
    }
}

    private static void inicializarDatos(Tienda tienda) {
        /* Pruebas */
        tienda.registrarEmpleado(new Empleado("Sergio Pérez", "Vendedor", 450.00));
        tienda.registrarEmpleado(new Empleado("Checo V.", "Gerente", 800.00));
        tienda.registrarCliente(new Cliente("Max Verstappen", "maxvert@hotmail.com"));
        tienda.registrarCliente(new Cliente("Charles Leclerc", "cleclerc@ferrari.com"));
        tienda.registrarProdcuto(new Videojuego("Call of Duty: MW3", 69.99, 80, "PS5", "Acción"));
        tienda.registrarProdcuto(new Consola("Play Station 5", 549.99, 50, 1, "Slim"));
        tienda.registrarProdcuto(new Accesorio("Dualsense", 80.00, 150, "Mando"));
    }
}
 
