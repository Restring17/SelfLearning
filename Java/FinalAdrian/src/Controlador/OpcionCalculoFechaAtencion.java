package Controlador;

import Modelo.ModeloBusqueda;
import Vista.VistaBusqueda;
import java.io.IOException;
import java.util.Map;

public class OpcionCalculoFechaAtencion {
    private final ModeloBusqueda busqueda;
    private final VistaBusqueda vista;

    public OpcionCalculoFechaAtencion(ModeloBusqueda busqueda, VistaBusqueda vista) {
        this.busqueda = busqueda;
        this.vista = vista;
    }

    public void ejecutar() throws IOException {
        Map<String, String> fechasAtencion = busqueda.calcularFechaAtencion();
        vista.mostrarFechasAtencion(fechasAtencion);
    }
}