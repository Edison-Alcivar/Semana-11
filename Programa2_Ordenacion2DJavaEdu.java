package programa2_ordenacion2d.java.edu;

import java.util.Arrays;

public class Programa2_Ordenacion2DJavaEdu {
    public static void main(String[] args) {
        int[][] matriz = {
            {12, 4, 9},
            {7, 3, 8},
            {5, 6, 2}
        };

        System.out.println("Matriz original:");
        mostrarMatriz(matriz);

        int fila = 0;
        Arrays.sort(matriz[fila]);

        System.out.println("\nMatriz con la fila " + fila + " ordenada:");
        mostrarMatriz(matriz);
    }

    public static void mostrarMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }
}