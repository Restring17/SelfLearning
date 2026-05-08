package PC2;

/**
 *
 * @author ADRIAN JOSE FELIX RAMIREZ RIVERA
 */
public class Desktop extends Ordenador{
    private String PlacaBase;
    private String conectorVideo;
    private String conectorAudio;

    public Desktop() {
    }

    public Desktop(String PlacaBase,String conectorVideo,String conectorAudio) {
        this.PlacaBase=PlacaBase;
        this.conectorAudio=conectorAudio;
        this.conectorVideo=conectorVideo;
    }

    public String getConectorVideo() {
        return conectorVideo;
    }

    public void setConectorVideo(String conectorVideo) {
        this.conectorVideo = conectorVideo;
    }

    public String getConectorAudio() {
        return conectorAudio;
    }

    public void setConectorAudio(String conectorAudio) {
        this.conectorAudio = conectorAudio;
    }

    public String getPlacaBase() {
        return PlacaBase;
    }

    public void setPlacaBase(String PlacaBase) {
        this.PlacaBase = PlacaBase;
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
        System.out.println("Placa Base: " + PlacaBase);
        System.out.println("Conector de Video: "+conectorVideo);
        System.out.println("Conector de Audio: "+conectorAudio); 
    }

    @Override
    public void reservar() {
        System.out.println("Se ha reservado un desktop");
    }

    @Override
    public void almacenar() {
        System.out.println("Se ha almacenado un desktop");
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
