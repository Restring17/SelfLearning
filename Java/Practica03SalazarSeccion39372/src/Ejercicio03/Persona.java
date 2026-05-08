package Ejercicio03;
/**
 *
 * @author Adrian Ramirez, Johann Camiloaga, Angelo Cortez, Luis Zambrano,Samuel Martinez
 */
public class Persona {
    
    private String nombre;
    private String genero;
    private int nroDNI;

    public Persona() {
    }
    
    public Persona(String nombre, String genero, int nroDNI) {
        this.nombre = nombre;
        this.genero = genero;
        this.nroDNI = nroDNI;
    }
    
    public String getNombre() {
        return nombre;
    }


    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getNroDNI() {
        return nroDNI;
    }

    public void setNroDNI(int nroDNI) {
        this.nroDNI = nroDNI;
    }
    
}
