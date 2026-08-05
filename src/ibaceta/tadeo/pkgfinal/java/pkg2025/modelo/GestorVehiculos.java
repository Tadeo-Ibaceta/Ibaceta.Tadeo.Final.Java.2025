package ibaceta.tadeo.pkgfinal.java.pkg2025.modelo;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class GestorVehiculos implements Iterable<Vehiculo>, Manipulable<Vehiculo>, Serializadora<Vehiculo>{
    
    private ArrayList<Vehiculo> vehiculos;
    
    public GestorVehiculos() {
        vehiculos = new ArrayList<>();
    }

    @Override
    public boolean agregar(Vehiculo v) {
        if (v == null){
            try {
                throw new VehiculoNuloException("Error, el vehiculo es nulo.");
            } catch (VehiculoNuloException e) {
                System.out.println(e.getMessage());
                return false;
            }
        }
        return vehiculos.add(v);
    }

    @Override
    public boolean eliminar(Vehiculo v) {
        if (!vehiculos.contains(v)) {
            try {
                throw new VehiculoNoEncontradoException("Error: el vehiculo no existe en el catálogo.");
            } catch (VehiculoNoEncontradoException e) {
                System.out.println(e.getMessage());
                return false;
            }
        }
        return vehiculos.remove(v);
    }
    
    @Override
    public boolean actualizar(Vehiculo viejo, Vehiculo nuevo) {
        if (nuevo == null){
            try {
                throw new VehiculoNuloException("Error, el vehiculo es nulo.");
            } catch (VehiculoNuloException e) {
                System.out.println(e.getMessage());
                return false;
            }
        }
        int indice = vehiculos.indexOf(viejo);

        if (indice == -1) {
            try {
                throw new VehiculoNoEncontradoException(
                    "Error: El vehículo a actualizar no existe en el cátalogo."
                );
            } catch (VehiculoNoEncontradoException e) {
                System.out.println(e.getMessage());
                return false;
            }
        }
        vehiculos.set(indice, nuevo);
        return true;
    }

    @Override
    public List<Vehiculo> obtenerTodos() {
        if (vehiculos.isEmpty()) {
            try {
                throw new ListaVaciaException("La lista de vehiculos está vacía.");
            } catch (ListaVaciaException e) {
                System.out.println(e.getMessage());
            }
        }
        return vehiculos;
    }

    @Override
    public List<Vehiculo> filtrar(Predicate<Vehiculo> filtro) {
        return filtrar(vehiculos, filtro);
    }
    
    public <T extends Vehiculo> List<T> filtrar(List<T> lista, Predicate<? super T> filtro) {
        List<T> resultado = new ArrayList<>();

        for (T elemento : lista) {
            if (filtro.test(elemento)) {
                resultado.add(elemento);
            }
        }
        return resultado;
    }

    @Override
    public Iterator<Vehiculo> iterator() {
        return new VehiculoIterator(vehiculos);
    }
    
    public void aplicarCambios(Consumer<Vehiculo> accion){
        for(Vehiculo v : vehiculos){
            accion.accept(v);
        }
    }
    
    public void ordenarPorKm() {
        vehiculos.sort(new ComparadorKmVehiculo());
    }
    
    public void ordenarPorTitular() {
        vehiculos.sort(new ComparadorTitularVehiculo());
    }
    
    public void ordenarPorModelo() {
        vehiculos.sort(new ComparadorModeloVehiculo());
    }
    
    //Gson no puede instanciar una clase abstracta, por eso leo el campo tipo y construyo la subclase correspondiente.
    @Override
    public boolean serializarJSON(String archivo, List<Vehiculo> datos) {
        try (FileWriter fw = new FileWriter(archivo)) {
            JsonArray array = new JsonArray();

            for (Vehiculo v : datos) {
                JsonObject obj = new JsonObject();

                // Datos comunes
                obj.addProperty("tipo", v.getClass().getSimpleName());
                obj.addProperty("modelo", v.getModelo());
                obj.addProperty("patente", v.getPatente());
                obj.addProperty("color", v.getColor().toString());
                obj.addProperty("titular", v.getTitular());
                obj.addProperty("kilometraje", v.getKilometraje());

                // Datos específicos
                if (v instanceof Auto auto) {
                    obj.addProperty("puertas", auto.getPuertas());
                    obj.addProperty("categoria", auto.getCategoria().toString());
                } 
                else if (v instanceof Moto moto) {
                    obj.addProperty("cilindrada", moto.getCilindrada());
                    obj.addProperty("categoria", moto.getCategoria().toString());
                } 
                else if (v instanceof Camion camion) {
                    obj.addProperty("altura", camion.getAltura());
                    obj.addProperty("cargaMaxima", camion.getCargaMaxima());
                }
                array.add(obj);
            }
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(array, fw);

            return true;
        } catch (Exception e) {
            System.out.println("Error al serializar JSON: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Vehiculo> deserializarJSON(String archivo) {
        List<Vehiculo> lista = new ArrayList<>();

        try (FileReader fr = new FileReader(archivo)) {
            JsonArray array = JsonParser.parseReader(fr).getAsJsonArray();

            for (JsonElement elemento : array) {
                JsonObject obj = elemento.getAsJsonObject();
                String tipo = obj.get("tipo").getAsString();

                switch (tipo) {
                    case "Auto":
                        lista.add(
                            new Auto(
                                obj.get("modelo").getAsString(),
                                obj.get("patente").getAsString(),
                                ColorVehiculo.valueOf(obj.get("color").getAsString()),
                                obj.get("titular").getAsString(),
                                obj.get("kilometraje").getAsInt(),
                                obj.get("puertas").getAsInt(),
                                TipoAuto.valueOf(obj.get("categoria").getAsString())
                            )
                        );
                        break;
                    case "Moto":
                        lista.add(
                            new Moto(
                                obj.get("modelo").getAsString(),
                                obj.get("patente").getAsString(),
                                ColorVehiculo.valueOf(obj.get("color").getAsString()),
                                obj.get("titular").getAsString(),
                                obj.get("kilometraje").getAsInt(),
                                obj.get("cilindrada").getAsInt(),
                                TipoMoto.valueOf(obj.get("categoria").getAsString())
                            )
                        );
                        break;
                    case "Camion":
                        lista.add(
                            new Camion(
                                obj.get("modelo").getAsString(),
                                obj.get("patente").getAsString(),
                                ColorVehiculo.valueOf(obj.get("color").getAsString()),
                                obj.get("titular").getAsString(),
                                obj.get("kilometraje").getAsInt(),
                                obj.get("altura").getAsDouble(),
                                obj.get("cargaMaxima").getAsDouble()
                            )
                        );
                        break;
                }
            }
        } catch (Exception e) {
            System.out.println("Error al deserializar JSON: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean serializarCSV(String archivo, List<Vehiculo> datos) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {

            pw.println("Tipo,Modelo,Patente,Color,Titular,Kilometraje,Puertas,TipoAuto,Cilindrada,TipoMoto,Altura,CargaMaxima");

            for (Vehiculo v : datos) {
                String tipo = v.getClass().getSimpleName();

                String puertas = "";
                String tipoAuto = "";
                String cilindrada = "";
                String tipoMoto = "";
                String altura = "";
                String cargaMaxima = "";

                if (v instanceof Auto) {
                    Auto auto = (Auto) v;

                    puertas = String.valueOf(auto.getPuertas());
                    tipoAuto = auto.getCategoria().toString();
                }
                else if (v instanceof Moto) {
                    Moto moto = (Moto) v;

                    cilindrada = String.valueOf(moto.getCilindrada());
                    tipoMoto = moto.getCategoria().toString();
                }
                else if (v instanceof Camion) {
                    Camion camion = (Camion) v;

                    altura = String.valueOf(camion.getAltura());
                    cargaMaxima = String.valueOf(camion.getCargaMaxima());
                }

                pw.println(
                        tipo + "," +
                        v.getModelo() + "," +
                        v.getPatente() + "," +
                        v.getColor() + "," +
                        v.getTitular() + "," +
                        v.getKilometraje() + "," +
                        puertas + "," +
                        tipoAuto + "," +
                        cilindrada + "," +
                        tipoMoto + "," +
                        altura + "," +
                        cargaMaxima
                );
            }
            return true;
            
        } catch (Exception e) {
            System.out.println("Error al exportar CSV: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Vehiculo> deserializarCSV(String archivo) {
        List<Vehiculo> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            br.readLine(); // <-- salta la cabecera

            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                String tipo = datos[0];
                String modelo = datos[1];
                String patente = datos[2];
                ColorVehiculo color = ColorVehiculo.valueOf(datos[3]);
                String titular = datos[4];
                int kilometraje = Integer.parseInt(datos[5]);

                switch (tipo) {
                    case "Auto":
                        lista.add(
                            new Auto(
                                modelo,
                                patente,
                                color,
                                titular,
                                kilometraje,
                                Integer.parseInt(datos[6]),
                                TipoAuto.valueOf(datos[7])
                            )
                        );
                        break;

                    case "Moto":
                        lista.add(
                            new Moto(
                                modelo,
                                patente,
                                color,
                                titular,
                                kilometraje,
                                Integer.parseInt(datos[8]),
                                TipoMoto.valueOf(datos[9])
                            )
                        );
                        break;

                    case "Camion":
                        lista.add(
                            new Camion(
                                modelo,
                                patente,
                                color,
                                titular,
                                kilometraje,
                                Double.parseDouble(datos[10]),
                                Double.parseDouble(datos[11])
                            )
                        );
                        break;
                }
            }
        } catch (Exception e) {
            System.out.println("Error al importar CSV: " + e.getMessage());
        }
        return lista; 
    }

    @Override
    public boolean exportarTXT(String archivo, List<Vehiculo> datos) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {

            pw.println("<==============================================>");
            pw.println("          REPORTE DE VEHÍCULOS");
            pw.println("<==============================================>");
            pw.println();

            pw.println("Cantidad de vehículos: " + datos.size());
            pw.println();

            for (Vehiculo v : datos) {
                pw.println("<---------------------------------------------->");

                pw.println("Tipo: " + v.getClass().getSimpleName());
                pw.println("Modelo: " + v.getModelo());
                pw.println("Patente: " + v.getPatente());
                pw.println("Titular: " + v.getTitular());
                pw.println("Color: " + v.getColor());
                pw.println("Kilometraje: " + v.getKilometraje());

                if (v instanceof Auto auto) {
                    pw.println("Puertas: " + auto.getPuertas());
                    pw.println("Categoría: " + auto.getCategoria());
                }
                else if (v instanceof Moto moto) {
                    pw.println("Cilindrada: " + moto.getCilindrada());
                    pw.println("Categoría: " + moto.getCategoria());
                } 
                else if (v instanceof Camion camion) {
                    pw.println("Altura: " + camion.getAltura() + " m");
                    pw.println("Carga máxima: " + camion.getCargaMaxima() + " kg");
                }
            }
            pw.println("\n<==============================================>");
            return true;
            
        } catch (Exception e) {
            System.out.println("Error al exportar TXT: " + e.getMessage());
            return false;
        }
    }
}