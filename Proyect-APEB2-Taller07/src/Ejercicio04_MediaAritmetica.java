import java.util.Arrays;
/**
 * Ejercicio 01: "Dado el arreglo; determinar cuantos elementos están arriba de 
 * la media aritmética y cuantos están por debajo de la medía aritmética.
 * int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};"
 * @author Paula, Jose
 * @version 1.0
 */
public class Ejercicio04_MediaAritmetica {
    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int sumatoria = 0 , conteoSup = 0, conteoInf = 0; double media = 0;
        for (int num : arreglo) {
            sumatoria += num;                            
        }
        media =  sumatoria / arreglo.length;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > media)
                conteoSup++;
            else
                conteoInf++;
        }
        System.out.println("Serie: "+Arrays.toString(arreglo));
        System.out.println("Por arriba de la media "+media+" hay: "+conteoSup);
        System.out.println("Por abajo de la media "+media+" hay: "+conteoInf);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run-single:
Serie: [1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21]
Por arriba de la media 9.0 hay: 8
Por abajo de la media 9.0 hay: 5
BUILD SUCCESSFUL (total time: 1 second)
 */