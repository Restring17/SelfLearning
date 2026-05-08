package Ejercicio01;
/**
 *
 * @author Adrian Ramirez, Johann Camiloaga, Angelo Cortez, Luis Zambrano,Samuel Martinez
 */

public interface Operaciones {
    
    //METODOS ABSTRACTOS
    public  double calcularPromedio();
    public double obtenerNotaMayor();
    public double obtenerNotaMenor();
    public int contarAprobados(double umbral);
    public int contarDesaprobados(double umbral);
}
