package ibaceta.tadeo.pkgfinal.java.pkg2025.modelo;

public class Camion extends Vehiculo implements Acoplable{
    private double altura;
    private double cargaMaxima;
    
    public Camion(String modelo, String patente, ColorVehiculo color, String titular, int kilometraje, double altura, double cargaMaxima) { 
        super(modelo, patente, color, titular, kilometraje);
        this.altura = altura;
        this.cargaMaxima = cargaMaxima; 
    } 
    
    public Camion(String modelo, String patente, ColorVehiculo color, int kilometraje, double altura, double cargaMaxima) {
        this(modelo, patente, color, "DESCONOCIDO", kilometraje, altura, cargaMaxima); 
    }
    
    public Camion(String modelo, String patente, ColorVehiculo color, double altura, double cargaMaxima) {
        this(modelo, patente, color, "DESCONOCIDO", 0, altura, cargaMaxima);
    } 
    
    public double getAltura() { 
        return this.altura;
    } 
    
    public double getCargaMaxima() { 
        return this.cargaMaxima;
    }
    
    @Override 
    public String agregarAcoplado(double peso) { 
        if (peso > this.getCargaMaxima()){ 
            throw new UnsupportedOperationException("No se puede aplicar el remolque, ya que supera la carga máxima del camión."); 
        }
        return "Se acoplo un remolque de " + peso + " kg."; 
    }
    
    @Override 
    public String toString(){ 
        return super.toString() + ", Altura: " + this.altura + ", Carga Maxima Admitida (KG): " + this.cargaMaxima; 
    }
}