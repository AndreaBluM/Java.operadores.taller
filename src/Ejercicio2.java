import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        // Ejercicio2
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa la edad de Pepito: ");
        int edadPepito = scanner.nextInt();
        System.out.println("Ingresa la edad de Juan: ");
        int edadJuan = scanner.nextInt();

        System.out.println(edadJuan > edadPepito ? "Juan es mayor que Pepito" : "Pepito es mayor que Juan");
        System.out.println(edadJuan < edadPepito ? "Juan es menor que Pepito" : "Pepito es menor que Juan");
        System.out.println(edadJuan == edadPepito ? "Juan y Pepito tienen la misma edad" : "Juan y Pepito no tienen la misma edad");
    }
}
