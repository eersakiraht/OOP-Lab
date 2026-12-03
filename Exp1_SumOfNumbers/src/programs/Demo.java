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
