import java.util.Scanner;

public class EliminarDuplicados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Cantidad de números: ");
        int n = scanner.nextInt();
        int[] arreglo = new int[n];
        System.out.println("Ingrese los números:");
        for (int i = 0; i < n; i++) {
            arreglo[i] = scanner.nextInt();
        }
        System.out.println("Sin duplicados:");
        for (int i = 0; i < n; i++) {
            boolean repetido = false;
            for (int j = 0; j < i; j++) {
                if (arreglo[i] == arreglo[j]) {
                    repetido = true;
                    break;
                }
            }
            if (!repetido) {
                System.out.print(arreglo[i] + " ");
            }   
        }
        scanner.close();
    }   
}
