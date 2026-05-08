package Controlador;

import java.io.IOException;
import Modelo.ModeloBusqueda;
import Vista.VistaBusqueda;

/**
 *
 * @author SERGIO
 */
public class ControladorBusqueda {
    private final ModeloBusqueda modelo;
    private final VistaBusqueda vista;
    private final OpcionInformacionPaciente opcionInformacionPaciente;
    private final OpcionDiagnosticosPorSexo opcionDiagnosticosPorSexo;
    private final OpcionCalculoFechaAtencion opcionCalculoFechaAtencion;

    public ControladorBusqueda(String archivoUbi) throws IOException {
        modelo = new ModeloBusqueda(archivoUbi);
        vista = new VistaBusqueda();
        opcionInformacionPaciente = new OpcionInformacionPaciente(modelo, vista);
        opcionDiagnosticosPorSexo = new OpcionDiagnosticosPorSexo(modelo, vista);
        opcionCalculoFechaAtencion = new OpcionCalculoFechaAtencion(modelo, vista);
    }
       public void menuPrincipal() throws IOException {
        boolean continuar = true;
        while (continuar) {
            vista.mostrarMenu();
            int opcion = vista.pedirOpcion();
            switch (opcion) {
                case 1 -> opcionInformacionPaciente.ejecutar();
                case 2 -> opcionDiagnosticosPorSexo.ejecutar();
                case 3 -> opcionCalculoFechaAtencion.ejecutar();
                case 5 -> continuar = false;
                default -> vista.mostrarMensaje("Opcion no valida. Intente nuevamente.");
            }
        }
    }
}
