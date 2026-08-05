package ibaceta.tadeo.pkgfinal.java.pkg2025.modelo;

public class Auto extends Vehiculo implements Acoplable{
    private int puertas;
    private TipoAuto categoria;
    
    public Auto(String modelo, String patente, ColorVehiculo color, String titular, int kilometraje, int puertas, TipoAuto categoria) {
        super(modelo, patente, color, titular, kilometraje);
        this.puertas = puertas; 
        this.categoria = categoria;
    } 
    
    public Auto(String modelo, String patente, ColorVehiculo color, int kilometraje, int puertas, TipoAuto categoria) {
        this(modelo, patente, color, "DESCONOCIDO", kilometraje, puertas, categoria);
    }
    
    public Auto(String modelo, String patente, ColorVehiculo color, int puertas, TipoAuto categoria) {
        this(modelo, patente, color, "DESCONOCIDO", 0, puertas, categoria);
    }
    
    @Override 
    public String agregarAcoplado(double peso) { 
        if(this.getCategoria() != TipoAuto.PICKUP){
            throw new UnsupportedOperationException("Solo las PICK UPs pueden acoplar trailers");
        } 
        return "Se acopló un remolque de " + peso + " kg a la pickup.";
    } 
    
    @Override 
    public String toString(){
        return super.toString() + ", Puertas: " + this.puertas + ", Categoria: " + this.categoria; 
    } 
    
    public int getPuertas() { 
        return this.puertas;
    } 
    
    public TipoAuto getCategoria() { 
        return this.categoria; 
    }
}
