package estacionamiento.modelo;

// Automovil: hereda de Vehiculo y tiene una tarifa fija de $30.
public class Automovil extends Vehiculo {
    public Automovil(String placas, String marca, String modelo, int cajon) {
        super(placas, marca, modelo, cajon);
    }

    // Tarifa fija del automóvil.
    @Override
    public double calcularTarifa() {
        return 30;
    }

    // Texto que identifica el tipo en pantalla y en el archivo.
    @Override
    public String getTipo() {
        return "Automovil";
    }
}
