import java.util.Arrays;
import java.util.Random;
/**
 * Ejercicio 07: "El primer ciclo paralelo C, cuenta con 24 estudiantes,
 * de los cuales al finalizar el ciclo,
 * la Dirección de la carrera de Computación a solicitado las siguientes
 * estadísticas en función a los promedios
 * obtenidos del ciclo por estudiantes (use 1 arreglo, no matrices, y para
 * el promedio por estudiante, no ingrese
 * el valor, si se debe autogenerar).
 *
 * Promedio del ciclo, del paralelo C.
 * Listado de estudiantes con su nota por encima del promedio.
 * Listado de estudiantes con su nota por debajo del promedio.
 * Estudiante con la mejor calificación.
 * Estudiante con la calificación mas baja."
 *
 * @author Felipe, Sofia
 * @version 1.0
 */

public class Ejercicio07_estadisticas_fun_prom {
    public static void main(String[] args) {
        Random rand = new Random ();
        double estadfuncionprom [] = new double [24];
        double promedCiclo = 0;
        int califMax = 0, califMin = 0;
        
        for (int i = 0; i < estadfuncionprom.length; i++) {
            estadfuncionprom[i] = rand.nextInt(1001) / 100.0; 
            promedCiclo += estadfuncionprom[i];
        }
        promedCiclo /= estadfuncionprom.length;
        
        System.out.printf("Promedios de estudiantes: %s\n\nPromedio del ciclo:"
                + " %.2f\n", Arrays.toString(estadfuncionprom), promedCiclo);
        
        System.out.println("\nEstudiantes con nota por encima del promedio: ");
        for (int i = 0; i < estadfuncionprom.length; i++) {
            if (estadfuncionprom[i] > promedCiclo)
                System.out.println("Estudiante " + (i + 1) + ": "
                        + estadfuncionprom[i]);
        }
        System.out.println("\nEstudiantes con nota por debajo del promedio: ");
        for (int i = 0; i < estadfuncionprom.length; i++) {
            if (estadfuncionprom[i] < promedCiclo)
                System.out.println("Estudiante " + (i + 1) + ": " 
                        + estadfuncionprom[i]);
        }
        
        for (int i = 0; i < estadfuncionprom.length; i++) {
            if (estadfuncionprom[i] > estadfuncionprom[califMax])
                califMax = i;
            if (estadfuncionprom[i] < estadfuncionprom[califMin])
                califMin = i;
        }
        System.out.printf("\nMejor calificacion: \nEstudiante %d: %.2f "
                + "\nCalificacion mas baja: \nEstudiante %d: %.2f\n", 
                califMax+1, estadfuncionprom[califMax], califMin+1, 
                estadfuncionprom[califMin]);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
run:
Promedios de estudiantes: [3.68, 8.21, 8.12, 4.51, 4.97, 6.23, 8.59, 7.47, 
* 2.54, 1.48, 5.9, 2.02, 5.44, 9.6, 0.01, 7.63, 8.71, 0.05, 2.44, 3.13, 6.17, 
* 3.25, 5.65, 2.13]

Promedio del ciclo: 4,91

Estudiantes con nota por encima del promedio: 
Estudiante 2: 8.21
Estudiante 3: 8.12
Estudiante 5: 4.97
Estudiante 6: 6.23
Estudiante 7: 8.59
Estudiante 8: 7.47
Estudiante 11: 5.9
Estudiante 13: 5.44
Estudiante 14: 9.6
Estudiante 16: 7.63
Estudiante 17: 8.71
Estudiante 21: 6.17
Estudiante 23: 5.65

Estudiantes con nota por debajo del promedio: 
Estudiante 1: 3.68
Estudiante 4: 4.51
Estudiante 9: 2.54
Estudiante 10: 1.48
Estudiante 12: 2.02
Estudiante 15: 0.01
Estudiante 18: 0.05
Estudiante 19: 2.44
Estudiante 20: 3.13
Estudiante 22: 3.25
Estudiante 24: 2.13

Mejor calificacion: 
Estudiante 14: 9,60 
Calificacion mas baja: 
Estudiante 15: 0,01
BUILD SUCCESSFUL (total time: 1 second)
 */