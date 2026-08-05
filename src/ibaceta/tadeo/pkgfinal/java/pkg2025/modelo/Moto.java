package ibaceta.tadeo.pkgfinal.java.pkg2025.modelo;

public class Moto extends Vehiculo{
    private int cilindrada; 
    private TipoMoto categoria;
    
    public Moto(String modelo, String patente, ColorVehiculo color, String titular, int kilometraje, int cilindrada, TipoMoto categoria) {
        super(modelo, patente, color, titular, kilometraje);
        this.cilindrada = cilindrada; 
        this.categoria = categoria; 
    } 
    
    public Moto(String modelo, String patente, ColorVehiculo color, int kilometraje, int cilindrada, TipoMoto categoria) {
        this(modelo, patente, color, "DESCONOCIDO", kilometraje, cilindrada, categoria);
    } 
    
    public Moto(String modelo, String patente, ColorVehiculo color, int cilindrada, TipoMoto categoria) { 
        this(modelo, patente, color, "DESCONOCIDO", 0, cilindrada, categoria);
    } 
    
    @Override 
    public String toString(){ 
        return super.toString() + ", Cilindrada: " + this.cilindrada + ", Categoria: " + this.categoria; 
    }
    
    public int getCilindrada() { 
        return this.cilindrada;
    } 
    
    public TipoMoto getCategoria() { 
        return categoria;
    }
}