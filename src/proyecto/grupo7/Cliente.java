package proyecto.grupo7;

import java.util.ArrayList;

public class Cliente {
    /* Atributos */
    private String nombreCliente;
    private String correo;
    
    /* Atributo conectado */
    private ArrayList<Factura> historial;
    
    
    /* Constructor */
    public Cliente (String nombreCliente, String correo){
        this.nombreCliente = nombreCliente;
        this.correo = correo;
        this.historial = new ArrayList<>();
    } 
    
    
    /* Encapsulamiento / GETTER - SETTER */
    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public ArrayList<Factura> getHistorial() {
        return historial;
    }

    public void setHistorial(ArrayList<Factura> historial) {
        this.historial = historial;
    }
    

    /* Métodos */
    public void agregarHistorial(Factura factura){
        this. historial.add(factura);
    }
    
    
    /* toString */
    @Override
    public String toString(){
        return "Cliente: " + nombreCliente + " | Correo: " + correo;
    }
}
