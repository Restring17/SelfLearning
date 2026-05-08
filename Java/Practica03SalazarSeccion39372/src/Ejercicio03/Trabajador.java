package Ejercicio03;
/**
 *
 * @author Adrian Ramirez, Johann Camiloaga, Angelo Cortez, Luis Zambrano,Samuel Martinez
 */
public class Trabajador extends Persona implements ITrabajador {
    
    private String funciones;
    private double sueldoAsignado;
    private CarnetEmpleado carnet;

    public Trabajador() {}

    public Trabajador(String nombre,String genero,int nroDNI,String funciones,double sueldoAsignado) {
        super(nombre, genero, nroDNI);
        this.funciones = funciones;
        this.sueldoAsignado = sueldoAsignado;
    }
    
    public String getFunciones() {
        return funciones;
    }

    public void setFunciones(String funciones) {
        this.funciones = funciones;
    }

    public double getSueldoAsignado() {
        return sueldoAsignado;
    }

    public void setSueldoAsignado(double sueldoAsignado) {
        this.sueldoAsignado = sueldoAsignado;
    }

    public CarnetEmpleado getCarnet() {
        return carnet;
    }

    public void setCarnet(CarnetEmpleado carnet) {
        this.carnet = carnet;
    }
    
    public String reporte(){
        String mensaje =    "Funciones: " + funciones +
                            "Sueldo Asignado: " + sueldoAsignado;
        
        return mensaje;
    }

    @Override
    public void reporteComputadoras() {}

    @Override
    public String reporteUsuario() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
