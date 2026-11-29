# Estacionamiento (JavaFX, MVC)

Requisitos: JDK 17 o superior, VS Code con "Extension Pack for Java" e internet la primera vez (para descargar JavaFX).

1. Descomprime y abre en VS Code la carpeta `Estacionamiento` (la que contiene `pom.xml`).
2. Espera a que termine de importar el proyecto Maven.
3. Abre `src/main/java/estacionamiento/Main.java` y presiona **Run**.

Con Maven instalado también puedes usar: `mvn clean javafx:run`

Para probar: Cargar archivo y elige `vehiculos.txt` (incluye registros incorrectos a propósito).
`vehiculos_guardados.txt` se crea en la carpeta desde la que se ejecuta el programa.

Formato: `TIPO;PLACAS;MARCA;MODELO;CAJON`
