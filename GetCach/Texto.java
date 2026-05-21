import java.util.InputMismatchException;
import java.util.Scanner;

public class Texto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Introduce un número: ");
            int n = sc.nextInt();
            System.out.println("Has introducido: " + n);
        } catch (InputMismatchException e) {
            System.out.println("Error: debes introducir un número entero.");
        }
    }
}