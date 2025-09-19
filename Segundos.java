import java.util.Scanner;

public class Segundos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese los segundos: ");
        int segundos = scanner.nextInt();

        int horas = segundos / 3600;      
        int minutos = (segundos % 3600) / 60; 
        int seg = segundos % 60;

        System.out.println("Resultado: " + horas + ":" + minutos + ":" + seg);
        scanner.close();
    }
}
