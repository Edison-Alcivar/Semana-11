
package programa1_busqueda2d.java.edu;

public class Programa1_Busqueda2DJavaEdu {

     public static void main(String[] args) {
        int[][] matriz = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9} };
        int buscar = 1;
        boolean encontrado = false;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (matriz[i][j] == buscar) {
                    System.out.println("Encontrado en [" + i + ", " + j + "]");
                    encontrado = true;
                }
            }
        }

        if (!encontrado) {
            System.out.println("No encontrado");
        }
    }
}