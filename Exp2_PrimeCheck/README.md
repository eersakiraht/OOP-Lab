# Exp 2 - Prime Number Check

## Program

```java
//---------------
//Tharika sree R
//2117250020477
//---------------

package programs;

import java.util.Scanner;

public class Demo {

	static boolean isPrime(int n) {
		if (n <= 1) {
			return false;
		}
		for (int i = 2; i * i <= n; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		String[] parts = sc.nextLine().trim().split("\\s+");

		try {
			if (parts.length == 2) {
				int start = Integer.parseInt(parts[0]);
				int end = Integer.parseInt(parts[1]);

				System.out.print("Prime numbers between " + start + " and " + end + ":");
				for (int i = start; i <= end; i++) {
					if (isPrime(i)) {
						System.out.print(" " + i);
					}
				}
				System.out.println();
			} else {
				int n = Integer.parseInt(parts[0]);

				if (isPrime(n)) {
					System.out.println(n + " is Prime");
				} else {
					System.out.println(n + " is Not Prime");
				}
			}
		} catch (NumberFormatException e) {
			System.out.println("Invalid input! Please enter a valid integer.");
		}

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
