package ibaceta.tadeo.pkgfinal.java.pkg2025;

import ibaceta.tadeo.pkgfinal.java.pkg2025.modelo.GestorVehiculos;
import ibaceta.tadeo.pkgfinal.java.pkg2025.modelo.ColorVehiculo;
import ibaceta.tadeo.pkgfinal.java.pkg2025.modelo.Camion;
import ibaceta.tadeo.pkgfinal.java.pkg2025.modelo.Auto;
import ibaceta.tadeo.pkgfinal.java.pkg2025.modelo.TipoAuto;
import ibaceta.tadeo.pkgfinal.java.pkg2025.modelo.TipoMoto;
import ibaceta.tadeo.pkgfinal.java.pkg2025.modelo.Moto;
import ibaceta.tadeo.pkgfinal.java.pkg2025.modelo.Vehiculo;
import java.util.List;

public class IbacetaTadeoFinalJava2025 {

    public static void main(String[] args) {
        GestorVehiculos gestor = new GestorVehiculos();

        // ===========================
        // Crear vehículos
        // ===========================

        Auto auto = new Auto(
                "Focus",
                "ABC123",
                ColorVehiculo.AZUL,
                "Tadeo",
                25000,
                4,
                TipoAuto.SEDAN);

        Moto moto = new Moto(
                "XR150",
                "DEF456",
                ColorVehiculo.NEGRO,
                "Juan",
                12000,
                150,
                TipoMoto.ENDURO);

        Camion camion = new Camion(
                "Volvo FH",
                "GHI789",
                ColorVehiculo.BLANCO,
                "Carlos",
                350000,
                3.8,
                18000);

        // ===========================
        // CRUD
        // ===========================

        System.out.println("=== AGREGAR ===");

        gestor.agregar(auto);
        gestor.agregar(moto);
        gestor.agregar(camion);

        gestor.obtenerTodos().forEach(System.out::println);
        //System.out.println(gestor.obtenerTodos());

        // ===========================
        // UPDATE
        // ===========================

        System.out.println("\n=== ACTUALIZAR ===");

        Auto autoNuevo = new Auto(
                "Focus Titanium",
                "ABC123",
                ColorVehiculo.ROJO,
                "Tadeo",
                26000,
                4,
                TipoAuto.SEDAN);

        gestor.actualizar(auto, autoNuevo);

        gestor.obtenerTodos().forEach(System.out::println);
        //System.out.println(gestor.obtenerTodos());

        // ===========================
        // DELETE
        // ===========================

        System.out.println("\n=== ELIMINAR ===");

        gestor.eliminar(moto);

        gestor.obtenerTodos().forEach(System.out::println);
        //System.out.println(gestor.obtenerTodos());

        // Volvemos a agregarla
        gestor.agregar(moto);

        // ===========================
        // ITERADOR PERSONALIZADO
        // ===========================

        System.out.println("\n=== ITERADOR ===");

        for (Vehiculo v : gestor) {
            System.out.println(v);
        }

        // ===========================
        // FILTRO
        // ===========================

        System.out.println("\n=== FILTRO (> 30000 km) ===");

        List<Vehiculo> filtrados =
                gestor.filtrar(v -> v.getKilometraje() > 30000);

        filtrados.forEach(System.out::println);

        // ===========================
        // CONSUMER
        // ===========================

        System.out.println("\n=== CONSUMER ===");

        gestor.aplicarCambios(v -> v.viajar(1000));

        gestor.obtenerTodos().forEach(System.out::println);
        //System.out.println(gestor.obtenerTodos());

        // ===========================
        // ORDENAMIENTO
        // ===========================

        System.out.println("\n=== ORDEN POR MODELO ===");

        gestor.ordenarPorModelo();

        gestor.obtenerTodos().forEach(System.out::println);
        //System.out.println(gestor.obtenerTodos());
        
        
        // ===========================
        //  EQUALS
        // ===========================
        System.out.println("\n=== EQUALS ===");

        Auto copia = new Auto(
                "Otro",
                "ABC123",
                ColorVehiculo.GRIS,
                4,
                TipoAuto.SUV);

        System.out.println(autoNuevo.equals(copia));

        // ===========================
        // JSON
        // ===========================

        System.out.println("\n=== JSON ===");

        gestor.serializarJSON(
                "vehiculos.json",
                gestor.obtenerTodos());

        List<Vehiculo> json =
                gestor.deserializarJSON("vehiculos.json");

        json.forEach(System.out::println);

        // ===========================
        // CSV
        // ===========================

        System.out.println("\n=== CSV ===");

        gestor.serializarCSV(
                "vehiculos.csv",
                gestor.obtenerTodos());

        List<Vehiculo> csv =
                gestor.deserializarCSV("vehiculos.csv");

        csv.forEach(System.out::println);

        // ===========================
        // TXT
        // ===========================

        System.out.println("\n=== TXT ===");

        gestor.exportarTXT(
                "reporte.txt",
                gestor.obtenerTodos());

        System.out.println("Reporte generado correctamente.");
    }
}
