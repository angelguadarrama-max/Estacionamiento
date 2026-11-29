package estacionamiento.controlador;

import estacionamiento.modelo.Estacionamiento;
import estacionamiento.modelo.Vehiculo;
import estacionamiento.vista.EstacionamientoVista;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

// Controlador: responde a los botones, usa el modelo y actualiza la vista.
public class EstacionamientoControlador {
    // Nombre del archivo donde se guardan los vehículos.
    private static final String ARCHIVO_GUARDADO = "vehiculos_guardados.txt";

    private final Estacionamiento modelo;
    private final EstacionamientoVista vista;
    private final Stage ventana;

    // Recibe el modelo, la vista y la ventana que va a utilizar.
    public EstacionamientoControlador(Estacionamiento modelo, EstacionamientoVista vista, Stage ventana) {
        this.modelo = modelo;
        this.vista = vista;
        this.ventana = ventana;

        // Cada expresión lambda indica qué método ejecuta un botón.
        vista.getBotonCargar().setOnAction(evento -> cargar());
        vista.getBotonMostrar().setOnAction(evento -> mostrar());
        vista.getBotonBuscar().setOnAction(evento -> buscar());
        vista.getBotonRetirar().setOnAction(evento -> retirar());
        vista.getBotonGuardar().setOnAction(evento -> guardar());
    }

    // Permite elegir un archivo, carga sus registros y muestra el resultado.
    private void cargar() {
        // Abre el selector en la carpeta de ejecución y filtra archivos .txt.
        FileChooser selector = new FileChooser();
        selector.setTitle("Seleccionar archivo de vehículos");
        selector.setInitialDirectory(new File(System.getProperty("user.dir")));
        selector.getExtensionFilters().add(new FileChooser.ExtensionFilter("Texto", "*.txt"));

        File archivo = selector.showOpenDialog(ventana);
        if (archivo == null) {
            return; // El usuario canceló.
        }
        try {
            // El modelo lee el archivo y regresa los errores encontrados.
            List<String> errores = modelo.cargar(archivo.getPath());
            String reporte = errores.isEmpty() ? "Sin errores de validación."
                    : "Errores de validación:\n" + String.join("\n", errores);
            vista.mostrarMensaje("Carga terminada.\n\n" + listar(modelo) + "\n\n" + reporte);
        } catch (IOException e) {
            // Error de lectura, separado de los errores de validación.
            vista.mostrarMensaje("Error de lectura: no se pudo leer el archivo.\nDetalle: " + e);
        }
    }

    // Muestra todos los vehículos estacionados.
    private void mostrar() {
        vista.mostrarMensaje(listar(modelo));
    }

    // Busca un vehículo por las placas escritas.
    private void buscar() {
        if (vista.getPlacas().isEmpty()) {
            vista.mostrarMensaje("Escribe las placas del vehículo.");
            return;
        }
        Vehiculo vehiculo = modelo.buscar(vista.getPlacas());
        vista.mostrarMensaje(vehiculo == null ? "Vehículo no encontrado."
                : "Vehículo encontrado:\n" + vehiculo);
    }

    // Retira el vehículo con las placas escritas, lo que libera su cajón.
    private void retirar() {
        if (vista.getPlacas().isEmpty()) {
            vista.mostrarMensaje("Escribe las placas del vehículo.");
            return;
        }
        Vehiculo vehiculo = modelo.retirar(vista.getPlacas());
        vista.mostrarMensaje(vehiculo == null ? "Vehículo no encontrado."
                : "Vehículo retirado:\n" + vehiculo);
    }

    // Guarda los vehículos y comprueba que se puedan recuperar.
    private void guardar() {
        try {
            modelo.guardar(ARCHIVO_GUARDADO);

            // Demostración: una instancia nueva recupera lo que se guardó.
            Estacionamiento recuperado = new Estacionamiento();
            List<String> errores = recuperado.cargar(ARCHIVO_GUARDADO);

            vista.mostrarMensaje("Datos guardados en " + ARCHIVO_GUARDADO
                    + "\n\nRecuperados en una nueva instancia:\n" + listar(recuperado)
                    + (errores.isEmpty() ? "" : "\n" + String.join("\n", errores)));
        } catch (IOException e) {
            vista.mostrarMensaje("Error de lectura/escritura con " + ARCHIVO_GUARDADO
                    + "\nDetalle: " + e);
        }
    }

    // Une con un stream la descripción de cada vehículo.
    private String listar(Estacionamiento estacionamiento) {
        List<Vehiculo> lista = estacionamiento.getVehiculos();
        // Mensaje especial cuando no hay vehículos.
        if (lista.isEmpty()) {
            return "No hay vehículos en el estacionamiento.";
        }
        // map convierte cada vehículo en texto y joining los une por líneas.
        return lista.stream()
                .map(Vehiculo::toString)
                .collect(Collectors.joining("\n"));
    }
}
