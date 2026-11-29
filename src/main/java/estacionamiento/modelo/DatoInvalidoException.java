package estacionamiento.modelo;

// Excepción personalizada para errores de validación de un registro.
public class DatoInvalidoException extends Exception {
    // Recibe el motivo, que después se obtiene con getMessage().
    public DatoInvalidoException(String motivo) {
        super(motivo);
    }
}
