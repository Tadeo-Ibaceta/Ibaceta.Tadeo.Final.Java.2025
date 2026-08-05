package ibaceta.tadeo.pkgfinal.java.pkg2025.modelo;

import java.util.List;

public interface Serializadora<T> {
    public boolean serializarJSON(String archivo, List<T> datos);
    public List<T> deserializarJSON(String archivo);
    
    public boolean serializarCSV(String archivo, List<T> datos);
    public List<T> deserializarCSV(String archivo);
    
    public boolean exportarTXT(String archivo, List<T> datos);
}
