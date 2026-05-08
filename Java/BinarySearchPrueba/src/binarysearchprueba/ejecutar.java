package binarysearchprueba;
import Controlador.BusquedaBinaria;
/**
 *
 * @author Restring
 */
public class ejecutar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] listaNumero= {1,2,5,7,9,11,15,17,22,31,41,44,100};
        int posicion=BusquedaBinaria.BuscarElemento(listaNumero,100);
        System.out.println(posicion);
    }
}
