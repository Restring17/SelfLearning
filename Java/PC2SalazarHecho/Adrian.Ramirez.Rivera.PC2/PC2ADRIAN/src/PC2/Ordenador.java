package PC2;

/**
 *
 * @author ADRIAN JOSE FELIX RAMIREZ RIVERA
 */
public abstract class Ordenador extends Producto {
    private String CPU;
    private String memoriaRam;
    private static String arquitectura="64 bits";
    private static String sistemaOperativo="Windows 11";
    private String Almacenamiento;
    private String GPU;
    private String Fuente;

    public String getGPU() {
        return GPU;
    }

    public void setGPU(String GPU) {
        this.GPU = GPU;
    }

    public String getFuente() {
        return Fuente;
    }

    public void setFuente(String Fuente) {
        this.Fuente = Fuente;
    }

    public String getAlmacenamiento() {
        return Almacenamiento;
    }

    public void setAlmacenamiento(String Almacenamiento) {
        this.Almacenamiento = Almacenamiento;
    }

    public String getCPU() {
        return CPU;
    }

    public void setCPU(String CPU) {
        this.CPU = CPU;
    }

    public String getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(String memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public String getArquitectura() {
        return arquitectura;
    }

    public void setArquitectura(String arquitectura) {
        this.arquitectura = arquitectura;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    public abstract void gestionarCPU();
    public abstract void gestionarRAM();
    public abstract void gestionarAlmacenamiento();
    public abstract void gestionarGPU();
    public abstract void gestionarFuente();
    
    public void ensamblar(){
        System.out.println("Se ensamblo el ordenador");
    }
           
    @Override
    public void encender() {
        System.out.println("El ordenador esta encendido.");
    }

    @Override
    public void apagar() {
        System.out.println("El ordenador esta apagado.");
    }

    @Override
    public void testear() {
        System.out.println("Testeo del ordenador realizado.");
    }
     @Override
    public void reportarInfo() {
        System.out.println("Codigo: " + getCodigo());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Precio: S/ "+getPrecio());
        System.out.println("Stock: "+getStock());
        System.out.println("CPU: " + CPU);
        System.out.println("Memoria RAM: " + memoriaRam);
        System.out.println("Arquitectura: "+arquitectura);
        System.out.println("Sistema Operativo: " + sistemaOperativo);
        System.out.println("Almacenamiento: "+Almacenamiento);
        System.out.println("GPU: "+GPU);
        System.out.println("Fuente: "+Fuente);
    }
}
