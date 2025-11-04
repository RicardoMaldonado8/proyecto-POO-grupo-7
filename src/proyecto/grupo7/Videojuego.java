package proyecto.grupo7;

public class Videojuego extends Producto implements AplicarDescuento{
    /* Atributos */
    private String plataforma;
    private String clasificacion;
    
    /* Constructor */
    public Videojuego(String nombre, double precio, int stock, String plataforma, String clasificacion){
        super(nombre, precio, stock);
        this.plataforma = plataforma;
        this.clasificacion = clasificacion;
    }
    
    
    /* getters y setters */
    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    
    /* Método */ 
    @Override
    public double aplicarDescuento() {
        return this.precio * 0.10;
    }
    
    @Override
    public String toString() {
        return super.toString() + " Plataforma: " + plataforma + "  Clasificación: " + clasificacion;
    }

    
}
