package Controlador;

/**
 *
 * @author Restring
 */
public class BusquedaBinaria {  
    /**
 * Realiza una búsqueda binaria en un arreglo ordenado.
 * @param array Arreglo ordenado de elementos.
 * @param element Elemento a buscar.
 * @return Índice del elemento si se encuentra, -1 si no.
 */

    public static int BuscarElemento(int[] array,int element){
        int MinIndice=0;
        int MaxIndice=array.length-1;
        int basicElemento;
        while (MinIndice<=MaxIndice) {            
            final int medio=(MinIndice+MaxIndice)/2;
            basicElemento=array[medio];
            
            if (basicElemento<element) {
                MinIndice=medio+1;
            }else if(basicElemento>element){
                MaxIndice=medio-1;
            }else{
                return medio;
            }
        }
        
        return -1;
        
    }
}
