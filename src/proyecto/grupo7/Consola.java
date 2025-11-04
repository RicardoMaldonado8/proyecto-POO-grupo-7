package proyecto.grupo7;

public class Consola extends Producto implements AplicarDescuento{
    /* Atributos */
    private int numeroControles;
    private String version;
    
    /* Constructor */
    public Consola (String nombre, double precio, int stock, int numeroControles, String version){
        super(nombre, precio, stock);
        this.numeroControles = numeroControles;
        this.version = version;
    }
    
    // getters y setters
    public int getNumeroControles() {
        return numeroControles;
    }

    public void setNumeroControles(int numeroControles) {
        this.numeroControles = numeroControles;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }


    /* Método */ 
    @Override
    public double aplicarDescuento() {
        return this.precio * 0.05;
    }
}
