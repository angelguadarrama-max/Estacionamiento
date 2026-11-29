package estacionamiento;

import estacionamiento.controlador.EstacionamientoControlador;
import estacionamiento.modelo.Estacionamiento;
import estacionamiento.vista.EstacionamientoVista;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Crea el modelo, la vista y el controlador, y muestra la única ventana.
public class App extends Application {
    // JavaFX llama a este método al iniciar y le entrega la ventana principal.
    @Override
    public void start(Stage ventana) {
        // Modelo: datos y reglas del estacionamiento.
        Estacionamiento modelo = new Estacionamiento();
        // Vista: controles que ve el usuario.
        EstacionamientoVista vista = new EstacionamientoVista();
        // El controlador conecta los botones de la vista con el modelo.
        new EstacionamientoControlador(modelo, vista, ventana);

        // Configura el título y el tamaño (700 x 500), y muestra la ventana.
        ventana.setTitle("Administración del estacionamiento");
        ventana.setScene(new Scene(vista.getRaiz(), 700, 500));
        ventana.show();
    }
}
