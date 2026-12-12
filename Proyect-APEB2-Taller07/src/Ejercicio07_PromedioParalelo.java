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
        int cont, posMayor = 0, posMenor = 0;
        double promCurso=0; 
        String[] estudiantes = {"Laura", "Maria", "Carlos", "Paula", "Luis", "Sofia", "Miguel",
            "Jose", "Pedro", "Carmen", "Diego", "Isabel", "Rocky", "Lucia", "Fernando", "Elena",
            "Ricardo", "Mateo", "Andres", "Valeria", "Javier", "Camila", "Daniel", "Gabriela"};
        double[] promedios = {7.85, 8.45, 5.90, 9.35, 7.15, 8.70, 6.40, 9.50, 5.55, 8.10, 7.30,
            9.05, 6.95, 8.60, 5.75, 7.50, 6.25, 8.90, 7.00, 8.25, 6.60, 8.00, 7.70, 8.15}; 
        double notaMayor = promedios[0], notaMenor = promedios[0];
        System.out.println("Estadisticas Paralelo 'C' - PRIMER CICLO");
        for (cont=0; cont <24; cont ++){
            promCurso += promedios[cont];
        }
        promCurso = promCurso / 24;
        System.out.printf("El promedio del paralelo 'C' es: %.2f%n", promCurso);  
        System.out.println("\nEstudiantes con nota por encima del promedio:");
        for (cont = 0; cont < 24; cont++) {
            if (promedios[cont] > promCurso) {
                System.out.printf("%s\t Nota: %.2f%n", estudiantes[cont], promedios[cont]);
            }
        }
        System.out.println("\nEstudiantes con nota por debajo del promedio:");
        for (cont = 0; cont < 24; cont++) {
            if (promedios[cont] < promCurso) {
                System.out.printf("%s\t Nota: %.2f%n", estudiantes[cont], promedios[cont]);
            }
        }
        for (cont = 0; cont < 24; cont++) {
            if (promedios[cont] > notaMayor) {
                notaMayor = promedios[cont];
                posMayor = cont;
            }
        }
        System.out.println("\nEl estudiante con la mejor calificacion es: \n"+ estudiantes[posMayor] + "\t Nota: " + notaMayor);
        for (cont = 0; cont < 24; cont++) {
            if (promedios[cont] < notaMenor) {
                notaMenor = promedios[cont];
                posMenor = cont;
            }
        }
        System.out.println("\nEl estudiante con la calificación mas baja es: \n"+ estudiantes[posMenor] + "\t Nota: " + notaMenor);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Estadisticas Paralelo 'C' - PRIMER CICLO
El promedio del paralelo 'C' es: 7,62

Estudiantes con nota por encima del promedio:
Laura	 Nota: 7,85
Maria	 Nota: 8,45
Paula	 Nota: 9,35
Sofia	 Nota: 8,70
Jose	 Nota: 9,50
Carmen	 Nota: 8,10
Isabel	 Nota: 9,05
Lucia	 Nota: 8,60
Mateo	 Nota: 8,90
Valeria	 Nota: 8,25
Camila	 Nota: 8,00
Daniel	 Nota: 7,70
Gabriela Nota: 8,15

Estudiantes con nota por debajo del promedio:
Carlos	 Nota: 5,90
Luis	 Nota: 7,15
Miguel	 Nota: 6,40
Pedro	 Nota: 5,55
Diego	 Nota: 7,30
Rocky	 Nota: 6,95
Fernando Nota: 5,75
Elena	 Nota: 7,50
Ricardo	 Nota: 6,25
Andres	 Nota: 7,00
Javier	 Nota: 6,60

El estudiante con la mejor calificacion es: 
Jose	 Nota: 9.5

El estudiante con la calificación mas baja es: 
Pedro	 Nota: 5.55
BUILD SUCCESSFUL (total time: 0 seconds)
 */