package estacionamiento.modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

// Modelo principal: administra los vehículos y sus archivos.
public class Estacionamiento implements GestionArchivos {
    // Cantidad de cajones disponibles (constante).
    public static final int TOTAL_CAJONES = 10;

    // La clave son las placas: permite buscar directamente y evitar repetidas.
    private final HashMap<String, Vehiculo> vehiculos = new HashMap<>();

    // Agrega un vehículo si sus placas y su cajón son válidos.
    public void agregar(Vehiculo vehiculo) throws DatoInvalidoException {
        // Primera regla: el cajón debe existir.
        if (vehiculo.getCajon() < 1 || vehiculo.getCajon() > TOTAL_CAJONES) {
            throw new DatoInvalidoException("Cajón fuera del rango de 1 a " + TOTAL_CAJONES);
        }
        // Segunda regla: las placas no se pueden repetir.
        if (vehiculos.containsKey(normalizar(vehiculo.getPlacas()))) {
            throw new DatoInvalidoException("Placas duplicadas: " + vehiculo.getPlacas());
        }
        // anyMatch revisa si algún vehículo ya usa ese cajón.
        if (vehiculos.values().stream().anyMatch(v -> v.getCajon() == vehiculo.getCajon())) {
            throw new DatoInvalidoException("Cajón ocupado: " + vehiculo.getCajon());
        }
        // Si cumple las reglas, se guarda usando sus placas como clave.
        vehiculos.put(normalizar(vehiculo.getPlacas()), vehiculo);
    }

    // Regresa el vehículo con esas placas, o null si no existe.
    public Vehiculo buscar(String placas) {
        return vehiculos.get(normalizar(placas));
    }

    // Retira el vehículo y lo regresa, o regresa null si no existe.
    public Vehiculo retirar(String placas) {
        return vehiculos.remove(normalizar(placas));
    }

    // Lista de referencias Vehiculo ordenada por número de cajón.
    public List<Vehiculo> getVehiculos() {
        // Se copia a una lista para ordenarla sin modificar el HashMap.
        List<Vehiculo> lista = new ArrayList<>(vehiculos.values());
        lista.sort(Comparator.comparingInt(Vehiculo::getCajon));
        return lista;
    }

    @Override
    public void guardar(String ruta) throws IOException {
        // try-with-resources cierra el archivo, aun si ocurre un error.
        try (BufferedWriter escritor = Files.newBufferedWriter(Path.of(ruta))) {
            // Escribe un vehículo por línea.
            for (Vehiculo vehiculo : getVehiculos()) {
                escritor.write(vehiculo.aLineaArchivo());
                escritor.newLine();
            }
        }
    }

    // Los registros válidos se agregan a los que ya están en el estacionamiento.
    @Override
    public List<String> cargar(String ruta) throws IOException {
        // Aquí se acumulan los mensajes de los registros incorrectos.
        List<String> errores = new ArrayList<>();
        try (BufferedReader lector = Files.newBufferedReader(Path.of(ruta))) {
            String linea;
            int numero = 0;
            // readLine regresa null cuando se llega al final del archivo.
            while ((linea = lector.readLine()) != null) {
                numero++;
                // El try está dentro del ciclo para omitir solo la línea incorrecta.
                try {
                    // Algunos editores agregan una marca invisible al inicio del archivo.
                    agregar(crearVehiculo(linea.replace("\uFEFF", "")));
                } catch (DatoInvalidoException e) {
                    errores.add("Línea " + numero + ": " + e.getMessage());
                }
            }
        }
        // IOException no se captura aquí: la maneja el controlador por separado.
        return errores;
    }

    // Valida una línea TIPO;PLACAS;MARCA;MODELO;CAJON y crea el objeto.
    private Vehiculo crearVehiculo(String linea) throws DatoInvalidoException {
        // El -1 conserva los campos vacíos que estén al final.
        String[] campos = linea.split(";", -1);
        // Deben ser exactamente cinco campos.
        if (campos.length != 5) {
            throw new DatoInvalidoException("Número incorrecto de campos (se esperan 5)");
        }
        // Quita espacios sobrantes y revisa que ningún campo esté vacío.
        for (int i = 0; i < campos.length; i++) {
            campos[i] = campos[i].trim();
            if (campos[i].isEmpty()) {
                throw new DatoInvalidoException("Hay campos vacíos");
            }
        }

        // Convierte el texto del cajón a un número entero.
        int cajon;
        try {
            cajon = Integer.parseInt(campos[4]);
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("Cajón no numérico: " + campos[4]);
        }

        // Según el tipo, crea el objeto de la subclase que corresponde.
        String placas = normalizar(campos[1]);
        if (campos[0].equalsIgnoreCase("Automovil")) {
            return new Automovil(placas, campos[2], campos[3], cajon);
        }
        if (campos[0].equalsIgnoreCase("Motocicleta")) {
            return new Motocicleta(placas, campos[2], campos[3], cajon);
        }
        // Si no coincidió con ningún tipo, el registro es incorrecto.
        throw new DatoInvalidoException("Tipo desconocido: " + campos[0]);
    }

    // Iguala el formato para que "abc123" y "ABC123" sean las mismas placas.
    private String normalizar(String placas) {
        return placas.trim().toUpperCase();
    }
}
