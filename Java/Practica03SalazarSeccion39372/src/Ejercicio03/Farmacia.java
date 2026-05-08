package Ejercicio03;
/**
 *
 * @author Adrian Ramirez, Johann Camiloaga, Angelo Cortez, Luis Zambrano,Samuel Martinez
 */
public abstract class Farmacia {
    
    private String nombre;
    private String direccion;
    private String distinto;
    private Cliente cliente;
    private Trabajador trabajador;
    
    public Farmacia() {
    }

    public Farmacia(String nombre, String direccion, String distinto, Cliente cliente, Trabajador trabajador) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.distinto = distinto;
        this.cliente = cliente;
        this.trabajador = trabajador;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDistinto() {
        return distinto;
    }

    public void setDistinto(String distinto) {
        this.distinto = distinto;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }
    
}
