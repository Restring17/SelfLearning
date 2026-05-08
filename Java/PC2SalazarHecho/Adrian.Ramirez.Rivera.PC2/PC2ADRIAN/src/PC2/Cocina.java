package PC2;

/**
 *
 * @author ADRIAN JOSE FELIX RAMIREZ RIVERA
 */
public class Cocina extends Electrodomestico {
    private int hornillas;
    public Cocina(int hornillas) {
        this.hornillas=hornillas;
    }

    public Cocina() {
    }
    
    public int getHornillas() {
        return hornillas;
    }

    public void setHornillas(int hornillas) {
        this.hornillas = hornillas;
    }
    
    @Override
    public void gestionarSystemControl() {
        System.out.println("Gestionando Sistema de Control: "+getSystemControl());
    }

    @Override
    public void gestionarClaseEficienciaEnergia() {
        System.out.println("Gestionando la clase de Eficiencia Energetica: "+getClaseEficienciaEnergia());
    }
    @Override
    public void reportarInfo() {
        super.reportarInfo();
        System.out.println("Hornillas: " + hornillas);
    }

    @Override
    public void reservar() {
        System.out.println("Se ha reservado una cocina");
    }

    @Override
    public void almacenar() {
        System.out.println("Se ha almecenado una cocina");
    }
}
