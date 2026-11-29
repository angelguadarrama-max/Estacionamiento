package estacionamiento;

import javafx.application.Application;

// Punto de entrada. Al no heredar de Application, se puede usar el botón Run de VS Code.
public class Main {
    // Inicia JavaFX e indica qué clase construye la ventana.
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }
}
