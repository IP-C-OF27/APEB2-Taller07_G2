import java.util.Scanner;
/**
 * Ejercicio 07: "El primer ciclo paralelo C, cuenta con 24 estudiantes, de los
 * cuales al finalizar el ciclo, la Dirección de la carrera de Computación a
 * solicitado las siguientes estadísticas en función a los promedios obtenidos
 * del ciclo por estudiantes (use 1 arreglo, no matrices, y para el promedio por
 * estudiante, no ingrese el valor, si se debe autogenerar).
Promedio del ciclo, del paralelo C.
Listado de estudiantes con su nota por encima del promedio.
Listado de estudiantes con su nota por debajo del promedio.
Estudiante con la mejor calificación.
Estudiante con la calificación mas baja.
 * @author José y Paula
 * @version 1.0
 */
public class Ejercicio07_PromedioParalelo {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int cantEsts=24, arribaprom=0, abajoprom=0, posMayor=1, posPeor=1;
        double promGeneral=0;
        double promediosEsts[]= new double [cantEsts]; 
        for (int i = 0; i < cantEsts; i++) {
            promediosEsts[i] = Math.random() * 10;
            promGeneral+=promediosEsts[i]/cantEsts;
        }
        double notaMayor = promediosEsts[0], notaMenor = promediosEsts[0];
        System.out.println("ESTADISTICAS - PARALELO C");
        System.out.printf("PROMEDIO GENERAL DEL PARALELO: %.2f%n" , promGeneral);
        System.out.printf("%nESTUDIANTES POR ARRIBA DEL PROMEDIO GENERAL: %.2f%n" , promGeneral);
        for (int i = 0; i < promediosEsts.length; i++) {
            if (promediosEsts[i]>promGeneral){
                System.out.printf("Estudiante (%d): \tNota: %.2f\n", (i + 1), promediosEsts[i]);
                arribaprom++;
            }
        }
        System.out.println("Hay en total " + arribaprom + " estudiantes por arriba del promedio");
        System.out.printf("%nESTUDIANTES POR ABAJO DEL PROMEDIO GENERAL: %.2f%n" , promGeneral);
        for (int i = 0; i < promediosEsts.length; i++) {
            if (promediosEsts[i]<promGeneral){
                System.out.printf("Estudiante (%d): \tNota: %.2f\n", (i + 1), promediosEsts[i]);
                abajoprom++;
            }
        }
        System.out.println("Hay en total " + abajoprom + " estudiantes por abajo del promedio");
        for (int i = 0; i < promediosEsts.length; i++) {
            if (promediosEsts [i]> notaMayor) {
                notaMayor = promediosEsts[i];
                posMayor = i+1;
            }
            if (promediosEsts[i] < notaMenor) {
                notaMenor = promediosEsts[i];
                posPeor = i+1;
            }
        }
        System.out.printf("%nEl estudiante (%d) tiene el mejor promedio \t Nota: %.2f%n", posMayor, notaMayor);
        System.out.printf("El estudiante (%d) tiene el peor promedio \t Nota: %.2f%n", posPeor, notaMenor);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
ESTADISTICAS - PARALELO C
PROMEDIO GENERAL DEL PARALELO: 4,33

ESTUDIANTES POR ARRIBA DEL PROMEDIO GENERAL: 4,33
Estudiante (8): 	Nota: 8,63
Estudiante (9): 	Nota: 6,87
Estudiante (11): 	Nota: 8,74
Estudiante (14): 	Nota: 6,03
Estudiante (15): 	Nota: 5,95
Estudiante (16): 	Nota: 8,80
Estudiante (17): 	Nota: 5,52
Estudiante (20): 	Nota: 9,23
Estudiante (23): 	Nota: 7,77
Estudiante (24): 	Nota: 9,54
Hay en total 10 estudiantes por arriba del promedio

ESTUDIANTES POR ABAJO DEL PROMEDIO GENERAL: 4,33
Estudiante (1): 	Nota: 2,89
Estudiante (2): 	Nota: 1,52
Estudiante (3): 	Nota: 2,27
Estudiante (4): 	Nota: 0,14
Estudiante (5): 	Nota: 0,27
Estudiante (6): 	Nota: 1,88
Estudiante (7): 	Nota: 3,66
Estudiante (10): 	Nota: 2,76
Estudiante (12): 	Nota: 0,79
Estudiante (13): 	Nota: 2,97
Estudiante (18): 	Nota: 0,46
Estudiante (19): 	Nota: 1,66
Estudiante (21): 	Nota: 3,00
Estudiante (22): 	Nota: 2,65
Hay en total 14 estudiantes por abajo del promedio

El estudiante (24) tiene el mejor promedio 	 Nota: 9,54
El estudiante (4) tiene el peor promedio 	 Nota: 0,14
BUILD SUCCESSFUL (total time: 0 seconds)
 */