import java.util.Scanner;
/**
 * Ejercicio 02: "Escriba un programa que permita presentar la siguiente serie:"
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos
 *
 * @author Sofia, Felipe
 * @version 1.0
 */
public class Ejercicio02_fibonaccis_primos {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int a = 0, b = 1, fib, cantP = 1, sec = 2, lim = 10;
        boolean esPrimo = true;
        fib = a + b;
        while (cantP <= lim) {
            for (int i = 2; i < sec; i++) {
                if (sec % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo == true) {
                fib = a + b;
                a = b;
                b = fib;
                System.out.print(fib + "/" + sec + ", ");
                cantP++;
            }
            sec++;
            esPrimo = true;
        }
        System.out.print(b + "/" + sec + ", ");
        fib = a + b;
        a = b;
        b = fib;
    }
}
/***
 * EVIDENCIA DEL RUN:
 run:
1/2, 2/3, 3/5, 5/7, 8/11, 13/13, 21/17, 34/19, 55/23, 89/29, 89/30,
* BUILD SUCCESSFUL (total time: 0 seconds)
 */
