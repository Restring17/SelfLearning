package Controlador;

/**
 *
 * @author User
 */
import Modelo.ModeloBusqueda;
import org.apache.poi.ss.usermodel.Row;
import Vista.VistaBusqueda;
import java.io.IOException;

public class OpcionInformacionPaciente {
    private final ModeloBusqueda busqueda;
    private final VistaBusqueda vista;

    public OpcionInformacionPaciente(ModeloBusqueda busqueda, VistaBusqueda vista) {
        this.busqueda = busqueda;
        this.vista = vista;
    }

    public void ejecutar() throws IOException {
        boolean continuar = true;
        while (continuar) {
            String nombreBuscar = vista.pedirNombre();
            Row fila = busqueda.buscarNombre(nombreBuscar);
            vista.mostrarResultado(fila);

            // Pregunta si desea seguir con la busqueda
            String respuesta = vista.pedirRespuesta();

            if (respuesta.equalsIgnoreCase("n")) {
                continuar = false;
            }
        }
    }
}