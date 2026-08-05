package ibaceta.tadeo.pkgfinal.java.pkg2025.modelo;

import java.util.Comparator;

public class ComparadorTitularVehiculo implements Comparator<Vehiculo>{

    @Override
    public int compare(Vehiculo o1, Vehiculo o2) {
        return o1.getTitular().compareToIgnoreCase(o2.getTitular());
    }   
}
