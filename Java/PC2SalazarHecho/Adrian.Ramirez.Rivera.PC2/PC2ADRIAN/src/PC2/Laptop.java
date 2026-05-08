package PC2;

/**
 *
 * @author ADRIAN JOSE FELIX RAMIREZ RIVERA
 */
public class Laptop extends Ordenador{
    private String resolucion;
    private String tiempoBateria;
    public Laptop(String resolucion,String tiempoBateria) {
        this.resolucion=resolucion;
        this.tiempoBateria=tiempoBateria;
    }

    Laptop() {
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public String getTiempoBateria() {
        return tiempoBateria;
    }

    public void setTiempoBateria(String tiempoBateria) {
        this.tiempoBateria = tiempoBateria;
    }
    
    @Override
    public void gestionarCPU() {
        System.out.println("Gestionando CPU: " + getCPU());
    }

    @Override
    public void gestionarRAM() {
        System.out.println("Gestionando memoria RAM: " + getMemoriaRam());
    }
    @Override
    public void gestionarAlmacenamiento() {
        System.out.println("Gestionando Almacenamiento: "+ getAlmacenamiento());
    }
    @Override
    public void reportarInfo() {
        super.reportarInfo();
        System.out.println("Resolucion: " + resolucion);
        System.out.println("Tiempo Bateria: "+tiempoBateria);
    }

    @Override
    public void reservar() {
        System.out.println("Se ha reservado una laptop");
    }

    @Override
    public void almacenar() {
        System.out.println("Se ha almacenado una laptop");
    }

    @Override
    public void gestionarGPU() {
        System.out.println("Gestionando GPU: "+getGPU());
    }

    @Override
    public void gestionarFuente() {
        System.out.println("Gestionando Fuente: "+getFuente());
    }

    
}
