import java.util.Scanner;
/**
 * Ejercicio 06: "Scanner entrada = new Scanner(System.in); String[] estudiantes
 * = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", "Jennifer", "Alcides"};
 * String inicial; boolean bandera = true; while(bandera){
 * System.out.println("Ingrese una letra"); inicial = entrada.nextLine(); }"
 * Modifique el ciclo repetitivo para que salga del mismo, cuando el usuario
 * ingrese por teclado una letra que coincida con la primera letra de los
 * "nombres" contenidos en el arreglo estudiantes . Debe usar un ciclo
 * repetitivo para recorrer el arreglo estudiantes , y no quemar de forma
 * constante dichos iniciales, imagine que los estudiantes podrían contener
 * millones de nombres,por lo que fijar iniciales, es ineficiente.
 *
 * @author Felipe, Sofia
 * @version 1.0
 */
public class Ejercicio06_Estudiantes_ciclorep {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark",
            "Jennifer", "Alcides"};
        String inicial;
        boolean bandera = true;
        while (bandera) {
            System.out.println("Ingrese una letra");
            inicial = tcl.nextLine();
            for (int i = 0; i < estudiantes.length; i++) {
                if (inicial.charAt(0) == estudiantes[i].charAt(0)) {
                    bandera = false;
                }
            }
        }
    }
}
/**
 * EVIDENCIA DEL RUN:
run:
Ingrese una letra
S
Ingrese una letra
O
Ingrese una letra
F
Ingrese una letra
E
Ingrese una letra
A
BUILD SUCCESSFUL (total time: 4 seconds)
*/
