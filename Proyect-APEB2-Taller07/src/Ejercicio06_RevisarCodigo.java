import java.util.Scanner;
/**
 * Ejercicio 01: "Analice el siguiente código
Scanner entrada = new Scanner(System.in);
String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", 
*"Jennifer", "Alcides"};
String inicial;
boolean bandera = true;
while(bandera){
    System.out.println("Ingrese una letra");
    inicial = entrada.nextLine();
 }
Modifique el ciclo repetitivo para que salga del mismo, cuando el usuario 
* ingrese por teclado una letra que coincida con la primera letra de los 
* "nombres" contenidos en del arreglo estudiantes. Debe usar un ciclo repetitivo 
* para recorrer el arreglo estudiantes, y no quemar de forma constante dichas 
* iniciales, imagine que estudiantes podría contener millón de nombres, por lo 
* que fijar iniciales, es ineficiente.
 * @author Paula, Jose
 * @version 1.0
 */

public class Ejercicio06_RevisarCodigo {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", 
            "Jennifer", "Alcides"};
        String inicial;
        boolean bandera = true;
        while(bandera){
            System.out.print("Ingrese una letra: ");
            inicial = tcl.next();
            for (int contIni = 0; contIni < estudiantes.length && bandera; 
                    contIni++) {
                if (estudiantes[contIni].charAt(0) == inicial.charAt(0)){
                    System.out.println("La inicial coincide con el estudiante "+
                            estudiantes[contIni]);
                    bandera = false;
                    break;
                }
            }
            if (bandera)
                System.out.println("La inicial NO coincide con ningun "
                        + "estudiante");
        }
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run-single:
Ingrese una letra: P
La inicial NO coincide con ningun estudiante
Ingrese una letra: G
La inicial NO coincide con ningun estudiante
Ingrese una letra: S
La inicial NO coincide con ningun estudiante
Ingrese una letra: T
La inicial coincide con el estudiante Teresa
BUILD SUCCESSFUL (total time: 10 seconds)
 */