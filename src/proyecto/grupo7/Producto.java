package proyecto.grupo7;

public abstract class Producto implements AplicarDescuento{
        /* Atributos */
    protected String nombre;
    protected double precio;
    protected int stock;
    
    /* Constructor */
    public Producto(String nombre, double precio, int stock){
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    } 
    
    /* Getters y Setters */
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }else{
            System.err.println("Error: el stock no puede ser negativo");
            
        }
    }
    
    /* toString */
    public String toString(){
        return "Producto: " + nombre + " | Precio $: " + precio + " | Stock: " + stock;
    }
    
}
