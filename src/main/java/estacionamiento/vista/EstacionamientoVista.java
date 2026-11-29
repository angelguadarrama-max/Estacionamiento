package estacionamiento.vista;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

// Vista: solo construye los controles de la ventana.
public class EstacionamientoVista {
    // Controles de la interfaz: campo de placas, área de resultados y botones.
    private final TextField campoPlacas = new TextField();
    private final TextArea areaResultados = new TextArea();
    private final Button botonCargar = new Button("Cargar archivo");
    private final Button botonMostrar = new Button("Mostrar vehículos");
    private final Button botonBuscar = new Button("Buscar");
    private final Button botonRetirar = new Button("Retirar");
    private final Button botonGuardar = new Button("Guardar archivo");
    private final VBox raiz;

    // Constructor: configura y acomoda los controles.
    public EstacionamientoVista() {
        // Texto de ejemplo y área de resultados de solo lectura.
        campoPlacas.setPromptText("Ejemplo: ABC123");
        areaResultados.setEditable(false);
        // El área de texto ocupa el espacio vertical sobrante.
        VBox.setVgrow(areaResultados, Priority.ALWAYS);

        // HBox acomoda los controles en fila, separados por 10 píxeles.
        HBox filaPlacas = new HBox(10, new Label("Placas:"), campoPlacas, botonBuscar, botonRetirar);
        HBox filaArchivos = new HBox(10, botonCargar, botonMostrar, botonGuardar);

        // VBox coloca las filas y el área de texto una debajo de otra.
        raiz = new VBox(10, filaPlacas, filaArchivos, areaResultados);
        raiz.setPadding(new Insets(15));
    }

    // Entrega el contenedor principal para crear la escena.
    public VBox getRaiz() {
        return raiz;
    }

    // Regresa lo escrito por el usuario, sin espacios a los lados.
    public String getPlacas() {
        return campoPlacas.getText().trim();
    }

    // Reemplaza el contenido del área de resultados.
    public void mostrarMensaje(String mensaje) {
        areaResultados.setText(mensaje);
    }

    // Permiten que el controlador asigne una acción a cada botón.
    public Button getBotonCargar() {
        return botonCargar;
    }

    public Button getBotonMostrar() {
        return botonMostrar;
    }

    public Button getBotonBuscar() {
        return botonBuscar;
    }

    public Button getBotonRetirar() {
        return botonRetirar;
    }

    public Button getBotonGuardar() {
        return botonGuardar;
    }
}
