# Exp 7 - Exception Handling (Divide by Zero)

## Program

```java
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
```

## Output

### Output 1

![Output 1](output/1.png)

### Output 2

![Output 2](output/2.png)

### Output 3

![Output 3](output/3.png)

### Output 4

![Output 4](output/4.png)

### Output 5

![Output 5](output/5.png)

### Output 6

![Output 6](output/6.png)

### Output 7

![Output 7](output/7.png)

### Output 8

![Output 8](output/8.png)

### Output 9

![Output 9](output/9.png)

### Output 10

![Output 10](output/10.png)
