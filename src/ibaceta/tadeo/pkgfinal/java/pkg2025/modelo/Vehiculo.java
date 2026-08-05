package ibaceta.tadeo.pkgfinal.java.pkg2025.modelo;

public abstract class Vehiculo implements Comparable<Vehiculo>{
    private String modelo;
    private String patente;
    private String titular;
    private int kilometraje;
    private ColorVehiculo color;

    public Vehiculo(String modelo, String patente, ColorVehiculo color,String titular, int kilometraje){ 
        this.modelo = modelo; this.patente = patente; this.titular = titular;
        this.kilometraje = kilometraje;
        this.color = color;
    } 

    public Vehiculo(String modelo, String patente, ColorVehiculo color, int kilometraje){
        this(modelo, patente, color, "DESCONOCIDO", kilometraje);
    } 

    public Vehiculo(String modelo, String patente, ColorVehiculo color){
        this(modelo, patente, color, "DESCONOCIDO", 0); 
    } 

    public String viajar(int distancia){
        this.kilometraje += distancia; 
        return "Se recorrieron: " + distancia + "Km. Kilometraje actual: " + this.kilometraje + "Km."; 
    } 
    
    public String vender(String nuevoTitular, double precio){ 
        this.titular = nuevoTitular;
        return "Venta Exitosa. Se vendio el vehiculo a " + nuevoTitular + " por $" + precio;
    } 

    public String vender(String nuevoTitular){ 
        this.titular = nuevoTitular;
        return "Venta Exitosa. Se vendio el vehiculo a " + nuevoTitular;
    }

    public String repintar(ColorVehiculo nuevoColor){
        this.color = nuevoColor; 
        return "Vehiculo pintado de color: "+ nuevoColor;
    } 

    @Override
    public String toString(){
        return "Modelo: " + this.modelo + ", Patente: " + this.patente + ", Titular: " + this.titular + ", Kilometraje: " + this.kilometraje + ", Color: " + this.color; 
    } 

    @Override 
    public boolean equals(Object obj){
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false; 
        } 
        if (!(obj instanceof Vehiculo)) {
            return false; 
        } 
        Vehiculo otro = (Vehiculo) obj;
        return this.patente.equals(otro.patente);
    } 

    @Override 
    public int hashCode() {
        return patente.hashCode(); 
    } 

    public String getModelo() {
        return this.modelo;
    } 

    public String getPatente() {
        return this.patente;
    } 

    public String getTitular() { 
        return this.titular; 
    }

    public int getKilometraje() { 
        return this.kilometraje; 
    } 

    public ColorVehiculo getColor() {
        return color; 
    }    

    @Override
    public int compareTo(Vehiculo otro) {
        return this.getPatente().compareToIgnoreCase(otro.getPatente());
    }
}
