package estacionamiento.modelo;

import java.io.IOException;
import java.util.List;

// Operaciones de archivos que debe implementar una clase.
public interface GestionArchivos {
    // Guarda los datos en la ruta indicada.
    void guardar(String ruta) throws IOException;

    // Carga los datos y regresa los mensajes de los registros incorrectos.
    List<String> cargar(String ruta) throws IOException;
}
