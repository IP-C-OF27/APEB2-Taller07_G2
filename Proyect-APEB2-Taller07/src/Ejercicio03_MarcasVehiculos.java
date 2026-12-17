import java.util.Arrays;
import java.util.Scanner;
/**
* Ejercicio 03: "Genera una aplicación que permita ingresar valores a un arreglo 
de cadenas. El arreglo almacena el número de elementos que el usuario lo disponga. 
* Se puede plantear el escenario que se ingresen nombres de marcas de vehículos.
Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe permitir 
* ingresar ese número de elementos.
Considerar las siguientes excepciones, no se contabilizan dentro del número de 
* elementos, marcas que empiecen con las letras A, C, T"
 * @author José, Paula 
 * @version 1.0
 */
public class Ejercicio03_MarcasVehiculos {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tamanio=0;
        String marca;
        System.out.print("Deme el limite: ");
        tamanio= tcl.nextInt();
        String marcas[] = new String [tamanio];
        for (int i = 0; i < marcas.length; i++) {
            while (true){
                System.out.print("Ingrese la marca: ");
                marca=tcl.next();
                char ini = marca.charAt(0);
                if (ini != 'A' && ini!= 'C' && ini!= 'T')
                    break;
                else 
                    System.out.println("ERROR en la marca");   
            }
            marcas [i] = marca;
        }
        System.out.println("Ingreso EXITOSO, Las marcas ingresadas son: \n" + 
                Arrays.toString(marcas));       
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Deme el limite: 3
Ingrese la marca: Chevroleth
ERROR en la marca
Ingrese la marca: Toyota
ERROR en la marca
Ingrese la marca: Ford
Ingrese la marca: Kia
Ingrese la marca: Chevroleth
ERROR en la marca
Ingrese la marca: Hyundai
Ingreso EXITOSO, Las marcas ingresadas son: 
[Ford, Kia, Hyundai]
BUILD SUCCESSFUL (total time: 26 seconds)
 */