import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        // Ejercicio 3
        Scanner scanner = new Scanner(System.in);
        System.out.println("Estamos verificando las edades escribe la edad de la primera persona: ");
        int edad1 = scanner.nextInt();
        System.out.println("Ahora escribe la edad de la segunda persona: ");
        int edad2 = scanner.nextInt();

        System.out.println(edad1 > 18 && edad2 > 18);
        System.out.println(edad1 < 30 && edad2 < 30);
        System.out.println(edad1 > 50 || edad2 > 50);
    }
}
