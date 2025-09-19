import java.util.Scanner;

public class Calificaciones {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Cantidad de notas: ");
        int n = scanner.nextInt();

        double[] notas = new double[n];
        double suma = 0;
        double mayor = 0;
        double menor = 100;

        System.out.println("Ingrese las notas:");
        for (int i = 0; i < n; i++) {
            notas[i] = scanner.nextDouble();
            suma = suma + notas[i];

            if (notas[i] > mayor) {
                mayor = notas[i];
            }
            if (notas[i] < menor) {
                menor = notas[i];
            }
        }

        double promedio = suma / n;

        System.out.println("Promedio: " + promedio);
        System.out.println("Nota más alta: " + mayor);
        System.out.println("Nota más baja: " + menor);
        scanner.close();
    }
}
