# Exp 1 - Sum of Numbers from 1 to N

## Program

```java
//---------------
//Tharika sree R
//2117250020477
//---------------

package programs;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter your number: ");
		int n = sc.nextInt();

		if (n < 0) {
			System.out.println("Invalid input: N can't be negative");
			sc.close();
			return;
		}

		int sum = 0;
		for (int i = 1; i <= n; i++) {
			sum += i;
		}

		System.out.println("Sum from 1 to " + n + " is: " + sum);

		System.out.println("---------------");
		System.out.println("Tharika sree R");
		System.out.println("2117250020477");
		System.out.println("---------------");

		sc.close();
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
