package Ejercicio01;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Adrian Ramirez, Johann Camiloaga, Angelo Cortez, Luis Zambrano,Samuel Martinez
 */

public class ModeloNotas implements Operaciones{
    
    //ATRIBUTO
    private List<Double> notas;

    //CONSTRUCTOR
    public ModeloNotas() {
        this.notas = new ArrayList<>();
    }

    //CONSTRUCTOR PARAMETRIZADO
    public ModeloNotas(List<Double> notas) {
        this.notas = notas;
    }

    //SETTER
    public void setNotas(List<Double> notas) {
        this.notas = notas;
    }
    
    //GET
    public List<Double> getNotas() {
        return notas;
    }

    //GET
    public double GetNota(int id){
        return notas.get(id);
    }

    //METODO
    public void agregarNota(double nota){
        notas.add(nota);
    }
    
    //METODO
    public int Tamaño(){
        return notas.size();
    }
    
    //METODO
    public void limpiarNotas() {
        notas.clear();
    }
    
    //METODO
    @Override
    public  double calcularPromedio(){
        if (notas.isEmpty()) {
            return 0;
        }
        double suma=0;
        for (double nota: notas) {
            suma+= nota;
        }
        return suma/notas.size();
    }
    
    //METODO
    @Override
    public double obtenerNotaMayor(){
        if (notas.isEmpty()) {
            return 0;
        }
        double mayor = notas.get(0);
        for (double nota:notas) {
            if (nota>mayor) {
                mayor=nota;
            }
        }
        return mayor;
    }
    
    //METODO
    @Override
    public double obtenerNotaMenor(){
        if (notas.isEmpty()) {
            return 0;
        }
        double menor = notas.get(0);
        for (double nota:notas) {
            if (nota<menor) {
                menor=nota;
            }
        }
        return menor;
    }
    
    //METODO
    @Override
    public int contarAprobados(double umbral){
        int aprobados =0;
        for (double nota: notas) {
            if (nota>=umbral) {
                aprobados++;
            }
        }
        return aprobados;
    }
    
    //METODO
    @Override
    public int contarDesaprobados(double umbral) {
        int desaprobados = 0;
        for (double nota : notas) {
            if (nota < umbral) {
                desaprobados++;
            }
        }
        return desaprobados;
    }

}
