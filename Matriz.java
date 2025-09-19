import java.util.Scanner;

public class Matriz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Número de filas: ");
        int filas = scanner.nextInt();
        System.out.print("Número de columnas: ");
        int columnas = scanner.nextInt();

        int[][] matriz = new int[filas][columnas];

        // llena la matrizz
        System.out.println("Ingrese los elementos:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = scanner.nextInt();
            }
        }

        // Muestra traspuesta
        System.out.println("Matriz traspuesta:");
        for (int i = 0; i < columnas; i++) {
            for (int j = 0; j < filas; j++) {
                System.out.print(matriz[j][i] + " ");
            }
            System.out.println();
        }
        scanner.close();
    }
}
