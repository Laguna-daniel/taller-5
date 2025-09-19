import java.util.Scanner;

public class NumeroMagico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int NumeroMagico = scanner.nextInt();

      
        while (NumeroMagico >= 10) { 
            int suma = 0;
            while (NumeroMagico > 0) {
                suma = suma + (NumeroMagico % 10);
                NumeroMagico = NumeroMagico / 10;           
            }
            NumeroMagico = suma; 
        }

        if (NumeroMagico == 1) {
            System.out.println("El número es mágico.");
        } else {
            System.out.println("El número NO es mágico.");
        }
        scanner.close();
    }
}
