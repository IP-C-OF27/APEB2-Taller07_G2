
import java.util.Scanner;

/**
 * Ejercicio 01: "Escriba un programa que permita presentar la siguiente serie:
 *
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos "
 *
 * @author Paula, Jose
 * @version 1.0
 */
public class Ejercicio02_FibonacciPrimo {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int a = 0, b = 1, fib, lim = 10, cantP = 0, sec = 2;
        boolean esPrimo = true;
        fib = a + b;
        while (cantP < lim) {
            for (int j = 2; j < sec; j++) {
                if (sec % j == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo == true) {
                System.out.print(fib + "/" + sec + ",");
                cantP++;
                fib = a + b;
                a = b;
                b = fib;
            }
            sec++;
            esPrimo = true;
        }
        System.out.println("");
    }
}

/**
 * *
 * EVIDENCIA DEL RUN: Pegue aquí la evidencia de la ejecución del .java
 */
