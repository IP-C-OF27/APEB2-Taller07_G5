import java.util.Scanner;
import java.util.Arrays;
/**
 * Ejercicio 03: "Genera una aplicación que permite ingresar valores a un
 * arreglo de cadenas. El arreglo almacena el número de elementos que el usuario
 * lo disponga. Se puede plantear el escenario que se ingresan nombres de marcas
 * de vehículos.
 *
 * Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe
 * permitir ingresar ese número de elementos.
 *
 * Considere las siguientes excepciones, no se contabilizan dentro del número de
 * elementos, marcas que comiencen con las letras A, C, T. :
 *
 * @author NombreAutor Sofia, Felipe
 * @version 1.0
 */
public class Ejercicio03_arreglomarcas {

    public static void main(String[] args) {
        int tamanio = 0;
        String marca;
        Scanner tcl = new Scanner(System.in);
        System.out.println("Dame tamaño: ");
        tamanio = tcl.nextInt();
        String marcas[] = new String[tamanio];
        for (int i = 0; i < marcas.length; i++) {
            while (true) {
                System.out.println("Deme marca: ");
                marca = tcl.next();
                char inicial = marca.toUpperCase().charAt(0);
                if (inicial != 'A' && inicial != 'C' && inicial != 'T') {
                    break;
                } else {
                    System.out.println("Error marca");
                }
            }
            marcas[i] = marca;
        }
        System.out.println("INGRESOS EXITOSOS LAS MARCAS INGRESADAS SON:/n"
                + Arrays.toString(marcas));
        /*for (String marca1 : marcas) {
            System.out.println(marca1);

        }*/

    }
}
/**
 * *
 * EVIDENCIA DEL RUN: run: Dame tama�o: 3 Deme marca: bmw Deme marca: FERRARI
 * Deme marca: TOYOTA INGRESOS EXITOSOS LAS MARCAS INGRESADAS SON:/n[bmw,
 * FERRARI, TOYOTA] BUILD SUCCESSFUL (total time: 31 seconds)
 */
