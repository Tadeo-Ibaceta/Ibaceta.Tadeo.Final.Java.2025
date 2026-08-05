package ibaceta.tadeo.pkgfinal.java.pkg2025.modelo;

import java.util.List;
import java.util.function.Predicate;

public interface Manipulable<T> {

    public boolean agregar(T t);
    public boolean eliminar(T t);
    public boolean actualizar(T viejo, T nuevo);
    public List<T> obtenerTodos();
    public List<T> filtrar(Predicate<T> filtro);    
}