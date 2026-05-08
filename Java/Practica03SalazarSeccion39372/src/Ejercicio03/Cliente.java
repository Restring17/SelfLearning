package Ejercicio03;
/**
 *
 * @author Adrian Ramirez, Johann Camiloaga, Angelo Cortez, Luis Zambrano,Samuel Martinez
 */
public class Cliente extends Persona{
    
    private String codigo_cliente;
    private String correo;

    public Cliente() {
    }

    public Cliente(String nombre,String genero,int nroDNI,String codigo_cliente,String correo) {
        super(nombre, genero, nroDNI);
        this.codigo_cliente = codigo_cliente;
        this.correo = correo;
    }
    
    public String getCodigo_cliente() {
        return codigo_cliente;
    }

    public void setCodigo_cliente(String codigo_cliente) {
        this.codigo_cliente = codigo_cliente;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    
    
}
