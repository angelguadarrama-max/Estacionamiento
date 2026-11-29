package estacionamiento.modelo;

// Motocicleta: hereda de Vehiculo y tiene una tarifa fija de $15.
public class Motocicleta extends Vehiculo {
    // super envía los datos al constructor de Vehiculo.
    public Motocicleta(String placas, String marca, String modelo, int cajon) {
        super(placas, marca, modelo, cajon);
    }

    // Tarifa fija de la motocicleta.
    @Override
    public double calcularTarifa() {
        return 15;
    }

    // Texto que identifica el tipo en pantalla y en el archivo.
    @Override
    public String getTipo() {
        return "Motocicleta";
    }
}
