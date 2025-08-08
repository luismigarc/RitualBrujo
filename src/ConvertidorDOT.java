import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class ConvertidorDOT {
    public static void convertirYMostrar(String rutaDot, String rutaImagen) {
        // Comando para generar imagen PNG usando GraphViz (requiere que 'dot' esté en el PATH)
        ProcessBuilder pb = new ProcessBuilder("dot", "-Tpng", rutaDot, "-o", rutaImagen);

        try {
            pb.start().waitFor(); // Espera a que se genere el archivo
            System.out.println("Imagen generada: " + rutaImagen);

            // Abre automáticamente la imagen PNG con el visor predeterminado
            File imagen = new File(rutaImagen);
            if (imagen.exists()) {
                Desktop.getDesktop().open(imagen); // Abre el archivo con el visor predeterminado
            } else {
                System.out.println("La imagen no se encontró.");
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
