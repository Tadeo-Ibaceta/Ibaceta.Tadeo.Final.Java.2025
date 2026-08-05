package ibaceta.tadeo.pkgfinal.java.pkg2025.modelo;

import java.util.Iterator;
import java.util.List;

public class VehiculoIterator implements Iterator<Vehiculo>{
    
    private List<Vehiculo> vehiculos;
    private int posicion;

    public VehiculoIterator(List<Vehiculo> vehiculos) {
        this.vehiculos = vehiculos;
        this.posicion = 0;
    }

    @Override
    public boolean hasNext() {
        return posicion < vehiculos.size();
    }

    @Override
    public Vehiculo next() {
        return vehiculos.get(posicion++);
    }
}
