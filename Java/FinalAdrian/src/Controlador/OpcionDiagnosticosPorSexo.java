package Controlador;

import Modelo.ModeloBusqueda;
import Vista.VistaBusqueda;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.apache.poi.ss.usermodel.Row;

public class OpcionDiagnosticosPorSexo {
    private final ModeloBusqueda busqueda;
    private final VistaBusqueda vista;

    public OpcionDiagnosticosPorSexo(ModeloBusqueda busqueda, VistaBusqueda vista) {
        this.busqueda = busqueda;
        this.vista = vista;
    }

    public void ejecutar() throws IOException {
        boolean continuar = true;
        while (continuar) {
            vista.mostrarSubMenuDiagnosticos();
            int opcion = vista.pedirOpcionSubMenu();
            switch (opcion) {
                case 1 -> {
                    Map<String, List<Row>> diagnosticosPorSexo = busqueda.organizarDiagnosticosPorSexo();
                    vista.mostrarDiagnosticosPorSexo(diagnosticosPorSexo);
                     String respuesta = vista.pedirRespuestaExportacion();
                    if (respuesta.equalsIgnoreCase("s")) {
                        busqueda.exportarDiagnosticosPorSexo(diagnosticosPorSexo, "diagnosticos_por_sexoLista.dat");
                        vista.mostrarMensaje("Diagnosticos exportados a diagnosticos_por_sexoLista.dat");
                    }
                }
                case 2 -> {
                    Map<String, String> diagnosticoMasComun = busqueda.obtenerDiagnosticoMasComunPorSexo();
                    vista.mostrarDiagnosticoMasComun(diagnosticoMasComun);
                    String respuesta = vista.pedirRespuestaExportacion();
                    if (respuesta.equalsIgnoreCase("s")) {
                       vista.exportarDiagnosticosPorSexoADat(diagnosticoMasComun);
                    }
                }
                case 3 -> continuar = false;
                default -> vista.mostrarMensaje("Opcion no valida. Intente nuevamente.");
            }
        }
    }
}
