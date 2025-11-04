package proyecto.grupo7;

public class Accesorio extends Producto implements AplicarDescuento{
        /* Atributos */
    private String tipo;
    
    /*Constructor */
    public Accesorio(String nombre, double precio, int stock, String tipo){
        super(nombre, precio, stock);
        this.tipo = tipo;
    }
    
    // getters y setters
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    /* Método */ 
    @Override
    public double aplicarDescuento() {
        return this.precio * 0.15;
    }
}
