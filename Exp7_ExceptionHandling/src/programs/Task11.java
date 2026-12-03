// Tharika sree R
// 2117250020477

package programs;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter two numbers: ");
            int a = sc.nextInt();
            int b = sc.nextInt();

            if (b == 0) {
                System.out.println("Cannot divide by zero");
            } else {
                System.out.println("Result = " + (a / b));
            }

        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } catch (InputMismatchException e) {
            System.out.println("Invalid Input");
        } finally {
            System.out.println("Program execution completed");
        }

        sc.close();
        System.out.println("\nTharika sree R");
        System.out.println("2117250020477");
    }
}
