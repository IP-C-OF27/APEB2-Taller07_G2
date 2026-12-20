import java.util.Scanner;
/**
 * Ejercicio 05: "Dados los siguientes arreglos
double[] promedios = {10, 10, 9.1, 7, 6.1, 4, 8};
String[] estudiantes = {"Kimberly Gonzalez", "Mark Hogan", "Teresa Martinez", 
* "Julia Johnson", "Mark Cook", "Jennifer Manning", "Juan Vasquez"};
Genere los datos para el arreglo
String[] promediosCualitativos = new String[7];
Promedio Regular son todas las notas >=0 y <= 5.9
Promedio Bueno son todas las notas >=6 y <=8.9
Promedio Sobresaliente son todas las notas >=9 y <=10
Finalmente presentar un reporte como el que sigue:
Kimberly Gonzalez promedio: 10,00 promedio cualitativo ?
Mark Hogan promedio: 10,00 promedio cualitativo ?
Teresa Martinez promedio: 9,10 promedio cualitativo ?
Julia Johnson promedio: 7,00 promedio cualitativo ?
Mark Cook promedio: 6,10 promedio cualitativo ?
Jennifer Manning promedio: 4,00 promedio cualitativo ?
Juan Vasquez promedio: 8,00 promedio cualitativo ? "
 * @author José y Paula 
 * @version 1.0
 */
public class Ejercicio05_ReportePromedios {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int cont;
        String estado="", result="";
        double[] promedios = {10, 10, 9.1, 7, 6.1, 4, 8};
        String[] estudiantes = {"Kimberly Gonzalez", "Mark Hogan", "Teresa "
                + "Martinez", "Julia Johnson", "Mark Cook", "Jennifer Manning", 
                "Juan Vasquez"};
        String[] promediosCualitativos = new String[7];
        for (cont = 0; cont < 7; cont++) {
            if (promedios[cont] >= 0 && promedios[cont] <= 5.9) 
                estado = "REGULAR";
            else 
                if (promedios[cont] >=6 && promedios[cont] <= 8.9)
                    estado = "BUENO";
                else 
                        estado= "SOBRESALIENTE";  
            promediosCualitativos[cont] = estado;
            result += (cont+1) + ". \t" + estudiantes[cont] + "\t\t Promedio: " 
                    + promedios[cont] + "\t\t Promedio cualitativo: " + 
                    promediosCualitativos[cont] + "\n";
        }
        System.out.println(result);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
0. 	Kimberly Gonzalez	 Promedio: 10.0		 Promedio cualitativo: SOBRESALIENTE
1. 	Mark Hogan		 Promedio: 10.0		 Promedio cualitativo: SOBRESALIENTE
2. 	Teresa Martinez		 Promedio: 9.1		 Promedio cualitativo: SOBRESALIENTE
3. 	Julia Johnson		 Promedio: 7.0		 Promedio cualitativo: BUENO
4. 	Mark Cook		 Promedio: 6.1		 Promedio cualitativo: BUENO
5. 	Jennifer Manning         Promedio: 4.0		 Promedio cualitativo: REGULAR
6. 	Juan Vasquez		 Promedio: 8.0		 Promedio cualitativo: BUENO
BUILD SUCCESSFUL (total time: 0 seconds)
 */