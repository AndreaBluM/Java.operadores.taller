import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        // Ejercicio1
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa tu peso: ");
        double peso = scanner.nextDouble();
        System.out.println("Ingresa tu altura: ");
        double altura = scanner.nextDouble();
        double IMC = peso / (altura * altura);
        System.out.println("Tu IMC es: " + IMC);
        int IMCInt = (int) IMC;
        System.out.println("Tu IMC como entero es: " + IMCInt);

    }

}
