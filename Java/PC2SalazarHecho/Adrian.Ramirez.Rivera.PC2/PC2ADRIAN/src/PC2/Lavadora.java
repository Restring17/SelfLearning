package PC2;

/**
 *
 * @author ADRIAN JOSE FELIX RAMIREZ RIVERA
 */
public class Lavadora extends Electrodomestico{
    private int capacidad;
    public Lavadora(int capacidad) {
        this.capacidad=capacidad;
    }

    public Lavadora() {
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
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
        System.out.println("Capacidad: " + capacidad + " Lt");
    }

    @Override
    public void reservar() {
        System.out.println("Se ha reservado una lavadora");
    }

    @Override
    public void almacenar() {
        System.out.println("Se ha almacenado una lavadora");
    }
}
