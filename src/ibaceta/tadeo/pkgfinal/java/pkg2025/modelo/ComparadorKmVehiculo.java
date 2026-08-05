package ibaceta.tadeo.pkgfinal.java.pkg2025.modelo;

import java.util.Comparator;

public class ComparadorKmVehiculo implements Comparator<Vehiculo>{

    @Override
    public int compare(Vehiculo o1, Vehiculo o2) {
        return o1.getKilometraje() - o2.getKilometraje();
    }
}
