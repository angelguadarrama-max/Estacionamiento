package estacionamiento.modelo;

// Clase abstracta con los datos comunes de cualquier vehículo.
public abstract class Vehiculo {
    // Atributos privados (encapsulamiento). Son final porque no cambian.
    private final String placas;
    private final String marca;
    private final String modelo;
    private final int cajon;

    // Constructor que inicializa los datos comunes.
    public Vehiculo(String placas, String marca, String modelo, int cajon) {
        this.placas = placas;
        this.marca = marca;
        this.modelo = modelo;
        this.cajon = cajon;
    }

    // Métodos de acceso para consultar los atributos.
    public String getPlacas() {
        return placas;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getCajon() {
        return cajon;
    }

    // Cada subclase define su propia tarifa.
    public abstract double calcularTarifa();

    // Nombre del tipo, usado al mostrar y guardar el vehículo.
    public abstract String getTipo();

    // Convierte el vehículo a una línea con el formato del archivo.
    public String aLineaArchivo() {
        return String.join(";", getTipo(), placas, marca, modelo, String.valueOf(cajon));
    }

    @Override
    public String toString() {
        // calcularTarifa() ejecuta la versión del objeto real (polimorfismo).
        return "Cajón " + cajon + " | " + getTipo() + " | Placas: " + placas
                + " | " + marca + " " + modelo + " | Tarifa: $" + calcularTarifa();
    }
}
