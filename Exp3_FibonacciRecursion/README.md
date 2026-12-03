# Exp 3 - Fibonacci Sequence using Recursion

## Program

```java
//---------------
//Tharika sree R
//2117250020477
//---------------

package com.tharika;
import java.util.Scanner;

public class Demo {

	static int calls = 0;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		if (n <= 0) {
			System.out.println("Invalid input");
			return;
		}

		for (int i = 0; i < n; i++) {
			System.out.print(fib(i) + " ");
		}
		System.out.println();

		System.out.println("Fibonacci value = " + fib(n));

		calls = 0;
		fib(n);
		System.out.println("Function Calls = " + calls);

		System.out.println("---------------");
		System.out.println("Tharika sree R");
		System.out.println("2117250020477");
		System.out.println("---------------");
	}

	static int fib(int n) {
		calls++;
		if (n <= 1) {
			return n;
		}
		return fib(n - 1) + fib(n - 2);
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
