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
